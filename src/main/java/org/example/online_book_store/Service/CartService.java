package org.example.online_book_store.Service;

import org.example.online_book_store.DTO.Request.CartItemRequest;
import org.example.online_book_store.DTO.Response.CartItemResponse;

import java.util.List;

public interface CartService {
    CartItemResponse addToCart(Long userId, CartItemRequest cartItemRequest);
    List<CartItemResponse> getCartItems(Long userId);
    void removeFromCart(Long userId, Long cartItemId);
    void clearCart(Long userId);
}
