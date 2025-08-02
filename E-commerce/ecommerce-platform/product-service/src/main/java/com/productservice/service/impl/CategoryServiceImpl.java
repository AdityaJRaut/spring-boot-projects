package com.productservice.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.productservice.dto.CategoryRequestDto;
import com.productservice.dto.CategoryResponseDto;
import com.productservice.entity.Category;
import com.productservice.repository.CategoryRepository;
import com.productservice.service.CategoryService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

	private final CategoryRepository categoryRepo;

	@Override
	public CategoryResponseDto createCategory(CategoryRequestDto dto) {
		Category category = Category.builder().name(dto.getName()).build();
		category = categoryRepo.save(category);
		return new CategoryResponseDto(category.getId(), category.getName());
	}

	@Override
	public List<CategoryResponseDto> getAllCategories() {
		return categoryRepo.findAll().stream().map(c -> new CategoryResponseDto(c.getId(), c.getName()))
				.collect(Collectors.toList());
	}
}
