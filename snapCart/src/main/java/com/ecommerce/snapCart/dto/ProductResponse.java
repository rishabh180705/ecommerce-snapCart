package com.ecommerce.snapCart.dto;

import lombok.Data;

import java.math.BigDecimal;
@Data
public class ProductResponse {
    Long id;
    String name;
    String description;
    String sku;

    BigDecimal basePrice;
    String imageUrl;
    BigDecimal minPrice;
    BigDecimal maxPrice;
    int stock;
    double averageRating;
    int ratingCount;
    boolean active;
    Long categoryId;
    String categoryName;
    Long sellerId;
    String storeName;
}
