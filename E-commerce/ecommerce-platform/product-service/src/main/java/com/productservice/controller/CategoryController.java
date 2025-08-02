package com.productservice.controller;


import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.productservice.dto.CategoryRequestDto;
import com.productservice.dto.CategoryResponseDto;
import com.productservice.service.CategoryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

	private final CategoryService categoryService;

	@PostMapping
	public ResponseEntity<CategoryResponseDto> add(@RequestBody CategoryRequestDto dto) {
		return ResponseEntity.ok(categoryService.createCategory(dto));
	}

	@GetMapping
	public ResponseEntity<List<CategoryResponseDto>> getAll() {
		return ResponseEntity.ok(categoryService.getAllCategories());
	}
}
