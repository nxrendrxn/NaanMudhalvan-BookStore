package com.example.bookstore.controller;

import com.example.bookstore.model.CartItem;
import com.example.bookstore.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "*")
public class CartController {
    
    @Autowired
    private CartService cartService;
    
    @GetMapping("/{userId}")
    public List<CartItem> getCart(@PathVariable Long userId) {
        return cartService.getCart(userId);
    }
    
    @GetMapping("/{userId}/total")
    public ResponseEntity<Map<String, Object>> getCartSummary(@PathVariable Long userId) {
        BigDecimal total = cartService.getCartTotal(userId);
        int itemCount = cartService.getCartItemCount(userId);
        
        return ResponseEntity.ok(Map.of(
            "total", total,
            "itemCount", itemCount
        ));
    }
    
    @PostMapping("/{userId}")
    public ResponseEntity<String> addToCart(@PathVariable Long userId, @RequestBody CartItem item) {
        cartService.addToCart(userId, item);
        return ResponseEntity.ok("Item added to cart");
    }
    
    @PutMapping("/{userId}/{bookId}")
    public ResponseEntity<String> updateCartItem(
            @PathVariable Long userId, 
            @PathVariable Long bookId, 
            @RequestParam Integer quantity) {
        cartService.updateCartItem(userId, bookId, quantity);
        return ResponseEntity.ok("Cart updated");
    }
    
    @DeleteMapping("/{userId}/{bookId}")
    public ResponseEntity<String> removeFromCart(@PathVariable Long userId, @PathVariable Long bookId) {
        cartService.removeFromCart(userId, bookId);
        return ResponseEntity.ok("Item removed from cart");
    }
    
    @DeleteMapping("/{userId}")
    public ResponseEntity<String> clearCart(@PathVariable Long userId) {
        cartService.clearCart(userId);
        return ResponseEntity.ok("Cart cleared");
    }
}
