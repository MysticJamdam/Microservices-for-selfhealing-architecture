package com.jamdam.Order.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Entity
@NoArgsConstructor
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String productId;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;
    private BigDecimal price;
    private Integer quantity;
}
