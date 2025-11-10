package com.example.bookstore.controller;

import com.example.bookstore.model.CartItem;
import com.example.bookstore.model.Order;
import com.example.bookstore.service.CartService;
import com.example.bookstore.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {
    
    @Autowired
    private OrderService orderService;
    
    @Autowired
    private CartService cartService;
    
    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/user/{userId}")
    public List<Order> getUserOrders(@PathVariable Long userId) {
        return orderService.getOrdersByUserId(userId);
    }
    
    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody Map<String, Object> orderRequest) {
        Long userId = Long.valueOf(orderRequest.get("userId").toString());
        String shippingAddress = (String) orderRequest.get("shippingAddress");
        
        List<CartItem> cartItems = cartService.getCart(userId);
        
        if (cartItems.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        
        Order order = orderService.createOrder(userId, cartItems, shippingAddress);
        cartService.clearCart(userId);
        
        return ResponseEntity.ok(order);
    }
    
    @PutMapping("/{id}/status")
    public ResponseEntity<String> updateOrderStatus(
            @PathVariable Long id, 
            @RequestParam String status) {
        if (orderService.updateOrderStatus(id, status)) {
            return ResponseEntity.ok("Order status updated");
        }
        return ResponseEntity.notFound().build();
    }
    
    @PostMapping("/{id}/cancel")
    public ResponseEntity<String> cancelOrder(@PathVariable Long id) {
        if (orderService.cancelOrder(id)) {
            return ResponseEntity.ok("Order cancelled");
        }
        return ResponseEntity.badRequest().body("Cannot cancel order");
    }
}
