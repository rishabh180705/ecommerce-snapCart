package com.ecommerce.snapCart.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Product extends BaseEntity {


    @Column(nullable = false) private String name;
    @Column(length = 2000) private String description;
    @Column(nullable = false, unique = true) private String sku;
    @Column(nullable = false) private BigDecimal basePrice;
    private String imageUrl;
    private BigDecimal minPrice;
    private BigDecimal maxPrice;
    private int stock;
    private double averageRating;
    private int ratingCount;
    private boolean active = true;

    @ManyToOne(fetch = FetchType.LAZY, optional = false) private Seller seller;
    @ManyToOne(fetch = FetchType.LAZY, optional = false) private Category category;
}
