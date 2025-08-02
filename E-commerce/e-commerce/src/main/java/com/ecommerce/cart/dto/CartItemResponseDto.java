package com.ecommerce.cart.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CartItemResponseDto {
	private Long id;
	private String productName;
	private int quantity;
	private double price;
	private double totalPrice;
}
