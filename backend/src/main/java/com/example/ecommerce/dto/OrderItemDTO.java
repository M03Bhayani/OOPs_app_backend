package com.example.ecommerce.dto;

import com.example.ecommerce.model.OrderItem;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Order Item Data Transfer Object
 * 
 * Used for transferring order item data in API responses.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemDTO {
    private Long id;
    private Long productId;
    private String productName;
    private Integer quantity;
    private Double unitPrice;
    private Double totalPrice;

    /**
     * Converts OrderItem entity to OrderItemDTO
     * 
     * @param orderItem OrderItem entity
     * @return OrderItemDTO
     */
    public static OrderItemDTO fromEntity(OrderItem orderItem) {
        return new OrderItemDTO(
            orderItem.getId(),
            orderItem.getProduct().getId(),
            orderItem.getProduct().getName(),
            orderItem.getQuantity(),
            orderItem.getUnitPrice(),
            orderItem.getTotalPrice()
        );
    }
}

