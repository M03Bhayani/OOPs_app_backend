package com.example.ecommerce;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot Application Class
 * 
 * This is the entry point of the E-Commerce Backend API.
 * Spring Boot will automatically configure and start the application.
 * 
 * The application provides REST APIs for:
 * - Product management
 * - User authentication and management
 * - Shopping cart operations
 * - Order processing
 * - Payment integration (Razorpay)
 */
@SpringBootApplication
public class EcommerceApplication {

    /**
     * Main method to start the Spring Boot application
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(EcommerceApplication.class, args);
        System.out.println("E-Commerce Backend API is running on http://localhost:8080");
    }
}

