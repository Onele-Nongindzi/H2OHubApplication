package com.example.H2OHUB.dto;

public record SummaryMetricsDTO(
        double totalRevenue,
        int totalOrders,
        double avgOrderValue,
        int newCustomers
) {}