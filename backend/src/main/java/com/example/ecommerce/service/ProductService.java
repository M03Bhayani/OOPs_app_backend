package com.example.ecommerce.service;

import com.example.ecommerce.dto.ProductDTO;
import com.example.ecommerce.model.Product;
import com.example.ecommerce.model.User;
import com.example.ecommerce.repository.ProductRepository;
import com.example.ecommerce.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Product Service
 * 
 * Contains business logic for product management operations.
 * Handles product creation, retrieval, and search.
 */
@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    /**
     * Create a new product
     * 
     * Validates seller exists and creates a new product.
     * 
     * @param product Product entity to create
     * @param sellerId ID of the seller (user)
     * @return ProductDTO of the created product
     * @throws RuntimeException if seller not found
     */
    public ProductDTO createProduct(Product product, Long sellerId) {
        Optional<User> sellerOptional = userRepository.findById(sellerId);
        
        if (sellerOptional.isEmpty()) {
            throw new RuntimeException("Seller not found");
        }
        
        User seller = sellerOptional.get();
        product.setSeller(seller);
        
        Product savedProduct = productRepository.save(product);
        return ProductDTO.fromEntity(savedProduct);
    }

    /**
     * Get all products
     * 
     * @return List of all products
     */
    public List<ProductDTO> getAllProducts() {
        return productRepository.findAll().stream()
                .map(ProductDTO::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Get product by ID
     * 
     * @param productId Product ID
     * @return ProductDTO if found
     * @throws RuntimeException if product not found
     */
    public ProductDTO getProductById(Long productId) {
        Optional<Product> productOptional = productRepository.findById(productId);
        
        if (productOptional.isEmpty()) {
            throw new RuntimeException("Product not found");
        }
        
        return ProductDTO.fromEntity(productOptional.get());
    }

    /**
     * Search products by name
     * 
     * Performs case-insensitive search on product names.
     * 
     * @param name Product name to search for
     * @return List of matching products
     */
    public List<ProductDTO> searchProducts(String name) {
        return productRepository.findByNameContainingIgnoreCase(name).stream()
                .map(ProductDTO::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Get products by seller
     * 
     * @param sellerId Seller ID
     * @return List of products sold by this seller
     */
    public List<ProductDTO> getProductsBySeller(Long sellerId) {
        return productRepository.findBySellerId(sellerId).stream()
                .map(ProductDTO::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Update product
     * 
     * @param productId Product ID to update
     * @param updatedProduct Product entity with updated information
     * @return ProductDTO of updated product
     * @throws RuntimeException if product not found
     */
    public ProductDTO updateProduct(Long productId, Product updatedProduct) {
        Optional<Product> productOptional = productRepository.findById(productId);
        
        if (productOptional.isEmpty()) {
            throw new RuntimeException("Product not found");
        }
        
        Product product = productOptional.get();
        
        // Update fields
        if (updatedProduct.getName() != null) {
            product.setName(updatedProduct.getName());
        }
        if (updatedProduct.getDescription() != null) {
            product.setDescription(updatedProduct.getDescription());
        }
        if (updatedProduct.getPrice() != null) {
            product.setPrice(updatedProduct.getPrice());
        }
        if (updatedProduct.getImageUrl() != null) {
            product.setImageUrl(updatedProduct.getImageUrl());
        }
        if (updatedProduct.getStock() != null) {
            product.setStock(updatedProduct.getStock());
        }
        
        Product savedProduct = productRepository.save(product);
        return ProductDTO.fromEntity(savedProduct);
    }

    /**
     * Delete product
     * 
     * @param productId Product ID to delete
     * @throws RuntimeException if product not found
     */
    public void deleteProduct(Long productId) {
        if (!productRepository.existsById(productId)) {
            throw new RuntimeException("Product not found");
        }
        
        productRepository.deleteById(productId);
    }
}

