package com.ecommerce.order.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OrderResponseDto {
    private Long orderId;
    private LocalDateTime orderTime;
    private double totalAmount;
    private List<OrderItemDto> items;
}
