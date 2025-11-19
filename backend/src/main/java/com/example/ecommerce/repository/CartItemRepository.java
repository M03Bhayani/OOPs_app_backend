package com.example.ecommerce.repository;

import com.example.ecommerce.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Cart Item Repository
 * 
 * Provides database operations for CartItem entities.
 * Spring Data JPA automatically implements these methods.
 */
@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    /**
     * Find all cart items for a specific user
     * Used to display user's shopping cart
     * 
     * @param userId ID of the user
     * @return List of cart items for this user
     */
    List<CartItem> findByUserId(Long userId);

    /**
     * Find a specific cart item by user and product
     * Used to check if product already exists in cart
     * 
     * @param userId ID of the user
     * @param productId ID of the product
     * @return Optional containing the cart item if found
     */
    Optional<CartItem> findByUserIdAndProductId(Long userId, Long productId);

    /**
     * Delete all cart items for a user
     * Used when order is placed (cart is cleared)
     * 
     * @param userId ID of the user
     */
    void deleteByUserId(Long userId);
}

