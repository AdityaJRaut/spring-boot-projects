package com.ecommerce.cart.service.Impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.auth.entity.User;
import com.ecommerce.auth.repository.UserRepository;
import com.ecommerce.cart.dto.CartItemRequestDto;
import com.ecommerce.cart.dto.CartItemResponseDto;
import com.ecommerce.cart.service.CartService;
import com.ecommerce.entity.CartItem;
import com.ecommerce.entity.Product;
import com.ecommerce.repository.CartItemRepository;
import com.ecommerce.repository.ProductRepository;

@Service
public class CartServiceImpl implements CartService {

	@Autowired
	private CartItemRepository cartItemRepository;

	@Autowired
	private ProductRepository productRepository;

	@Autowired
	private UserRepository userRepository;

	@Override
	public CartItemResponseDto addToCart(String username, CartItemRequestDto dto) {
		
		User user = userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));

		Product product = productRepository.findById(dto.getProductId())
				.orElseThrow(() -> new RuntimeException("Product not found"));

		CartItem cartItem = CartItem.builder().user(user).product(product).quantity(dto.getQuantity()).build();

		cartItemRepository.save(cartItem);

		return mapToDto(cartItem);
	}

	@Override
	public List<CartItemResponseDto> getUserCart(String username) {
		User user = userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));

		return cartItemRepository.findByUser(user).stream().map(this::mapToDto).collect(Collectors.toList());
	}

	@Override
	public void removeFromCart(Long cartItemId, String username) {
		cartItemRepository.deleteById(cartItemId);
	}

	private CartItemResponseDto mapToDto(CartItem cartItem) {
		double total = cartItem.getProduct().getPrice() * cartItem.getQuantity();
		return new CartItemResponseDto(cartItem.getId(), cartItem.getProduct().getName(), cartItem.getQuantity(),
				cartItem.getProduct().getPrice(), total);
	}
}
