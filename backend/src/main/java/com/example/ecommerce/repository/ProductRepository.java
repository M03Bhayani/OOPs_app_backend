package com.example.ecommerce.repository;

import com.example.ecommerce.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Product Repository
 * 
 * Provides database operations for Product entities.
 * Spring Data JPA automatically implements these methods.
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    /**
     * Find all products by seller (user)
     * 
     * @param sellerId ID of the seller
     * @return List of products sold by this seller
     */
    List<Product> findBySellerId(Long sellerId);

    /**
     * Find products by name (case-insensitive search)
     * 
     * @param name Product name to search for
     * @return List of products matching the name
     */
    List<Product> findByNameContainingIgnoreCase(String name);
}

