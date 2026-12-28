package com.ecommerce.snapCart.utils;

import com.ecommerce.snapCart.dto.CategoryDTO;
import com.ecommerce.snapCart.entity.Category;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    public CategoryDTO toDto(Category category) {
        if (category == null) return null;
        CategoryDTO dto = new CategoryDTO();
        dto.setName(category.getName());
        dto.setId(category.getId());
        return dto;
    }

    public Category toEntity(CategoryDTO dto) {
        if (dto == null) return null;
        Category category = new Category();
        category.setName(dto.getName());
        return category;
    }
}