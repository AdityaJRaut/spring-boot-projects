package com.productservice.service;

import java.util.List;

import com.productservice.dto.CategoryRequestDto;
import com.productservice.dto.CategoryResponseDto;

public interface CategoryService {
	CategoryResponseDto createCategory(CategoryRequestDto dto);

	List<CategoryResponseDto> getAllCategories();
}
