package com.jamdam.Order.Controller;

import com.jamdam.Order.Repository.OrderRepository;
import com.jamdam.Order.Services.OrderService;
import com.jamdam.Order.dto.OrderResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderRepository orderRepository;
    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<?> addorder(@RequestHeader("X-User-ID") String userID) {
        try {
            // SUCCESS PATH:
            // 1. Call the service directly.
            OrderResponse response = orderService.placeOrder(userID);

            // 2. If it succeeds, return the response with a CREATED (201) status.
            return new ResponseEntity<>(response, HttpStatus.CREATED);

        } catch (IllegalStateException e) {
            // FAILURE PATH:
            // 1. If the service throws an exception (e.g., for an empty cart), catch it.

            // 2. Return the exception's message with a BAD_REQUEST (400) status.
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
}