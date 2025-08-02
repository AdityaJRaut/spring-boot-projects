package com.ecommerce.cart.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.auth.entity.User;
import com.ecommerce.cart.dto.CartItemRequestDto;
import com.ecommerce.cart.dto.CartItemResponseDto;
import com.ecommerce.cart.service.CartService;

@RestController
@RequestMapping("/api/cart")
public class CartController {

	@Autowired
	private CartService cartService;

	@PostMapping
	public ResponseEntity<CartItemResponseDto> addToCart(@RequestBody CartItemRequestDto requestDto,
			Authentication auth) {
		String username = ((User) auth.getPrincipal()).getUsername();
		return ResponseEntity.ok(cartService.addToCart(username, requestDto));
	}

	@GetMapping
	public ResponseEntity<List<CartItemResponseDto>> getCartItems(Authentication auth) {
		String username = ((User) auth.getPrincipal()).getUsername();
		return ResponseEntity.ok(cartService.getUserCart(username));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> removeItem(@PathVariable Long id, Authentication auth) {
		cartService.removeFromCart(id, ((User) auth.getPrincipal()).getUsername());
		return new ResponseEntity<>("Item removed with id "+id,HttpStatus.NO_CONTENT);
	}
}
