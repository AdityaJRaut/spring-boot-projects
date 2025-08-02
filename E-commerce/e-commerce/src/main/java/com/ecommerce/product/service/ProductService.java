package com.ecommerce.product.service;

import java.util.List;

import com.ecommerce.product.dto.ProductRequestDto;
import com.ecommerce.product.dto.ProductResponseDto;

public interface ProductService {
	ProductResponseDto addProduct(ProductRequestDto dto);

	List<ProductResponseDto> getAllProducts();

	ProductResponseDto getProductById(Long id);

	ProductResponseDto updateProduct(Long id, ProductRequestDto dto);

	void deleteProduct(Long id);

	List<ProductResponseDto> getAllProductsByCategory(String categoryName);
}
