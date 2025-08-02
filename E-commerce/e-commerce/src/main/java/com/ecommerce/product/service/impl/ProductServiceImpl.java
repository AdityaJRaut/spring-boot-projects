package com.ecommerce.product.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.entity.Category;
import com.ecommerce.entity.Product;
import com.ecommerce.product.dto.ProductRequestDto;
import com.ecommerce.product.dto.ProductResponseDto;
import com.ecommerce.product.service.ProductService;
import com.ecommerce.repository.CategoryRepository;
import com.ecommerce.repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {

	@Autowired
	private ProductRepository productRepository;
	
	@Autowired
	private CategoryRepository categoryRepository;

	@Override
	public ProductResponseDto addProduct(ProductRequestDto dto) {
		Category category = categoryRepository.findById(dto.getCategoryId())
		        .orElseThrow(() -> new RuntimeException("Category not found"));

		Product product = Product.builder().name(dto.getName()).description(dto.getDescription()).price(dto.getPrice())
				.quantity(dto.getQuantity()).build();
		product.setCategory(category);
		productRepository.save(product);
		return mapToDto(product);
	}

	@Override
	public List<ProductResponseDto> getAllProducts() {
		return productRepository.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
	}
	
	@Override
	public List<ProductResponseDto> getAllProductsByCategory(String categoryName) {
		return productRepository.findAllByCategoryName(categoryName).stream().map(this::mapToDto).collect(Collectors.toList());
	}

	@Override
	public ProductResponseDto getProductById(Long id) {
		Product product = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
		return mapToDto(product);
	}

	@Override
	public ProductResponseDto updateProduct(Long id, ProductRequestDto dto) {
		Category category = categoryRepository.findById(dto.getCategoryId())
		        .orElseThrow(() -> new RuntimeException("Category not found"));
		Product product = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));

		product.setName(dto.getName());
		product.setDescription(dto.getDescription());
		product.setPrice(dto.getPrice());
		product.setQuantity(dto.getQuantity());
		product.setCategory(category);
		productRepository.save(product);
		return mapToDto(product);
	}

	@Override
	public void deleteProduct(Long id) {
		productRepository.deleteById(id);
	}

	private ProductResponseDto mapToDto(Product product) {
		return new ProductResponseDto(product.getId(), product.getName(), product.getDescription(), product.getPrice(),
				product.getQuantity(),product.getCategory().getName());
	}
}
