package org.example.online_book_store.Service.Impl;

import org.example.online_book_store.DTO.Response.OrderResponse;
import org.example.online_book_store.Exception.OrderException;
import org.example.online_book_store.Exception.UserException;
import org.example.online_book_store.Mapper.OrderMapper;
import org.example.online_book_store.Repository.CartItemRepository;
import org.example.online_book_store.Repository.OrderRepository;
import org.example.online_book_store.Repository.UserRepository;
import org.example.online_book_store.Service.OrderService;
import org.example.online_book_store.model.CartItem;
import org.example.online_book_store.model.Order;
import org.example.online_book_store.model.OrderItem;
import org.example.online_book_store.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private OrderMapper orderMapper;

    @Override
    @Transactional
    public OrderResponse placeOrder(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserException("User not found"));

        List<CartItem> cartItems = cartItemRepository.findByUser(user);
        if (cartItems.isEmpty()) {
            throw new OrderException("Cart is empty");
        }

        Order order = new Order();
        order.setUser(user);
        
        List<OrderItem> orderItems = new ArrayList<>();
        BigDecimal totalAmount = BigDecimal.ZERO;

        for (CartItem cartItem : cartItems) {
            OrderItem orderItem = new OrderItem();
            orderItem.setBook(cartItem.getBook());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPriceAtPurchase(cartItem.getBook().getPrice());
            
            BigDecimal itemTotal = cartItem.getBook().getPrice().multiply(BigDecimal.valueOf(cartItem.getQuantity()));
            totalAmount = totalAmount.add(itemTotal);
            
            orderItems.add(orderItem);
        }

        order.setItems(orderItems);
        order.setTotalAmount(totalAmount);
        order.setStatus("CREATED");

        Order savedOrder = orderRepository.save(order);
        
        // Clear cart after order is placed
        cartItemRepository.deleteByUser(user);

        return orderMapper.toResponse(savedOrder);
    }

    @Override
    public List<OrderResponse> getUserOrders(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserException("User not found"));
        return orderRepository.findByUser(user).stream()
                .map(orderMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public OrderResponse getOrderById(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderException("Order not found"));
        return orderMapper.toResponse(order);
    }
}
