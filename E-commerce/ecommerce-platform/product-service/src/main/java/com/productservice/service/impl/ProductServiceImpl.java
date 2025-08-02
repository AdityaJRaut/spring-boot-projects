package com.productservice.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.productservice.dto.ProductRequestDto;
import com.productservice.dto.ProductResponseDto;
import com.productservice.entity.Category;
import com.productservice.entity.Product;
import com.productservice.repository.CategoryRepository;
import com.productservice.repository.ProductRepository;
import com.productservice.service.ProductService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

	private final ProductRepository productRepo;
	private final CategoryRepository categoryRepo;

	@Override
	public ProductResponseDto addProduct(ProductRequestDto dto) {
		Category category = categoryRepo.findById(dto.getCategoryId())
				.orElseThrow(() -> new RuntimeException("Category not found"));

		Product product = Product.builder().name(dto.getName()).description(dto.getDescription()).price(dto.getPrice())
				.quantity(dto.getQuantity()).category(category).build();

		productRepo.save(product);
		
		return new ProductResponseDto(product.getId(), product.getName(), product.getDescription(), product.getPrice(),
				product.getQuantity(), category.getName());
	}

	@Override
	public List<ProductResponseDto> getAllProducts() {
		return productRepo.findAll().stream().map(p -> new ProductResponseDto(p.getId(), p.getName(),
				p.getDescription(), p.getPrice(), p.getQuantity(), p.getCategory().getName()))
				.collect(Collectors.toList());
	}
}
