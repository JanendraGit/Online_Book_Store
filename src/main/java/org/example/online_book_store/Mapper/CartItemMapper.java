package org.example.online_book_store.Mapper;

import org.example.online_book_store.DTO.Response.CartItemResponse;
import org.example.online_book_store.model.CartItem;
import org.springframework.stereotype.Component;

@Component
public class CartItemMapper {
    public CartItemResponse toResponse(CartItem cartItem) {
        if (cartItem == null) return null;
        CartItemResponse response = new CartItemResponse();
        response.setId(cartItem.getId());
        response.setBookId(cartItem.getBook().getId());
        response.setBookTitle(cartItem.getBook().getTitle());
        response.setCoverUrl(cartItem.getBook().getCoverUrl());
        response.setPrice(cartItem.getBook().getPrice());
        response.setQuantity(cartItem.getQuantity());
        return response;
    }
}
