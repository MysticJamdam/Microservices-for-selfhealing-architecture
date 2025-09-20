package com.jamdam.Order.dto;

import lombok.Data;

@Data
public class CartItemRequest {
    private Integer productId;
    private int quantity;
}

