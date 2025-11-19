package com.example.ecommerce.dto;

import com.example.ecommerce.model.Order;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Order Data Transfer Object
 * 
 * Used for transferring order data in API requests/responses.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDTO {
    private Long id;
    private String orderNumber;
    private Long userId;
    private String userName;
    private List<OrderItemDTO> orderItems;
    private Double totalAmount;
    private Order.OrderStatus status;
    private Order.PaymentStatus paymentStatus;
    private String deliveryAddress;
    private LocalDateTime createdAt;

    /**
     * Converts Order entity to OrderDTO
     * 
     * @param order Order entity
     * @return OrderDTO
     */
    public static OrderDTO fromEntity(Order order) {
        return new OrderDTO(
            order.getId(),
            order.getOrderNumber(),
            order.getUser().getId(),
            order.getUser().getName(),
            order.getOrderItems().stream()
                .map(OrderItemDTO::fromEntity)
                .collect(Collectors.toList()),
            order.getTotalAmount(),
            order.getStatus(),
            order.getPaymentStatus(),
            order.getDeliveryAddress(),
            order.getCreatedAt()
        );
    }
}

