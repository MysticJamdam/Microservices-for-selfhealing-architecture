package com.jamdam.Order.dto;


import com.jamdam.Order.model.OrderStatus;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderResponse {
    private Integer id;
    private Integer userId;
    private BigDecimal totalAmount;
    private List<OrderItemDTO> items;
    private OrderStatus orderStatus;
    private LocalDateTime createdAt;
}