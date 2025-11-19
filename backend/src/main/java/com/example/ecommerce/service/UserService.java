package com.example.ecommerce.service;

import com.example.ecommerce.dto.UserDTO;
import com.example.ecommerce.model.User;
import com.example.ecommerce.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * User Service
 * 
 * Contains business logic for user management operations.
 * Handles user registration, login, and profile management.
 */
@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    /**
     * Register a new user
     * 
     * Validates that email doesn't already exist and creates a new user account.
     * 
     * @param user User entity to register
     * @return UserDTO of the created user
     * @throws RuntimeException if email already exists
     */
    public UserDTO registerUser(User user) {
        // Check if email already exists
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already registered");
        }
        
        // Save the new user
        User savedUser = userRepository.save(user);
        return UserDTO.fromEntity(savedUser);
    }

    /**
     * Authenticate a user (login)
     * 
     * Validates email and password combination.
     * 
     * @param email User's email
     * @param password User's password
     * @return UserDTO if authentication successful
     * @throws RuntimeException if credentials are invalid
     */
    public UserDTO loginUser(String email, String password) {
        Optional<User> userOptional = userRepository.findByEmail(email);
        
        if (userOptional.isEmpty()) {
            throw new RuntimeException("Invalid email or password");
        }
        
        User user = userOptional.get();
        
        // In production, use password hashing (BCrypt)
        // For now, simple string comparison
        if (!user.getPassword().equals(password)) {
            throw new RuntimeException("Invalid email or password");
        }
        
        return UserDTO.fromEntity(user);
    }

    /**
     * Get user by ID
     * 
     * @param userId User ID
     * @return UserDTO if found
     * @throws RuntimeException if user not found
     */
    public UserDTO getUserById(Long userId) {
        Optional<User> userOptional = userRepository.findById(userId);
        
        if (userOptional.isEmpty()) {
            throw new RuntimeException("User not found");
        }
        
        return UserDTO.fromEntity(userOptional.get());
    }

    /**
     * Update user profile
     * 
     * Updates user information like name, phone, address, etc.
     * 
     * @param userId User ID to update
     * @param updatedUser User entity with updated information
     * @return UserDTO of updated user
     * @throws RuntimeException if user not found
     */
    public UserDTO updateUser(Long userId, User updatedUser) {
        Optional<User> userOptional = userRepository.findById(userId);
        
        if (userOptional.isEmpty()) {
            throw new RuntimeException("User not found");
        }
        
        User user = userOptional.get();
        
        // Update fields
        if (updatedUser.getName() != null) {
            user.setName(updatedUser.getName());
        }
        if (updatedUser.getPhone() != null) {
            user.setPhone(updatedUser.getPhone());
        }
        if (updatedUser.getAddress() != null) {
            user.setAddress(updatedUser.getAddress());
        }
        if (updatedUser.getAccountType() != null) {
            user.setAccountType(updatedUser.getAccountType());
        }
        
        User savedUser = userRepository.save(user);
        return UserDTO.fromEntity(savedUser);
    }

    /**
     * Get all users (admin function)
     * 
     * @return List of all users
     */
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(UserDTO::fromEntity)
                .collect(Collectors.toList());
    }
}

