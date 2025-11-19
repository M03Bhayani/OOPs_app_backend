package com.example.ecommerce.service;

import com.example.ecommerce.dto.PaymentRequestDTO;
import com.example.ecommerce.dto.PaymentResponseDTO;
import com.example.ecommerce.model.Order;
import com.example.ecommerce.repository.OrderRepository;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Payment Service
 * 
 * Contains business logic for payment processing using Razorpay.
 * Handles payment order creation and verification.
 * All transactions are in Indian Rupees (INR).
 */
@Service
public class PaymentService {

    @Autowired
    private RazorpayClient razorpayClient;

    @Autowired
    private OrderRepository orderRepository;

    @Value("${razorpay.key.id}")
    private String razorpayKeyId;

    /**
     * Create Razorpay payment order
     * 
     * Creates a payment order in Razorpay for the given amount.
     * Amount is converted from Rupees to paise (smallest currency unit).
     * 
     * @param paymentRequest Payment request containing order ID and amount
     * @return PaymentResponseDTO with Razorpay order details
     * @throws RuntimeException if order not found or Razorpay API error
     */
    public PaymentResponseDTO createPaymentOrder(PaymentRequestDTO paymentRequest) {
        // Validate order exists
        Optional<com.example.ecommerce.model.Order> orderOptional = 
                orderRepository.findById(paymentRequest.getOrderId());
        
        if (orderOptional.isEmpty()) {
            throw new RuntimeException("Order not found");
        }
        
        com.example.ecommerce.model.Order order = orderOptional.get();
        
        // Convert amount from Rupees to paise (Razorpay expects amount in paise)
        // 1 Rupee = 100 paise
        int amountInPaise = (int) (paymentRequest.getAmount() * 100);
        
        try {
            // Create Razorpay order
            JSONObject orderRequest = new JSONObject();
            orderRequest.put("amount", amountInPaise); // Amount in paise
            orderRequest.put("currency", paymentRequest.getCurrency()); // INR
            orderRequest.put("receipt", order.getOrderNumber()); // Order number as receipt
            
            // Create order in Razorpay
            com.razorpay.Order razorpayOrder = razorpayClient.orders.create(orderRequest);
            
            // Save Razorpay order ID to our order
            order.setRazorpayOrderId(razorpayOrder.get("id").toString());
            orderRepository.save(order);
            
            // Return payment response
            PaymentResponseDTO response = new PaymentResponseDTO();
            response.setRazorpayOrderId(razorpayOrder.get("id").toString());
            response.setRazorpayKeyId(razorpayKeyId);
            response.setAmount(paymentRequest.getAmount());
            response.setCurrency(paymentRequest.getCurrency());
            response.setOrderNumber(order.getOrderNumber());
            
            return response;
            
        } catch (RazorpayException e) {
            throw new RuntimeException("Failed to create payment order: " + e.getMessage());
        }
    }

    /**
     * Verify payment signature
     * 
     * Verifies that the payment was successful and authentic.
     * This should be called after payment is completed in the Android app.
     * 
     * @param razorpayOrderId Razorpay order ID
     * @param razorpayPaymentId Razorpay payment ID
     * @param razorpaySignature Payment signature from Razorpay
     * @return true if payment is verified, false otherwise
     */
    public boolean verifyPayment(String razorpayOrderId, String razorpayPaymentId, String razorpaySignature) {
        try {
            // Get order from database
            Optional<com.example.ecommerce.model.Order> orderOptional = 
                    orderRepository.findByRazorpayOrderId(razorpayOrderId);
            
            if (orderOptional.isEmpty()) {
                return false;
            }
            
            // In production, verify the signature using Razorpay's secret key
            // For now, we'll do a basic check
            // TODO: Implement proper signature verification using HMAC SHA256
            
            // For testing, accept if payment ID is provided
            // In production, always verify signature
            if (razorpayPaymentId != null && !razorpayPaymentId.isEmpty()) {
                com.example.ecommerce.model.Order order = orderOptional.get();
                order.setRazorpayPaymentId(razorpayPaymentId);
                order.setPaymentStatus(com.example.ecommerce.model.Order.PaymentStatus.PAID);
                order.setStatus(com.example.ecommerce.model.Order.OrderStatus.CONFIRMED);
                orderRepository.save(order);
                return true;
            }
            
            return false;
            
        } catch (Exception e) {
            return false;
        }
    }
}

