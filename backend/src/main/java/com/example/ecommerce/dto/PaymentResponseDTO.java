package com.example.ecommerce.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Payment Response Data Transfer Object
 * 
 * Contains Razorpay order details for payment processing.
 * Sent to Android app to initiate Razorpay payment.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentResponseDTO {
    
    /**
     * Razorpay order ID
     * Used to track the payment
     */
    private String razorpayOrderId;
    
    /**
     * Razorpay key ID (public key)
     * Required by Android app to initialize Razorpay SDK
     */
    private String razorpayKeyId;
    
    /**
     * Amount in Indian Rupees
     */
    private Double amount;
    
    /**
     * Currency code (INR)
     */
    private String currency;
    
    /**
     * Order number for customer reference
     */
    private String orderNumber;
}

