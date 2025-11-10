package com.example.bookstore.controller;

import com.example.bookstore.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class WebController {
    
    @Autowired
    private BookService bookService;
    
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        model.addAttribute("categories", bookService.getAllCategories());
        return "index";
    }
    
    @GetMapping("/books")
    public String books(@RequestParam(required = false) String search, 
                       @RequestParam(required = false) String category,
                       Model model) {
        if (search != null && !search.isEmpty()) {
            model.addAttribute("books", bookService.searchBooks(search));
        } else if (category != null && !category.isEmpty()) {
            model.addAttribute("books", bookService.getBooksByCategory(category));
        } else {
            model.addAttribute("books", bookService.getAllBooks());
        }
        model.addAttribute("categories", bookService.getAllCategories());
        return "books";
    }
    
    @GetMapping("/book/{id}")
    public String bookDetail(@PathVariable Long id, Model model) {
        return bookService.getBookById(id)
                .map(book -> {
                    model.addAttribute("book", book);
                    return "book-detail";
                })
                .orElse("redirect:/books");
    }
    
    @GetMapping("/cart")
    public String cart() {
        return "cart";
    }
    
    @GetMapping("/checkout")
    public String checkout() {
        return "checkout";
    }
    
    @GetMapping("/orders")
    public String orders() {
        return "orders";
    }
    
    @GetMapping("/admin")
    public String admin(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        return "admin";
    }
    
    @GetMapping("/login")
    public String login() {
        return "login";
    }
}
