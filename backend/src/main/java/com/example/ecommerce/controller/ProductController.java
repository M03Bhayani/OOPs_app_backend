package com.example.ecommerce.controller;

import com.example.ecommerce.dto.ApiResponse;
import com.example.ecommerce.dto.ProductDTO;
import com.example.ecommerce.model.Product;
import com.example.ecommerce.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Product Controller
 * 
 * REST API endpoints for product management.
 * Handles product creation, retrieval, search, and updates.
 * 
 * Base URL: /api/products
 */
@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {

    @Autowired
    private ProductService productService;

    /**
     * Create a new product
     * 
     * Creates a product that can be sold on the platform.
     * Only users with RETAILER or WHOLESALER account type can create products.
     * 
     * POST /api/products?sellerId={sellerId}
     * 
     * @param product Product entity with product details
     * @param sellerId ID of the seller (user) creating the product
     * @return ApiResponse with created product data
     */
    @PostMapping
    public ResponseEntity<ApiResponse<ProductDTO>> createProduct(
            @RequestBody Product product,
            @RequestParam Long sellerId) {
        try {
            ProductDTO productDTO = productService.createProduct(product, sellerId);
            return ResponseEntity.ok(ApiResponse.success("Product created successfully", productDTO));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    /**
     * Get all products
     * 
     * Retrieves list of all available products.
     * 
     * GET /api/products
     * 
     * @return ApiResponse with list of all products
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<ProductDTO>>> getAllProducts() {
        List<ProductDTO> products = productService.getAllProducts();
        return ResponseEntity.ok(ApiResponse.success("Products retrieved successfully", products));
    }

    /**
     * Get product by ID
     * 
     * Retrieves detailed information about a specific product.
     * 
     * GET /api/products/{productId}
     * 
     * @param productId Product ID
     * @return ApiResponse with product data
     */
    @GetMapping("/{productId}")
    public ResponseEntity<ApiResponse<ProductDTO>> getProductById(@PathVariable Long productId) {
        try {
            ProductDTO productDTO = productService.getProductById(productId);
            return ResponseEntity.ok(ApiResponse.success("Product retrieved successfully", productDTO));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    /**
     * Search products by name
     * 
     * Performs case-insensitive search on product names.
     * 
     * GET /api/products/search?name={productName}
     * 
     * @param name Product name to search for
     * @return ApiResponse with list of matching products
     */
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<ProductDTO>>> searchProducts(@RequestParam String name) {
        List<ProductDTO> products = productService.searchProducts(name);
        return ResponseEntity.ok(ApiResponse.success("Search completed", products));
    }

    /**
     * Get products by seller
     * 
     * Retrieves all products sold by a specific seller.
     * 
     * GET /api/products/seller/{sellerId}
     * 
     * @param sellerId Seller (user) ID
     * @return ApiResponse with list of seller's products
     */
    @GetMapping("/seller/{sellerId}")
    public ResponseEntity<ApiResponse<List<ProductDTO>>> getProductsBySeller(@PathVariable Long sellerId) {
        List<ProductDTO> products = productService.getProductsBySeller(sellerId);
        return ResponseEntity.ok(ApiResponse.success("Products retrieved successfully", products));
    }

    /**
     * Update product
     * 
     * Updates product information like name, description, price, stock, etc.
     * 
     * PUT /api/products/{productId}
     * 
     * @param productId Product ID to update
     * @param updatedProduct Product entity with updated information
     * @return ApiResponse with updated product data
     */
    @PutMapping("/{productId}")
    public ResponseEntity<ApiResponse<ProductDTO>> updateProduct(
            @PathVariable Long productId,
            @RequestBody Product updatedProduct) {
        try {
            ProductDTO productDTO = productService.updateProduct(productId, updatedProduct);
            return ResponseEntity.ok(ApiResponse.success("Product updated successfully", productDTO));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }

    /**
     * Delete product
     * 
     * Removes a product from the platform.
     * 
     * DELETE /api/products/{productId}
     * 
     * @param productId Product ID to delete
     * @return ApiResponse with success message
     */
    @DeleteMapping("/{productId}")
    public ResponseEntity<ApiResponse<Void>> deleteProduct(@PathVariable Long productId) {
        try {
            productService.deleteProduct(productId);
            return ResponseEntity.ok(ApiResponse.success("Product deleted successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error(e.getMessage()));
        }
    }
}

