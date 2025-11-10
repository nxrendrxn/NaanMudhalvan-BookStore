package com.example.bookstore.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    private Long id;
    private Long userId;
    private List<OrderItem> items = new ArrayList<>();
    private BigDecimal totalAmount;
    private String status; // "PENDING", "CONFIRMED", "SHIPPED", "DELIVERED", "CANCELLED"
    private LocalDateTime orderDate;
    private String shippingAddress;
}
