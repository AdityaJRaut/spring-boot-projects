package com.ecommerce.category.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.category.dto.CategoryRequestDto;
import com.ecommerce.category.dto.CategoryResponseDto;
import com.ecommerce.category.service.CategoryService;
import com.ecommerce.entity.Category;
import com.ecommerce.repository.CategoryRepository;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired private CategoryRepository categoryRepository;

    @Override
    public CategoryResponseDto createCategory(CategoryRequestDto dto) {
        Category category = Category.builder().name(dto.getName()).build();
        category = categoryRepository.save(category);
        return new CategoryResponseDto(category.getId(), category.getName());
    }

    @Override
    public List<CategoryResponseDto> getAllCategories() {
        return categoryRepository.findAll()
                .stream()
                .map(cat -> new CategoryResponseDto(cat.getId(), cat.getName()))
                .collect(Collectors.toList());
    }
}
