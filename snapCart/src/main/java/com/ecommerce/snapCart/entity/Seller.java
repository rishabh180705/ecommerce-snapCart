package com.ecommerce.snapCart.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "sellers")
@Getter
@Setter
@NoArgsConstructor
public class Seller extends BaseEntity {
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    private User user;
    @Column(nullable = false) private String storeName;
    @Column(unique = true) private String gstNumber;
    private boolean verified;
}
