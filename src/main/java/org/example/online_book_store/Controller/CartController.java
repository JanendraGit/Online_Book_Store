package org.example.online_book_store.Controller;

import org.example.online_book_store.DTO.Request.CartItemRequest;
import org.example.online_book_store.DTO.Response.CartItemResponse;
import org.example.online_book_store.Service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    // In a real application, userId would come from the authenticated user context
    // For simplicity, we'll pass it as a request parameter or path variable here

    @PostMapping("/{userId}")
    public ResponseEntity<CartItemResponse> addToCart(@PathVariable Long userId, @RequestBody CartItemRequest cartItemRequest) {
        return ResponseEntity.ok(cartService.addToCart(userId, cartItemRequest));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<CartItemResponse>> getCartItems(@PathVariable Long userId) {
        return ResponseEntity.ok(cartService.getCartItems(userId));
    }

    @DeleteMapping("/{userId}/{cartItemId}")
    public ResponseEntity<Void> removeFromCart(@PathVariable Long userId, @PathVariable Long cartItemId) {
        cartService.removeFromCart(userId, cartItemId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> clearCart(@PathVariable Long userId) {
        cartService.clearCart(userId);
        return ResponseEntity.noContent().build();
    }
}
