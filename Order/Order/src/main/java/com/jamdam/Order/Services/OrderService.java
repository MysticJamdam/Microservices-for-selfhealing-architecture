package com.jamdam.Order.Services;

import com.jamdam.Order.Repository.OrderRepository;
import com.jamdam.Order.dto.OrderItemDTO;
import com.jamdam.Order.dto.OrderResponse;
import com.jamdam.Order.model.CartItem;
import com.jamdam.Order.model.Order;
import com.jamdam.Order.model.OrderItem;
import com.jamdam.Order.model.OrderStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final CartService cartService; // This service now returns List<CartItem>
    private final OrderRepository orderRepository;

    @Transactional
    public OrderResponse placeOrder(String userId) {
        // 1. Get the list of CartItem models directly from the Cart service.
        List<CartItem> cartItems = cartService.getAllFromCart(Integer.valueOf(userId));
        if (cartItems == null || cartItems.isEmpty()) {
            throw new IllegalStateException("Cannot place an order with an empty cart.");
        }

        // 2. Create the parent Order object.
        Order order = new Order();
        order.setUserId(String.valueOf(userId));
        order.setOrderStatus(OrderStatus.CONFIRMED);

        // 3. Convert CartItem models to OrderItem entities.
        List<OrderItem> orderItems = cartItems.stream().map(cartItem -> {
            OrderItem orderItem = new OrderItem();
            orderItem.setProductId(String.valueOf(cartItem.getProductId()));
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPrice(cartItem.getPrice()); // Get price directly from CartItem
            orderItem.setOrder(order);
            return orderItem;
        }).collect(Collectors.toList());

        // 4. Calculate the total price.
        BigDecimal totalPrice = orderItems.stream()
                .map(item -> item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        order.setTotalAmount(totalPrice);
        order.setItems(orderItems);

        // 5. Save the order and its items.
        Order savedOrder = orderRepository.save(order);

        // 6. Clear the cart.
        cartService.clearCart(Integer.valueOf(userId));

        // 7. Return the response.
        return mapOrderToOrderResponse(savedOrder);
    }

    private OrderResponse mapOrderToOrderResponse(Order order) {
        OrderResponse orderResponse = new OrderResponse();
        orderResponse.setId(order.getId());
        orderResponse.setUserId(Integer.valueOf(order.getUserId()));
        orderResponse.setOrderStatus(order.getOrderStatus());
        orderResponse.setTotalAmount(order.getTotalAmount());
        orderResponse.setCreatedAt(order.getCreatedAt());
        orderResponse.setItems(order.getItems().stream()
                .map(this::mapOrderItemToDTO)
                .collect(Collectors.toList()));
        return orderResponse;
    }

    private OrderItemDTO mapOrderItemToDTO(OrderItem orderItem) {
        OrderItemDTO dto = new OrderItemDTO();
        dto.setProductId(Integer.valueOf(orderItem.getProductId()));
        dto.setQuantity(orderItem.getQuantity());
        dto.setPrice(orderItem.getPrice());
        return dto;
    }
}