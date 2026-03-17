package com.spring.mini_pos.service;

import com.spring.mini_pos.domain.model.Category;
import com.spring.mini_pos.dto.category.CategoryRequest;
import com.spring.mini_pos.dto.category.CategoryResponse;
import com.spring.mini_pos.exception.CategoryAlreadyExistsException;
import com.spring.mini_pos.exception.ResourceNotFoundException;
import com.spring.mini_pos.mapper.CategoryMapper;
import com.spring.mini_pos.repository.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class CategoryServiceImp implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public List<CategoryResponse> findAll() {
        List<Category> categories = categoryRepository.findAll();
        List<CategoryResponse> categoryResponses = new ArrayList<>();
        for (Category category : categories) {
            CategoryResponse response = CategoryMapper.toResponse(category);
            categoryResponses.add(response);
        }
        return categoryResponses;
    }

    @Override
    public CategoryResponse findById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
        return CategoryMapper.toResponse(category);
    }

    @Override
    public CategoryResponse saveCategory(CategoryRequest categoryRequest) {
        if (categoryRepository.existsByName(categoryRequest.getName())) {
            throw new CategoryAlreadyExistsException("Category with name '" + categoryRequest.getName() + "' already exists");
        }
        Category category = CategoryMapper.toEntity(categoryRequest);
        Category savedCategory = categoryRepository.saveAndFlush(category);
        return CategoryMapper.toResponse(savedCategory);
    }

    @Override
    public CategoryResponse updateCategory(Long id, CategoryRequest categoryRequest) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
        
        if (!category.getName().equals(categoryRequest.getName()) && 
            categoryRepository.existsByName(categoryRequest.getName())) {
            throw new CategoryAlreadyExistsException("Category with name '" + categoryRequest.getName() + "' already exists");
        }
        
        category.setName(categoryRequest.getName());
        category.setDescription(categoryRequest.getDescription());
        Category updatedCategory = categoryRepository.saveAndFlush(category);
        return CategoryMapper.toResponse(updatedCategory);
    }

    @Override
    public void delete(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new ResourceNotFoundException("Category not found with id: " + id);
        }
        categoryRepository.deleteById(id);
    }
}
