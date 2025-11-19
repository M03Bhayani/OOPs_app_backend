package com.example.ecommerce.dto;

import com.example.ecommerce.model.CartItem;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Cart Item Data Transfer Object
 * 
 * Used for transferring cart item data in API requests/responses.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItemDTO {
    private Long id;
    private Long productId;
    private String productName;
    private String productImageUrl;
    private Double productPrice;
    private Integer quantity;
    private Double totalPrice;

    /**
     * Converts CartItem entity to CartItemDTO
     * 
     * @param cartItem CartItem entity
     * @return CartItemDTO
     */
    public static CartItemDTO fromEntity(CartItem cartItem) {
        return new CartItemDTO(
            cartItem.getId(),
            cartItem.getProduct().getId(),
            cartItem.getProduct().getName(),
            cartItem.getProduct().getImageUrl(),
            cartItem.getProduct().getPrice(),
            cartItem.getQuantity(),
            cartItem.getProduct().getPrice() * cartItem.getQuantity()
        );
    }
}

