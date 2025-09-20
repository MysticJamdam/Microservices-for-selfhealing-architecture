package com.jamdam.Order.Services;


import com.jamdam.Order.Repository.CartItemRepository;
import com.jamdam.Order.clients.ProductServiceClient;
import com.jamdam.Order.clients.UserServiceClient;
import com.jamdam.Order.dto.CartItemRequest;
import com.jamdam.Order.dto.ProductResponse;
import com.jamdam.Order.dto.UserResponse;
import com.jamdam.Order.model.CartItem;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class CartService {

    private final CartItemRepository cartItemRepository;
    private final ProductServiceClient productServiceClient;
    private final UserServiceClient userServiceClient;


    public boolean addToCart(Integer userId, CartItemRequest request) {
        ProductResponse productResponse = productServiceClient.getProductDetails(String.valueOf(request.getProductId()));
        if(productResponse == null){
            return false;
        }

        if(productResponse.getQuantity() < request.getQuantity()){
            return false;
        }
        UserResponse userResponse = userServiceClient.getUserDetails(String.valueOf(userId));
        if(userResponse == null){
            return false;
        }
        return true;
    }

    /**
     * Retrieves all items from a user's cart.
     */
    public List<CartItem> getAllFromCart(Integer userId) {
        return cartItemRepository.findByUserId(userId).stream()
                .map(this::mapToCartItemResponse)
                .collect(Collectors.toList());
    }

    /**
     * Deletes all items from a user's cart.
     */
    public void clearCart(Integer userId) {
        cartItemRepository.deleteByUserId(userId);
    }

    /**
     * Maps a CartItem entity to a CartItemResponse DTO.
     */
    private CartItem mapToCartItemResponse(CartItem cartItem) {
        CartItem response = new CartItem();
        response.setId(cartItem.getId());
        response.setProductId(cartItem.getProductId());
        response.setQuantity(cartItem.getQuantity());
        return response;
    }
}