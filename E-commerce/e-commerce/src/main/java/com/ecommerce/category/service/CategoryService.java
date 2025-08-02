package com.ecommerce.category.service;

import java.util.List;

import com.ecommerce.category.dto.CategoryRequestDto;
import com.ecommerce.category.dto.CategoryResponseDto;

public interface CategoryService {
    CategoryResponseDto createCategory(CategoryRequestDto dto);
    List<CategoryResponseDto> getAllCategories();
}
