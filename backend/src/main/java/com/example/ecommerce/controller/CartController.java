package com.example.ecommerce.controller;

import com.example.ecommerce.dto.ApiResponse;
import com.example.ecommerce.dto.CartItemDTO;
import com.example.ecommerce.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Cart Controller
 * 
 * REST API endpoints for shopping cart operations.
 * Handles adding, updating, removing items from cart, and calculating totals.
 * 
 * Base URL: /api/cart
 */
@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "*")
public class CartController {

    @Autowired
    private CartService cartService;

    /**
     * Add product to cart
     * 
     * Adds a product to user's shopping cart.
     * If product already exists in cart, updates quantity.
     * 
     * POST /api/cart/add
     * 
     * @param request Map containing "userId", "productId", and "quantity"
     * @return ApiResponse with cart item data
     */
    @PostMapping("/add")
    public ResponseEntity<ApiResponse<CartItemDTO>> addToCart(@RequestBody Map<String, Object> request) {
        try {
            Long userId = Long.valueOf(request.get("userId").toString());
            Long productId = Long.valueOf(request.get("productId").toString());
            Integer quantity = Integer.valueOf(request.get("quantity").toString());
            
            CartItemDTO cartItemDTO = cartService.addToCart(userId, productId, quantity);
            return ResponseEntity.ok(ApiResponse.success("Product added to cart", cartItemDTO));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    /**
     * Get all cart items for a user
     * 
     * Retrieves all items in user's shopping cart.
     * 
     * GET /api/cart/{userId}
     * 
     * @param userId User ID
     * @return ApiResponse with list of cart items
     */
    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<List<CartItemDTO>>> getCartItems(@PathVariable Long userId) {
        List<CartItemDTO> cartItems = cartService.getCartItems(userId);
        return ResponseEntity.ok(ApiResponse.success("Cart items retrieved successfully", cartItems));
    }

    /**
     * Update cart item quantity
     * 
     * Updates the quantity of a specific item in the cart.
     * 
     * PUT /api/cart/{cartItemId}
     * 
     * @param cartItemId Cart item ID
     * @param request Map containing "userId" and "quantity"
     * @return ApiResponse with updated cart item data
     */
    @PutMapping("/{cartItemId}")
    public ResponseEntity<ApiResponse<CartItemDTO>> updateCartItem(
            @PathVariable Long cartItemId,
            @RequestBody Map<String, Object> request) {
        try {
            Long userId = Long.valueOf(request.get("userId").toString());
            Integer quantity = Integer.valueOf(request.get("quantity").toString());
            
            CartItemDTO cartItemDTO = cartService.updateCartItem(userId, cartItemId, quantity);
            return ResponseEntity.ok(ApiResponse.success("Cart item updated successfully", cartItemDTO));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    /**
     * Remove item from cart
     * 
     * Removes a specific item from user's shopping cart.
     * 
     * DELETE /api/cart/{cartItemId}?userId={userId}
     * 
     * @param cartItemId Cart item ID to remove
     * @param userId User ID
     * @return ApiResponse with success message
     */
    @DeleteMapping("/{cartItemId}")
    public ResponseEntity<ApiResponse<Void>> removeFromCart(
            @PathVariable Long cartItemId,
            @RequestParam Long userId) {
        try {
            cartService.removeFromCart(userId, cartItemId);
            return ResponseEntity.ok(ApiResponse.success("Item removed from cart"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    /**
     * Get cart total
     * 
     * Calculates and returns the total value of all items in the cart.
     * Amount is in Indian Rupees (INR).
     * 
     * GET /api/cart/total/{userId}
     * 
     * @param userId User ID
     * @return ApiResponse with total amount
     */
    @GetMapping("/total/{userId}")
    public ResponseEntity<ApiResponse<Double>> getCartTotal(@PathVariable Long userId) {
        Double total = cartService.getCartTotal(userId);
        return ResponseEntity.ok(ApiResponse.success("Cart total calculated", total));
    }
}

