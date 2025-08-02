package com.productservice.service;


import java.util.List;

import com.productservice.dto.ProductRequestDto;
import com.productservice.dto.ProductResponseDto;

public interface ProductService {
    ProductResponseDto addProduct(ProductRequestDto dto);
    List<ProductResponseDto> getAllProducts();
    
}
