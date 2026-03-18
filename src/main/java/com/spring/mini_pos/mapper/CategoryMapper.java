package com.spring.mini_pos.mapper;


import com.spring.mini_pos.domain.model.Category;
import com.spring.mini_pos.dto.category.CategoryRequest;
import com.spring.mini_pos.dto.category.CategoryResponse;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    public static Category toEntity(CategoryRequest req) {
        if (req == null) return null;
        return Category.builder()
                .name(req.getName())
                .description(req.getDescription())
                .build();
    }

    public static CategoryResponse toResponse(Category category) {
        if (category == null) return null;
        return CategoryResponse.builder()
                .id(category.getId())
                .name(category.getName())
                .description(category.getDescription())
                .build();
    }


}



