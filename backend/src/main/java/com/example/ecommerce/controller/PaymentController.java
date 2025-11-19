package com.example.ecommerce.controller;

import com.example.ecommerce.dto.ApiResponse;
import com.example.ecommerce.dto.PaymentRequestDTO;
import com.example.ecommerce.dto.PaymentResponseDTO;
import com.example.ecommerce.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * Payment Controller
 * 
 * REST API endpoints for payment processing using Razorpay.
 * Handles payment order creation and verification.
 * All transactions are in Indian Rupees (INR).
 * 
 * Base URL: /api/payments
 */
@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "*")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    /**
     * Create payment order
     * 
     * Creates a Razorpay payment order for the specified amount.
     * Returns Razorpay order details that the Android app needs to initiate payment.
     * 
     * POST /api/payments/create
     * 
     * @param paymentRequest Payment request containing order ID and amount in INR
     * @return ApiResponse with Razorpay payment order details
     */
    @PostMapping("/create")
    public ResponseEntity<ApiResponse<PaymentResponseDTO>> createPaymentOrder(
            @RequestBody PaymentRequestDTO paymentRequest) {
        try {
            PaymentResponseDTO response = paymentService.createPaymentOrder(paymentRequest);
            return ResponseEntity.ok(ApiResponse.success("Payment order created successfully", response));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    /**
     * Verify payment
     * 
     * Verifies that the payment was successful and authentic.
     * This should be called after payment is completed in the Android app.
     * 
     * POST /api/payments/verify
     * 
     * @param request Map containing:
     *                - "razorpayOrderId": Razorpay order ID
     *                - "razorpayPaymentId": Razorpay payment ID
     *                - "razorpaySignature": Payment signature from Razorpay
     * @return ApiResponse indicating if payment was verified
     */
    @PostMapping("/verify")
    public ResponseEntity<ApiResponse<Boolean>> verifyPayment(@RequestBody Map<String, String> request) {
        try {
            String razorpayOrderId = request.get("razorpayOrderId");
            String razorpayPaymentId = request.get("razorpayPaymentId");
            String razorpaySignature = request.get("razorpaySignature");
            
            if (razorpayOrderId == null || razorpayPaymentId == null || razorpaySignature == null) {
                return ResponseEntity.badRequest()
                        .body(ApiResponse.error("Missing payment verification details"));
            }
            
            boolean verified = paymentService.verifyPayment(razorpayOrderId, razorpayPaymentId, razorpaySignature);
            
            if (verified) {
                return ResponseEntity.ok(ApiResponse.success("Payment verified successfully", true));
            } else {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(ApiResponse.error("Payment verification failed"));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Error verifying payment: " + e.getMessage()));
        }
    }
}

