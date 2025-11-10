package com.example.bookstore.service;

import com.example.bookstore.model.Book;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class BookService {
    private final Map<Long, Book> books = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);
    
    public BookService() {
        // Initialize with sample books
        initializeSampleBooks();
    }
    
    private void initializeSampleBooks() {
        addBook(new Book(null, "The Great Gatsby", "F. Scott Fitzgerald", "978-0743273565", 
                new BigDecimal("10.99"), "A classic American novel", "Fiction", 50, 
                "https://via.placeholder.com/150"));
        
        addBook(new Book(null, "To Kill a Mockingbird", "Harper Lee", "978-0061120084", 
                new BigDecimal("12.99"), "A gripping tale of racial injustice", "Fiction", 45, 
                "https://via.placeholder.com/150"));
        
        addBook(new Book(null, "1984", "George Orwell", "978-0451524935", 
                new BigDecimal("13.99"), "A dystopian social science fiction", "Science Fiction", 60, 
                "https://via.placeholder.com/150"));
        
        addBook(new Book(null, "Pride and Prejudice", "Jane Austen", "978-0141439518", 
                new BigDecimal("9.99"), "A romantic novel of manners", "Romance", 40, 
                "https://via.placeholder.com/150"));
        
        addBook(new Book(null, "The Hobbit", "J.R.R. Tolkien", "978-0547928227", 
                new BigDecimal("14.99"), "A fantasy adventure", "Fantasy", 55, 
                "https://via.placeholder.com/150"));
        
        addBook(new Book(null, "Harry Potter and the Sorcerer's Stone", "J.K. Rowling", "978-0590353427", 
                new BigDecimal("15.99"), "A young wizard's journey begins", "Fantasy", 70, 
                "https://via.placeholder.com/150"));
        
        addBook(new Book(null, "The Catcher in the Rye", "J.D. Salinger", "978-0316769488", 
                new BigDecimal("11.99"), "A story of teenage rebellion", "Fiction", 35, 
                "https://via.placeholder.com/150"));
        
        addBook(new Book(null, "The Lord of the Rings", "J.R.R. Tolkien", "978-0544003415", 
                new BigDecimal("25.99"), "Epic fantasy trilogy", "Fantasy", 30, 
                "https://via.placeholder.com/150"));
    }
    
    public List<Book> getAllBooks() {
        return new ArrayList<>(books.values());
    }
    
    public Optional<Book> getBookById(Long id) {
        return Optional.ofNullable(books.get(id));
    }
    
    public List<Book> searchBooks(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllBooks();
        }
        
        String searchTerm = keyword.toLowerCase();
        return books.values().stream()
                .filter(book -> book.getTitle().toLowerCase().contains(searchTerm) ||
                               book.getAuthor().toLowerCase().contains(searchTerm) ||
                               book.getDescription().toLowerCase().contains(searchTerm))
                .collect(Collectors.toList());
    }
    
    public List<Book> getBooksByCategory(String category) {
        return books.values().stream()
                .filter(book -> book.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }
    
    public Book addBook(Book book) {
        if (book.getId() == null) {
            book.setId(idGenerator.getAndIncrement());
        }
        books.put(book.getId(), book);
        return book;
    }
    
    public Book updateBook(Long id, Book book) {
        if (books.containsKey(id)) {
            book.setId(id);
            books.put(id, book);
            return book;
        }
        return null;
    }
    
    public boolean deleteBook(Long id) {
        return books.remove(id) != null;
    }
    
    public boolean updateStock(Long bookId, int quantityChange) {
        Book book = books.get(bookId);
        if (book != null) {
            int newStock = book.getStockQuantity() + quantityChange;
            if (newStock >= 0) {
                book.setStockQuantity(newStock);
                return true;
            }
        }
        return false;
    }
    
    public List<String> getAllCategories() {
        return books.values().stream()
                .map(Book::getCategory)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }
}
