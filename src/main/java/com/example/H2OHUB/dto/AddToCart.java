package com.example.H2OHUB.dto;

public record AddToCart(
        String name,
        String brand,
        String size,
        Double price,
        String image,
        Integer quantity
) {}