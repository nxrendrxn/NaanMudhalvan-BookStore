package com.example.bookstore.service;

import com.example.bookstore.model.CartItem;
import com.example.bookstore.model.Order;
import com.example.bookstore.model.OrderItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class OrderService {
    private final Map<Long, Order> orders = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);
    
    @Autowired
    private BookService bookService;
    
    public List<Order> getAllOrders() {
        return new ArrayList<>(orders.values());
    }
    
    public Optional<Order> getOrderById(Long id) {
        return Optional.ofNullable(orders.get(id));
    }
    
    public List<Order> getOrdersByUserId(Long userId) {
        return orders.values().stream()
                .filter(order -> order.getUserId().equals(userId))
                .sorted(Comparator.comparing(Order::getOrderDate).reversed())
                .collect(Collectors.toList());
    }
    
    public Order createOrder(Long userId, List<CartItem> cartItems, String shippingAddress) {
        Order order = new Order();
        order.setId(idGenerator.getAndIncrement());
        order.setUserId(userId);
        order.setOrderDate(LocalDateTime.now());
        order.setStatus("PENDING");
        order.setShippingAddress(shippingAddress);
        
        // Convert CartItems to OrderItems
        List<OrderItem> orderItems = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;
        
        for (CartItem cartItem : cartItems) {
            OrderItem orderItem = new OrderItem(
                cartItem.getBookId(),
                cartItem.getBookTitle(),
                cartItem.getPrice(),
                cartItem.getQuantity()
            );
            orderItems.add(orderItem);
            total = total.add(orderItem.getSubtotal());
            
            // Update stock
            bookService.updateStock(cartItem.getBookId(), -cartItem.getQuantity());
        }
        
        order.setItems(orderItems);
        order.setTotalAmount(total);
        
        orders.put(order.getId(), order);
        return order;
    }
    
    public boolean updateOrderStatus(Long orderId, String status) {
        Order order = orders.get(orderId);
        if (order != null) {
            order.setStatus(status);
            return true;
        }
        return false;
    }
    
    public boolean cancelOrder(Long orderId) {
        Order order = orders.get(orderId);
        if (order != null && order.getStatus().equals("PENDING")) {
            order.setStatus("CANCELLED");
            
            // Restore stock
            for (OrderItem item : order.getItems()) {
                bookService.updateStock(item.getBookId(), item.getQuantity());
            }
            return true;
        }
        return false;
    }
}
