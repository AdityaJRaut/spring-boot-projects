package com.ecommerce.order.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.auth.entity.User;
import com.ecommerce.order.dto.OrderResponseDto;
import com.ecommerce.order.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

	@Autowired
	private OrderService orderService;

	@PostMapping("/place")
	public ResponseEntity<OrderResponseDto> placeOrder(Authentication auth) {
		String username = ((User) auth.getPrincipal()).getUsername();
		return ResponseEntity.ok(orderService.placeOrder(username));
	}

	@GetMapping
	public ResponseEntity<List<OrderResponseDto>> getOrders(Authentication auth) {
		String username = ((User) auth.getPrincipal()).getUsername();
		return ResponseEntity.ok(orderService.getUserOrders(username));
	}
}
