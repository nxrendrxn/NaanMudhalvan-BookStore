package com.example.bookstore.service;

import com.example.bookstore.model.CartItem;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class CartService {
    // Map of userId to their cart items
    private final Map<Long, List<CartItem>> carts = new ConcurrentHashMap<>();
    
    public List<CartItem> getCart(Long userId) {
        return carts.getOrDefault(userId, new ArrayList<>());
    }
    
    public void addToCart(Long userId, CartItem item) {
        List<CartItem> cart = carts.computeIfAbsent(userId, k -> new ArrayList<>());
        
        // Check if item already exists in cart
        boolean found = false;
        for (CartItem cartItem : cart) {
            if (cartItem.getBookId().equals(item.getBookId())) {
                cartItem.setQuantity(cartItem.getQuantity() + item.getQuantity());
                found = true;
                break;
            }
        }
        
        if (!found) {
            cart.add(item);
        }
    }
    
    public void updateCartItem(Long userId, Long bookId, Integer quantity) {
        List<CartItem> cart = carts.get(userId);
        if (cart != null) {
            for (CartItem item : cart) {
                if (item.getBookId().equals(bookId)) {
                    if (quantity <= 0) {
                        cart.remove(item);
                    } else {
                        item.setQuantity(quantity);
                    }
                    break;
                }
            }
        }
    }
    
    public void removeFromCart(Long userId, Long bookId) {
        List<CartItem> cart = carts.get(userId);
        if (cart != null) {
            cart.removeIf(item -> item.getBookId().equals(bookId));
        }
    }
    
    public void clearCart(Long userId) {
        carts.remove(userId);
    }
    
    public BigDecimal getCartTotal(Long userId) {
        List<CartItem> cart = getCart(userId);
        return cart.stream()
                .map(CartItem::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    
    public int getCartItemCount(Long userId) {
        List<CartItem> cart = getCart(userId);
        return cart.stream()
                .mapToInt(CartItem::getQuantity)
                .sum();
    }
}
