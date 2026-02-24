package com.example.H2OHUB.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type;      // still or sparkling
    private String name;
    private String brand;
    private String size;
    private Double price;
    private String image;
}