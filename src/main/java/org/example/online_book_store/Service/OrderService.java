package org.example.online_book_store.Service;

import org.example.online_book_store.DTO.Response.OrderResponse;

import java.util.List;

public interface OrderService {
    OrderResponse placeOrder(Long userId);
    List<OrderResponse> getUserOrders(Long userId);
    OrderResponse getOrderById(Long orderId);
}
