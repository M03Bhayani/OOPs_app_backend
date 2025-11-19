package com.example.ecommerce.service;

import com.example.ecommerce.dto.OrderDTO;
import com.example.ecommerce.model.*;
import com.example.ecommerce.repository.CartItemRepository;
import com.example.ecommerce.repository.OrderRepository;
import com.example.ecommerce.repository.ProductRepository;
import com.example.ecommerce.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Order Service
 * 
 * Contains business logic for order management operations.
 * Handles order creation, retrieval, and status updates.
 */
@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CartService cartService;

    /**
     * Create order from cart
     * 
     * Converts all cart items into an order.
     * Reduces product stock and clears the cart.
     * 
     * @param userId User ID placing the order
     * @param deliveryAddress Delivery address for the order
     * @return OrderDTO of the created order
     * @throws RuntimeException if cart is empty, user not found, or insufficient stock
     */
    @Transactional
    public OrderDTO createOrder(Long userId, String deliveryAddress) {
        // Validate user exists
        Optional<User> userOptional = userRepository.findById(userId);
        if (userOptional.isEmpty()) {
            throw new RuntimeException("User not found");
        }
        User user = userOptional.get();

        // Get cart items
        List<CartItem> cartItems = cartItemRepository.findByUserId(userId);
        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        // Create order
        Order order = new Order();
        order.setUser(user);
        order.setDeliveryAddress(deliveryAddress);
        order.setStatus(Order.OrderStatus.PENDING);
        order.setPaymentStatus(Order.PaymentStatus.PENDING);

        // Generate order number
        String orderNumber = "ORD-" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd")) + 
                            "-" + System.currentTimeMillis() % 10000;
        order.setOrderNumber(orderNumber);

        // Calculate total and create order items
        double totalAmount = 0.0;
        for (CartItem cartItem : cartItems) {
            Product product = cartItem.getProduct();
            
            // Check stock availability
            if (cartItem.getQuantity() > product.getStock()) {
                throw new RuntimeException("Insufficient stock for product: " + product.getName() + 
                                         ". Available: " + product.getStock());
            }

            // Create order item
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setUnitPrice(product.getPrice());
            orderItem.setTotalPrice(product.getPrice() * cartItem.getQuantity());
            
            order.getOrderItems().add(orderItem);
            totalAmount += orderItem.getTotalPrice();

            // Reduce product stock
            product.setStock(product.getStock() - cartItem.getQuantity());
            productRepository.save(product);
        }

        order.setTotalAmount(totalAmount);
        Order savedOrder = orderRepository.save(order);

        // Clear cart after order creation
        cartService.clearCart(userId);

        return OrderDTO.fromEntity(savedOrder);
    }

    /**
     * Get order by ID
     * 
     * @param orderId Order ID
     * @return OrderDTO if found
     * @throws RuntimeException if order not found
     */
    public OrderDTO getOrderById(Long orderId) {
        Optional<Order> orderOptional = orderRepository.findById(orderId);
        
        if (orderOptional.isEmpty()) {
            throw new RuntimeException("Order not found");
        }
        
        return OrderDTO.fromEntity(orderOptional.get());
    }

    /**
     * Get all orders for a user
     * 
     * Returns user's order history sorted by creation date (newest first).
     * 
     * @param userId User ID
     * @return List of orders
     */
    public List<OrderDTO> getUserOrders(Long userId) {
        return orderRepository.findByUserIdOrderByCreatedAtDesc(userId).stream()
                .map(OrderDTO::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Update order status
     * 
     * @param orderId Order ID
     * @param status New order status
     * @return OrderDTO of updated order
     * @throws RuntimeException if order not found
     */
    public OrderDTO updateOrderStatus(Long orderId, Order.OrderStatus status) {
        Optional<Order> orderOptional = orderRepository.findById(orderId);
        
        if (orderOptional.isEmpty()) {
            throw new RuntimeException("Order not found");
        }
        
        Order order = orderOptional.get();
        order.setStatus(status);
        
        Order savedOrder = orderRepository.save(order);
        return OrderDTO.fromEntity(savedOrder);
    }

    /**
     * Update payment status
     * 
     * Called after payment verification.
     * 
     * @param orderId Order ID
     * @param paymentStatus New payment status
     * @param razorpayPaymentId Razorpay payment ID
     * @return OrderDTO of updated order
     * @throws RuntimeException if order not found
     */
    public OrderDTO updatePaymentStatus(Long orderId, Order.PaymentStatus paymentStatus, String razorpayPaymentId) {
        Optional<Order> orderOptional = orderRepository.findById(orderId);
        
        if (orderOptional.isEmpty()) {
            throw new RuntimeException("Order not found");
        }
        
        Order order = orderOptional.get();
        order.setPaymentStatus(paymentStatus);
        order.setRazorpayPaymentId(razorpayPaymentId);
        
        // If payment successful, confirm order
        if (paymentStatus == Order.PaymentStatus.PAID) {
            order.setStatus(Order.OrderStatus.CONFIRMED);
        }
        
        Order savedOrder = orderRepository.save(order);
        return OrderDTO.fromEntity(savedOrder);
    }

    /**
     * Get order by Razorpay order ID
     * 
     * Used for payment verification.
     * 
     * @param razorpayOrderId Razorpay order ID
     * @return OrderDTO if found
     * @throws RuntimeException if order not found
     */
    public OrderDTO getOrderByRazorpayOrderId(String razorpayOrderId) {
        Optional<Order> orderOptional = orderRepository.findByRazorpayOrderId(razorpayOrderId);
        
        if (orderOptional.isEmpty()) {
            throw new RuntimeException("Order not found");
        }
        
        return OrderDTO.fromEntity(orderOptional.get());
    }
}

