package com.example.ecommerce.service;

import com.example.ecommerce.dto.CartItemDTO;
import com.example.ecommerce.model.CartItem;
import com.example.ecommerce.model.Product;
import com.example.ecommerce.model.User;
import com.example.ecommerce.repository.CartItemRepository;
import com.example.ecommerce.repository.ProductRepository;
import com.example.ecommerce.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Cart Service
 * 
 * Contains business logic for shopping cart operations.
 * Handles adding, updating, and removing items from cart.
 */
@Service
public class CartService {

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    /**
     * Add product to cart
     * 
     * If product already exists in cart, updates quantity.
     * Otherwise, creates a new cart item.
     * 
     * @param userId User ID
     * @param productId Product ID to add
     * @param quantity Quantity to add
     * @return CartItemDTO of the cart item
     * @throws RuntimeException if user or product not found, or insufficient stock
     */
    public CartItemDTO addToCart(Long userId, Long productId, Integer quantity) {
        // Validate user exists
        Optional<User> userOptional = userRepository.findById(userId);
        if (userOptional.isEmpty()) {
            throw new RuntimeException("User not found");
        }
        User user = userOptional.get();

        // Validate product exists
        Optional<Product> productOptional = productRepository.findById(productId);
        if (productOptional.isEmpty()) {
            throw new RuntimeException("Product not found");
        }
        Product product = productOptional.get();

        // Check if product already in cart
        Optional<CartItem> existingCartItem = cartItemRepository.findByUserIdAndProductId(userId, productId);

        if (existingCartItem.isPresent()) {
            // Update quantity
            CartItem cartItem = existingCartItem.get();
            int newQuantity = cartItem.getQuantity() + quantity;
            
            // Check stock availability
            if (newQuantity > product.getStock()) {
                throw new RuntimeException("Insufficient stock. Available: " + product.getStock());
            }
            
            cartItem.setQuantity(newQuantity);
            CartItem savedItem = cartItemRepository.save(cartItem);
            return CartItemDTO.fromEntity(savedItem);
        } else {
            // Create new cart item
            // Check stock availability
            if (quantity > product.getStock()) {
                throw new RuntimeException("Insufficient stock. Available: " + product.getStock());
            }
            
            CartItem cartItem = new CartItem();
            cartItem.setUser(user);
            cartItem.setProduct(product);
            cartItem.setQuantity(quantity);
            
            CartItem savedItem = cartItemRepository.save(cartItem);
            return CartItemDTO.fromEntity(savedItem);
        }
    }

    /**
     * Get all cart items for a user
     * 
     * @param userId User ID
     * @return List of cart items
     */
    public List<CartItemDTO> getCartItems(Long userId) {
        return cartItemRepository.findByUserId(userId).stream()
                .map(CartItemDTO::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Update cart item quantity
     * 
     * @param userId User ID
     * @param cartItemId Cart item ID
     * @param quantity New quantity
     * @return CartItemDTO of updated cart item
     * @throws RuntimeException if cart item or product not found, or insufficient stock
     */
    public CartItemDTO updateCartItem(Long userId, Long cartItemId, Integer quantity) {
        Optional<CartItem> cartItemOptional = cartItemRepository.findById(cartItemId);
        
        if (cartItemOptional.isEmpty()) {
            throw new RuntimeException("Cart item not found");
        }
        
        CartItem cartItem = cartItemOptional.get();
        
        // Verify cart item belongs to user
        if (!cartItem.getUser().getId().equals(userId)) {
            throw new RuntimeException("Cart item does not belong to user");
        }
        
        // Check stock availability
        Product product = cartItem.getProduct();
        if (quantity > product.getStock()) {
            throw new RuntimeException("Insufficient stock. Available: " + product.getStock());
        }
        
        cartItem.setQuantity(quantity);
        CartItem savedItem = cartItemRepository.save(cartItem);
        return CartItemDTO.fromEntity(savedItem);
    }

    /**
     * Remove item from cart
     * 
     * @param userId User ID
     * @param cartItemId Cart item ID to remove
     * @throws RuntimeException if cart item not found or doesn't belong to user
     */
    public void removeFromCart(Long userId, Long cartItemId) {
        Optional<CartItem> cartItemOptional = cartItemRepository.findById(cartItemId);
        
        if (cartItemOptional.isEmpty()) {
            throw new RuntimeException("Cart item not found");
        }
        
        CartItem cartItem = cartItemOptional.get();
        
        // Verify cart item belongs to user
        if (!cartItem.getUser().getId().equals(userId)) {
            throw new RuntimeException("Cart item does not belong to user");
        }
        
        cartItemRepository.delete(cartItem);
    }

    /**
     * Clear entire cart for a user
     * 
     * Used after order is placed successfully.
     * 
     * @param userId User ID
     */
    public void clearCart(Long userId) {
        cartItemRepository.deleteByUserId(userId);
    }

    /**
     * Calculate total cart value
     * 
     * @param userId User ID
     * @return Total amount in INR
     */
    public Double getCartTotal(Long userId) {
        List<CartItem> cartItems = cartItemRepository.findByUserId(userId);
        return cartItems.stream()
                .mapToDouble(item -> item.getProduct().getPrice() * item.getQuantity())
                .sum();
    }
}

