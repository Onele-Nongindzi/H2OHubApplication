package com.example.H2OHUB.dto;

public record TopDriverDTO(
        String driverName,
        int deliveries,
        double revenue,
        double rating
) {}