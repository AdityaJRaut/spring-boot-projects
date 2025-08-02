package com.ecommerce.cart.service;

import com.ecommerce.cart.dto.CartItemRequestDto;
import com.ecommerce.cart.dto.CartItemResponseDto;

import java.util.List;

public interface CartService {
    CartItemResponseDto addToCart(String username, CartItemRequestDto requestDto);
    List<CartItemResponseDto> getUserCart(String username);
    void removeFromCart(Long cartItemId, String username);
}
