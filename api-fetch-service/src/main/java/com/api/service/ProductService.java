package com.api.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.api.entity.Product;
import com.api.repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
	ProductRepository productRepository;
	
	public List<Product> getProducts()
	{
		return productRepository.findAll();
	}
	
	public List<Product> addProducts(@RequestBody List<Product> products)
	{
		return productRepository.saveAll(products);
	}

	public Product addProduct(Product product) {
		return productRepository.save(product);
	}
}
