package com.example.bookstore.service;

import com.example.bookstore.model.User;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class UserService {
    private final Map<Long, User> users = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);
    
    public UserService() {
        // Initialize with sample users
        initializeSampleUsers();
    }
    
    private void initializeSampleUsers() {
        // Admin user
        addUser(new User(null, "admin", "admin123", "admin@bookstore.com", "Admin User", "ADMIN"));
        
        // Regular users
        addUser(new User(null, "john", "pass123", "john@example.com", "John Doe", "USER"));
        addUser(new User(null, "jane", "pass123", "jane@example.com", "Jane Smith", "USER"));
    }
    
    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }
    
    public Optional<User> getUserById(Long id) {
        return Optional.ofNullable(users.get(id));
    }
    
    public Optional<User> getUserByUsername(String username) {
        return users.values().stream()
                .filter(user -> user.getUsername().equals(username))
                .findFirst();
    }
    
    public User addUser(User user) {
        if (user.getId() == null) {
            user.setId(idGenerator.getAndIncrement());
        }
        users.put(user.getId(), user);
        return user;
    }
    
    public User updateUser(Long id, User user) {
        if (users.containsKey(id)) {
            user.setId(id);
            users.put(id, user);
            return user;
        }
        return null;
    }
    
    public boolean deleteUser(Long id) {
        return users.remove(id) != null;
    }
    
    public boolean authenticate(String username, String password) {
        return users.values().stream()
                .anyMatch(user -> user.getUsername().equals(username) && 
                                 user.getPassword().equals(password));
    }
}
