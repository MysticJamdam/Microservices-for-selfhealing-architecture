package com.jamdam.Order.clients;

import com.jamdam.Order.dto.ProductResponse;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

import java.util.Optional;

@HttpExchange
public interface ProductServiceClient {
    @GetExchange("/api/products/{id}")
    public ProductResponse getProductDetails(@PathVariable String id);
}
