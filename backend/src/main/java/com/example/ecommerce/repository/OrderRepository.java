package com.example.ecommerce.repository;

import com.example.ecommerce.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Order Repository
 * 
 * Provides database operations for Order entities.
 * Spring Data JPA automatically implements these methods.
 */
@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    /**
     * Find all orders for a specific user
     * Used to display user's order history
     * 
     * @param userId ID of the user
     * @return List of orders placed by this user
     */
    List<Order> findByUserIdOrderByCreatedAtDesc(Long userId);

    /**
     * Find an order by its order number
     * 
     * @param orderNumber Unique order number
     * @return Optional containing the order if found
     */
    Optional<Order> findByOrderNumber(String orderNumber);

    /**
     * Find an order by Razorpay order ID
     * Used for payment verification
     * 
     * @param razorpayOrderId Razorpay order ID
     * @return Optional containing the order if found
     */
    Optional<Order> findByRazorpayOrderId(String razorpayOrderId);
}

