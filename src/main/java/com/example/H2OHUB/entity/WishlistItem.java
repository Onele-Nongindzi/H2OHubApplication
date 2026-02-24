package com.example.H2OHUB.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "wishlist_items")
@Getter
@Setter
public class WishlistItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "product_id", nullable = false, unique = true)
    private Product product;

    // The empty custom setter for product has been removed.
    // Lombok's @Setter will generate the correct setter:
    // public void setProduct(Product product) {
    //     this.product = product;
    // }
    // This ensures the product field is correctly assigned when setProduct() is called.
}