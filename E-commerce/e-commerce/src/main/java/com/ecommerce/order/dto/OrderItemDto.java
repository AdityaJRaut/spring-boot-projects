package com.ecommerce.order.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OrderItemDto {
    private String productName;
    private double price;
    private int quantity;
}
