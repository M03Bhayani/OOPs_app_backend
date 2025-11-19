package com.example.ecommerce.dto;

import com.example.ecommerce.model.Product;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Product Data Transfer Object
 * 
 * Used for transferring product data in API requests/responses.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {
    private Long id;
    private String name;
    private String description;
    private Double price;
    private String imageUrl;
    private Integer stock;
    private Long sellerId;
    private String sellerName;

    /**
     * Converts Product entity to ProductDTO
     * 
     * @param product Product entity
     * @return ProductDTO
     */
    public static ProductDTO fromEntity(Product product) {
        return new ProductDTO(
            product.getId(),
            product.getName(),
            product.getDescription(),
            product.getPrice(),
            product.getImageUrl(),
            product.getStock(),
            product.getSeller().getId(),
            product.getSeller().getName()
        );
    }
}

