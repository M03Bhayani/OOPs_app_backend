package com.example.ecommerce.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Payment Request Data Transfer Object
 * 
 * Used for initiating payment through Razorpay.
 * Contains order ID and amount in Indian Rupees.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentRequestDTO {
    
    /**
     * Order ID for which payment is being made
     */
    private Long orderId;
    
    /**
     * Amount in Indian Rupees (INR)
     * Razorpay expects amount in smallest currency unit (paise)
     * So 100 INR = 10000 paise
     */
    private Double amount;
    
    /**
     * Currency code (always "INR" for Indian Rupees)
     */
    private String currency = "INR";
}

