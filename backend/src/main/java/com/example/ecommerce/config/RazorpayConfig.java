package com.example.ecommerce.config;

import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Razorpay Payment Gateway Configuration
 * 
 * This class configures the Razorpay payment gateway client.
 * Razorpay is a popular payment gateway in India that supports
 * transactions in Indian Rupees (INR).
 * 
 * Get your API keys from: https://razorpay.com/dashboard
 * - Sign up for a FREE account
 * - Go to Settings > API Keys
 * - Copy your Key ID and Key Secret
 */
@Configuration
public class RazorpayConfig {

    @Value("${razorpay.key.id}")
    private String razorpayKeyId;

    @Value("${razorpay.key.secret}")
    private String razorpayKeySecret;

    /**
     * Creates and configures the Razorpay client bean
     * 
     * This client will be used throughout the application to:
     * - Create payment orders
     * - Verify payment signatures
     * - Process refunds
     * 
     * @return RazorpayClient instance configured with API keys
     * @throws RazorpayException if API keys are invalid
     */
    @Bean
    public RazorpayClient razorpayClient() throws RazorpayException {
        return new RazorpayClient(razorpayKeyId, razorpayKeySecret);
    }
}

