package com.example.ecommerce.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Generic API Response DTO
 * 
 * Standard response format for all API endpoints.
 * Provides consistent structure for success and error responses.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {
    
    /**
     * Indicates if the request was successful
     */
    private boolean success;
    
    /**
     * Response message (success or error message)
     */
    private String message;
    
    /**
     * Response data (can be any type)
     */
    private T data;

    /**
     * Creates a successful response with data
     * 
     * @param message Success message
     * @param data Response data
     * @return ApiResponse with success=true
     */
    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(true, message, data);
    }

    /**
     * Creates a successful response without data
     * 
     * @param message Success message
     * @return ApiResponse with success=true
     */
    public static ApiResponse<Void> success(String message) {
        return new ApiResponse<>(true, message, null);
    }

    /**
     * Creates an error response
     * 
     * @param message Error message
     * @return ApiResponse with success=false
     */
    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<T>(false, message, null);
    }
}

