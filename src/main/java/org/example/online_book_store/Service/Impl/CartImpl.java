package org.example.online_book_store.Service.Impl;

import org.example.online_book_store.DTO.Request.CartItemRequest;
import org.example.online_book_store.DTO.Response.CartItemResponse;
import org.example.online_book_store.Exception.BookException;
import org.example.online_book_store.Exception.CartException;
import org.example.online_book_store.Exception.UserException;
import org.example.online_book_store.Mapper.CartItemMapper;
import org.example.online_book_store.Repository.BookRepository;
import org.example.online_book_store.Repository.CartItemRepository;
import org.example.online_book_store.Repository.UserRepository;
import org.example.online_book_store.Service.CartService;
import org.example.online_book_store.model.Book;
import org.example.online_book_store.model.CartItem;
import org.example.online_book_store.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CartImpl implements CartService {

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private CartItemMapper cartItemMapper;

    @Override
    public CartItemResponse addToCart(Long userId, CartItemRequest cartItemRequest) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserException("User not found"));
        Book book = bookRepository.findById(cartItemRequest.getBookId())
                .orElseThrow(() -> new BookException("Book not found"));

        Optional<CartItem> existingItem = cartItemRepository.findByUserAndBookId(user, book.getId());

        CartItem cartItem;
        if (existingItem.isPresent()) {
            cartItem = existingItem.get();
            cartItem.setQuantity(cartItem.getQuantity() + cartItemRequest.getQuantity());
        } else {
            cartItem = new CartItem();
            cartItem.setUser(user);
            cartItem.setBook(book);
            cartItem.setQuantity(cartItemRequest.getQuantity());
        }

        CartItem savedItem = cartItemRepository.save(cartItem);
        return cartItemMapper.toResponse(savedItem);
    }

    @Override
    public List<CartItemResponse> getCartItems(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserException("User not found"));
        return cartItemRepository.findByUser(user).stream()
                .map(cartItemMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void removeFromCart(Long userId, Long cartItemId) {
        CartItem cartItem = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new CartException("Cart item not found"));
        
        if (!cartItem.getUser().getId().equals(userId)) {
            throw new CartException("You are not authorized to remove this item");
        }
        
        cartItemRepository.delete(cartItem);
    }

    @Override
    @Transactional
    public void clearCart(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserException("User not found"));
        cartItemRepository.deleteByUser(user);
    }
}
