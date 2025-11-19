package com.example.ecommerce.controller;

import com.example.ecommerce.dto.ApiResponse;
import com.example.ecommerce.dto.UserDTO;
import com.example.ecommerce.model.User;
import com.example.ecommerce.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * User Controller
 * 
 * REST API endpoints for user management.
 * Handles user registration, login, and profile operations.
 * 
 * Base URL: /api/users
 */
@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * Register a new user
     * 
     * Creates a new user account with the provided information.
     * 
     * POST /api/users/register
     * 
     * @param user User entity with registration details
     * @return ApiResponse with created user data
     */
    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserDTO>> registerUser(@RequestBody User user) {
        try {
            UserDTO userDTO = userService.registerUser(user);
            return ResponseEntity.ok(ApiResponse.success("User registered successfully", userDTO));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    /**
     * User login
     * 
     * Authenticates user with email and password.
     * 
     * POST /api/users/login
     * 
     * @param loginRequest Map containing "email" and "password"
     * @return ApiResponse with user data if login successful
     */
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<UserDTO>> loginUser(@RequestBody Map<String, String> loginRequest) {
        try {
            String email = loginRequest.get("email");
            String password = loginRequest.get("password");
            
            if (email == null || password == null) {
                return ResponseEntity.badRequest()
                        .body(ApiResponse.error("Email and password are required"));
            }
            
            UserDTO userDTO = userService.loginUser(email, password);
            return ResponseEntity.ok(ApiResponse.success("Login successful", userDTO));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    /**
     * Get user by ID
     * 
     * Retrieves user information by user ID.
     * 
     * GET /api/users/{userId}
     * 
     * @param userId User ID
     * @return ApiResponse with user data
     */
    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserDTO>> getUserById(@PathVariable Long userId) {
        try {
            UserDTO userDTO = userService.getUserById(userId);
            return ResponseEntity.ok(ApiResponse.success("User retrieved successfully", userDTO));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    /**
     * Update user profile
     * 
     * Updates user information like name, phone, address, etc.
     * 
     * PUT /api/users/{userId}
     * 
     * @param userId User ID to update
     * @param updatedUser User entity with updated information
     * @return ApiResponse with updated user data
     */
    @PutMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserDTO>> updateUser(
            @PathVariable Long userId,
            @RequestBody User updatedUser) {
        try {
            UserDTO userDTO = userService.updateUser(userId, updatedUser);
            return ResponseEntity.ok(ApiResponse.success("User updated successfully", userDTO));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    /**
     * Get all users (Admin function)
     * 
     * Retrieves list of all users in the system.
     * 
     * GET /api/users
     * 
     * @return ApiResponse with list of all users
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<UserDTO>>> getAllUsers() {
        List<UserDTO> users = userService.getAllUsers();
        return ResponseEntity.ok(ApiResponse.success("Users retrieved successfully", users));
    }
}

