package com.product_service.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.product_service.entity.Product;
import com.product_service.entity.User;
import com.product_service.service.ProductService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;

@RestController
@RequestMapping("/api/products")
public class ProductController {

	@Autowired
	ProductService productService;

	@Autowired
	RestTemplate restTemplate;

	@PostMapping
	public ResponseEntity<Product> addProduct(@RequestBody Product product) {
		return new ResponseEntity<Product>(productService.addProduct(product), HttpStatus.CREATED);
	}

	@GetMapping("/{id}")
	@CircuitBreaker(name = "productServiceBreak", fallbackMethod = "getProductServiceDown")
	public ResponseEntity<Product> getProduct(@PathVariable int id) {
		return new ResponseEntity<Product>(productService.getProduct(id), HttpStatus.OK);
	}

	public ResponseEntity<String> getProductServiceDown() {

		return new ResponseEntity<String>("Service Down", HttpStatus.BAD_REQUEST);
	}

	@GetMapping
	public ResponseEntity<List<Product>> getAllProducts() {
		Product[] products = restTemplate.getForObject("https://fakestoreapi.com/products", Product[].class);
		List<Product> allProducts = Arrays.asList(products); 
		return new ResponseEntity<List<Product>>(allProducts, HttpStatus.ACCEPTED);
	}

	@GetMapping("/users/{userId}")
	@Retry(name = "retryModel", fallbackMethod = "getProductServiceDown")
	public ResponseEntity<User> getUsers(@PathVariable int userId) {
		ResponseEntity<User> user = restTemplate.getForEntity("http://user-service/api/users/" + userId, User.class);
		System.out.println(user.getBody());
		// System.out.println(user);
		return new ResponseEntity<User>(user.getBody(), user.getStatusCode());
	}
}
