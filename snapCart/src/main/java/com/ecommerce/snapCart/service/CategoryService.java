package com.ecommerce.snapCart.service;

import com.ecommerce.snapCart.repository.CategoryRepository;
import com.ecommerce.snapCart.dto.CategoryDTO;
import com.ecommerce.snapCart.entity.Category;
import com.ecommerce.snapCart.utils.CategoryMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepository repository;
    private final CategoryMapper mapper = new CategoryMapper();

    public List<CategoryDTO> fetchCategories() {

     List<Category> list=  repository.findAll();
      if(list.isEmpty()){
          throw new RuntimeException("Categories are not available");
      }

        return list.stream().map(mapper::toDto).toList();
    }

    public CategoryDTO saveCategory(CategoryDTO categoryDTO) {
        Optional<Category> result=repository.findByName(categoryDTO.getName());
        if(result.isPresent()){
          throw new RuntimeException("Category already exists");
        }
     Category response=repository.save(mapper.toEntity(categoryDTO));
     return mapper.toDto(response);
    }

    public void deleteCategory(String name) {
        Optional<Category> response=repository.findByName(name);
        if(response.isPresent()) {
           repository.delete(response.get());
          // return mapper.toDto(response.get());
        }else  {
            throw new RuntimeException("Category not found");
        }

    }
}
