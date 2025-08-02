package com.ecommerce.order.service;

import java.util.List;

import com.ecommerce.order.dto.OrderResponseDto;

public interface OrderService {
    OrderResponseDto placeOrder(String username);
    List<OrderResponseDto> getUserOrders(String username);
}
