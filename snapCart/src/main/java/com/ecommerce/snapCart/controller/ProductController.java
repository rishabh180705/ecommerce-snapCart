package com.ecommerce.snapCart.controller;

import com.ecommerce.snapCart.dto.ProductResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProductController {

    @GetMapping("/v1/api/products")
    public List<ProductResponse> getAllProducts() {

    }


}
