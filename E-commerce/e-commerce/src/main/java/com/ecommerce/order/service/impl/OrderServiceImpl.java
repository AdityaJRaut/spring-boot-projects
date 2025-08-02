package com.ecommerce.order.service.impl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.auth.entity.User;
import com.ecommerce.auth.repository.UserRepository;
import com.ecommerce.entity.CartItem;
import com.ecommerce.entity.Order;
import com.ecommerce.entity.OrderItem;
import com.ecommerce.entity.Product;
import com.ecommerce.order.dto.OrderItemDto;
import com.ecommerce.order.dto.OrderResponseDto;
import com.ecommerce.order.service.OrderService;
import com.ecommerce.repository.CartItemRepository;
import com.ecommerce.repository.OrderRepository;
import com.ecommerce.repository.ProductRepository;

@Service
public class OrderServiceImpl implements OrderService {

	@Autowired
	private OrderRepository orderRepository;
	@Autowired
	private CartItemRepository cartItemRepository;
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private ProductRepository productRepository;

	@Override
	public OrderResponseDto placeOrder(String username) {
		User user = userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));

		List<CartItem> cartItems = cartItemRepository.findByUser(user);
		if (cartItems.isEmpty())
			throw new RuntimeException("Cart is empty");

		List<OrderItem> orderItems = new ArrayList<>();
		double total = 0;

		for (CartItem cart : cartItems) {
			Product product = cart.getProduct();

			// Inventory change after product added from cart to order
			if (product.getQuantity() < cart.getQuantity()) {
				throw new RuntimeException("Insufficient stock for " + product.getName());
			}
			// product quantity is set and saved to particular product
			product.setQuantity(product.getQuantity() - cart.getQuantity());
			// System.out.println(product);
			productRepository.save(product);
			// orderItem object populated
			OrderItem orderItem = OrderItem.builder().product(product).productName(product.getName())
					.price(product.getPrice()).quantity(cart.getQuantity()).build();
			// orderitem added to list of orderitems
			orderItems.add(orderItem);
			// total of all the cart items amount is populated
			total += product.getPrice() * cart.getQuantity();
		}

		Order order = Order.builder().user(user).orderTime(LocalDateTime.now()).totalAmount(total)
				.items(new ArrayList<>()).build();

		// Assign order to each item
		for (OrderItem item : orderItems) {
			item.setOrder(order);
			order.getItems().add(item);
		}

		Order savedOrder = orderRepository.save(order);

		// Clear cart
		cartItemRepository.deleteAll(cartItems);

		return mapToDto(savedOrder);
	}

	@Override
	public List<OrderResponseDto> getUserOrders(String username) {
		User user = userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));

		return orderRepository.findByUser(user).stream().map(this::mapToDto).collect(Collectors.toList());
	}

	private OrderResponseDto mapToDto(Order order) {
		List<OrderItemDto> items = order.getItems().stream()
				.map(item -> new OrderItemDto(item.getProductName(), item.getPrice(), item.getQuantity()))
				.collect(Collectors.toList());

		return new OrderResponseDto(order.getId(), order.getOrderTime(), order.getTotalAmount(), items);
	}
}
