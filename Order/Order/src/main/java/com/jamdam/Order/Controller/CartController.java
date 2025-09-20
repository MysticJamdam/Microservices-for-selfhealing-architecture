package com.jamdam.Order.Controller;


import com.jamdam.Order.Services.CartService;
import com.jamdam.Order.dto.CartItemRequest;
import com.jamdam.Order.model.CartItem;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping("/{userId}")
    public ResponseEntity<Void> addToCart(@PathVariable Integer userId, @RequestBody CartItemRequest request) {
        cartService.addToCart(userId, request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<CartItem>> getAllFromCart(@PathVariable Integer userId) {
        List<CartItem> cartItems = cartService.getAllFromCart(userId);
        return ResponseEntity.ok(cartItems);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> clearCart(@PathVariable Integer userId) {
        cartService.clearCart(userId);
        return ResponseEntity.noContent().build();
    }
}