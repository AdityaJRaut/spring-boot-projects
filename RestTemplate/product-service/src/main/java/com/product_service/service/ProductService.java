package com.product_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.product_service.entity.Product;
import com.product_service.repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
	ProductRepository productRepository;
	public Product addProduct(Product product) {
		return productRepository.save(product);}

	public Product getProduct(int id) {
		return productRepository.findById(id).orElseThrow(()->new IllegalArgumentException("No Product Found"));
	}

	
}
