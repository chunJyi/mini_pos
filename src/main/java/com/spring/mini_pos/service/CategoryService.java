package com.spring.mini_pos.service;

import com.spring.mini_pos.dto.category.CategoryRequest;
import com.spring.mini_pos.dto.category.CategoryResponse;


import java.util.List;

public interface CategoryService {

    List<CategoryResponse> findAll();

    CategoryResponse findById(Long id);

    CategoryResponse saveCategory(CategoryRequest categoryRequest);

    CategoryResponse updateCategory(Long id, CategoryRequest categoryRequest);

    void delete(Long id);
}
