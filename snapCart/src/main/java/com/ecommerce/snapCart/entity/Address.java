package com.ecommerce.snapCart.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "addresses")
@Getter @Setter @NoArgsConstructor
public class Address extends BaseEntity {

    @Column(nullable = false) private String line1;
    private String line2;
    private String city;
    private String state;
    private String pincode;
    private String country;
    private boolean defaultAddress;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private User user;
}
