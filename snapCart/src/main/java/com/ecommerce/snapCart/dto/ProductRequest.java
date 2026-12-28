package com.ecommerce.snapCart.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
@Data
public class ProductRequest {
    @NotBlank
    String name;
    @Size ( max = 2000 )
    String description;
    @NotBlank
    String sku;
    @NotNull
    @Positive
    BigDecimal basePrice;
    @Size ( max = 255 )
    String imageUrl;
    @Positive
    BigDecimal minPrice;
    @Positive
    BigDecimal maxPrice;
    @PositiveOrZero
    int stock;
    @NotNull
    Long categoryId;
    @NotNull
    Long sellerId;

    @AssertTrue ( message = "minPrice must not exceed maxPrice" )
    public boolean isPriceRangeValid ( ) {
        return minPrice == null || maxPrice == null || minPrice.compareTo ( maxPrice ) <= 0;
    }
}

