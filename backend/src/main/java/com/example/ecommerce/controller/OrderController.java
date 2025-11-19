package com.example.ecommerce.controller;

import com.example.ecommerce.dto.ApiResponse;
import com.example.ecommerce.dto.OrderDTO;
import com.example.ecommerce.model.Order;
import com.example.ecommerce.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Order Controller
 * 
 * REST API endpoints for order management.
 * Handles order creation, retrieval, and status updates.
 * 
 * Base URL: /api/orders
 */
@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    @Autowired
    private OrderService orderService;

    /**
     * Create order from cart
     * 
     * Converts all items in user's cart into an order.
     * Reduces product stock and clears the cart.
     * 
     * POST /api/orders/create
     * 
     * @param request Map containing "userId" and "deliveryAddress"
     * @return ApiResponse with created order data
     */
    @PostMapping("/create")
    public ResponseEntity<ApiResponse<OrderDTO>> createOrder(@RequestBody Map<String, String> request) {
        try {
            Long userId = Long.valueOf(request.get("userId"));
            String deliveryAddress = request.get("deliveryAddress");
            
            if (deliveryAddress == null || deliveryAddress.isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(ApiResponse.error("Delivery address is required"));
            }
            
            OrderDTO orderDTO = orderService.createOrder(userId, deliveryAddress);
            return ResponseEntity.ok(ApiResponse.success("Order created successfully", orderDTO));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    /**
     * Get order by ID
     * 
     * Retrieves detailed information about a specific order.
     * 
     * GET /api/orders/{orderId}
     * 
     * @param orderId Order ID
     * @return ApiResponse with order data
     */
    @GetMapping("/{orderId}")
    public ResponseEntity<ApiResponse<OrderDTO>> getOrderById(@PathVariable Long orderId) {
        try {
            OrderDTO orderDTO = orderService.getOrderById(orderId);
            return ResponseEntity.ok(ApiResponse.success("Order retrieved successfully", orderDTO));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    /**
     * Get all orders for a user
     * 
     * Retrieves user's order history (past orders).
     * Orders are sorted by creation date (newest first).
     * 
     * GET /api/orders/user/{userId}
     * 
     * @param userId User ID
     * @return ApiResponse with list of user's orders
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<ApiResponse<List<OrderDTO>>> getUserOrders(@PathVariable Long userId) {
        List<OrderDTO> orders = orderService.getUserOrders(userId);
        return ResponseEntity.ok(ApiResponse.success("Orders retrieved successfully", orders));
    }

    /**
     * Update order status
     * 
     * Updates the status of an order (e.g., CONFIRMED, SHIPPED, DELIVERED).
     * 
     * PUT /api/orders/{orderId}/status
     * 
     * @param orderId Order ID
     * @param request Map containing "status" (PENDING, CONFIRMED, SHIPPED, DELIVERED, CANCELLED)
     * @return ApiResponse with updated order data
     */
    @PutMapping("/{orderId}/status")
    public ResponseEntity<ApiResponse<OrderDTO>> updateOrderStatus(
            @PathVariable Long orderId,
            @RequestBody Map<String, String> request) {
        try {
            String statusStr = request.get("status");
            Order.OrderStatus status = Order.OrderStatus.valueOf(statusStr.toUpperCase());
            
            OrderDTO orderDTO = orderService.updateOrderStatus(orderId, status);
            return ResponseEntity.ok(ApiResponse.success("Order status updated successfully", orderDTO));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error("Invalid order status"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
}

