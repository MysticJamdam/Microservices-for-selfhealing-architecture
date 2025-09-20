package com.jamdam.Order.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class OrderItemDTO {
    private Integer id;
    private Integer productId;
    private Integer quantity;
    private BigDecimal price;
}