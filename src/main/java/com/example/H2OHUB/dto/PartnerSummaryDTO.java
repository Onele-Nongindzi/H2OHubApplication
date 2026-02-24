package com.example.H2OHUB.dto;

public record PartnerSummaryDTO(
        Long id,
        String fullName,
        String phone,
        String vehicleInfo, // e.g. "Toyota Quantum • ND 456-789"
        String status,
        Double lat,
        Double lng
) {}