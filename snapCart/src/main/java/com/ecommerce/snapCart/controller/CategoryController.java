package com.ecommerce.snapCart.controller;

import com.ecommerce.snapCart.dto.CategoryDTO;
import com.ecommerce.snapCart.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/api/categories")
public class CategoryController {
    @Autowired
    private CategoryService service;

    @GetMapping()
    public ResponseEntity<List<CategoryDTO>> getCategory() {
     List<CategoryDTO> list= service.fetchCategories();
     return ResponseEntity.ok().body(list);

    }

    @PostMapping("/admin")
    public ResponseEntity<CategoryDTO> saveCategory(@Valid @RequestBody CategoryDTO categoryDTO) {
        categoryDTO.setName(categoryDTO.getName().toLowerCase());
        CategoryDTO res=service.saveCategory(categoryDTO);
       return new ResponseEntity<>(res, HttpStatus.CREATED);
    }

   @DeleteMapping("/admin/{id}")
    public ResponseEntity<String> DeleteCategory(@PathVariable Integer id) {
           service.deleteCategory(id);
           return ResponseEntity.ok().body("Category deleted");
  }
}
