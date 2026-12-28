package com.ecommerce.snapCart.utils;

import com.ecommerce.snapCart.dto.ProductRequest;
import com.ecommerce.snapCart.dto.ProductResponse;
import com.ecommerce.snapCart.entity.Category;
import com.ecommerce.snapCart.entity.Product;
import com.ecommerce.snapCart.entity.Seller;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public ProductResponse toDto(Product product) {
        if (product == null) return null;

        ProductResponse dto = new ProductResponse();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setDescription(product.getDescription());
        dto.setSku(product.getSku());
        dto.setBasePrice(product.getBasePrice());
        dto.setImageUrl(product.getImageUrl());
        dto.setMinPrice(product.getMinPrice());
        dto.setMaxPrice(product.getMaxPrice());
        dto.setStock(product.getStock());
        dto.setAverageRating(product.getAverageRating());
        dto.setRatingCount(product.getRatingCount());
        dto.setActive(product.isActive());

        Category category = product.getCategory();
        if (category != null) {
            dto.setCategoryId(category.getId());
            dto.setCategoryName(category.getName());
        }

        Seller seller = product.getSeller();
        if (seller != null) {
            dto.setSellerId(seller.getId());
            dto.setStoreName(seller.getStoreName());
        }
        return dto;
    }

    // category and seller are looked up and set in the service
    public void copy(ProductRequest request, Product product) {
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setSku(request.getSku());
        product.setBasePrice(request.getBasePrice());
        product.setImageUrl(request.getImageUrl());
        product.setMinPrice(request.getMinPrice());
        product.setMaxPrice(request.getMaxPrice());
        product.setStock(request.getStock());
    }
}