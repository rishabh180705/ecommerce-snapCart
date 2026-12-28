package com.ecommerce.snapCart.controller;

import com.ecommerce.snapCart.dto.CategoryDTO;
import com.ecommerce.snapCart.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Locale;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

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
    public ResponseEntity<CategoryDTO> saveCategory(@RequestBody CategoryDTO categoryDTO) {
        categoryDTO.setName(categoryDTO.getName().toLowerCase());
        CategoryDTO res=service.saveCategory(categoryDTO);
       return new ResponseEntity<>(res, HttpStatus.CREATED);
    }

   @DeleteMapping("/admin/{name}")
    public ResponseEntity<String> DeleteCategory(@PathVariable String name) {
           service.deleteCategory(name);
           return ResponseEntity.ok().body("Category deleted");
  }
}
