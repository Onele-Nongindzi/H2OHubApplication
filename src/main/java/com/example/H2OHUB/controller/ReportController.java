package com.example.H2OHUB.controller;

import com.example.H2OHUB.dto.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin(origins = "*") // Change to your domain in production
public class ReportController {

    /**
     * Unified revenue endpoint with date range support
     * ?days=7  → Last 7 days
     * ?days=30 → Last 30 days (default)
     * ?days=365 → This year
     */
    @GetMapping("/revenue")
    public List<RevenueTrendDTO> getRevenue(
            @RequestParam(name = "days", defaultValue = "30", required = false) int days) {

        if (days <= 7) {
            // Last 7 days - daily view
            return List.of(
                    new RevenueTrendDTO("Mon", 12000),
                    new RevenueTrendDTO("Tue", 15000),
                    new RevenueTrendDTO("Wed", 18000),
                    new RevenueTrendDTO("Thu", 22000),
                    new RevenueTrendDTO("Fri", 28000),
                    new RevenueTrendDTO("Sat", 35000),
                    new RevenueTrendDTO("Sun", 30000)
            );
        } else if (days <= 90) {
            // Last 30 days - weekly view
            return List.of(
                    new RevenueTrendDTO("Week 1", 85000),
                    new RevenueTrendDTO("Week 2", 92000),
                    new RevenueTrendDTO("Week 3", 88000),
                    new RevenueTrendDTO("Week 4", 110000)
            );
        } else {
            // Full year view
            return List.of(
                    new RevenueTrendDTO("Jan 2025", 45000),
                    new RevenueTrendDTO("Feb 2025", 52000),
                    new RevenueTrendDTO("Mar 2025", 48000),
                    new RevenueTrendDTO("Apr 2025", 71000),
                    new RevenueTrendDTO("May 2025", 68000),
                    new RevenueTrendDTO("Jun 2025", 85000),
                    new RevenueTrendDTO("Jul 2025", 92000),
                    new RevenueTrendDTO("Aug 2025", 88000),
                    new RevenueTrendDTO("Sep 2025", 95000),
                    new RevenueTrendDTO("Oct 2025", 110000),
                    new RevenueTrendDTO("Nov 2025", 125000),
                    new RevenueTrendDTO("Dec 2025", 150000)
            );
        }
    }

    @GetMapping("/sales-by-product")
    public List<ProductSaleDTO> getSalesByProduct(
            @RequestParam(name = "days", defaultValue = "30", required = false) int days) {
        // In real app: filter by date range from DB
        return List.of(
                new ProductSaleDTO("Still Water 5L", 2850, 142500),
                new ProductSaleDTO("Still Water 500ml", 4200, 63000),
                new ProductSaleDTO("Sparkling Water", 1800, 72000),
                new ProductSaleDTO("Flavored Water", 950, 47500)
        );
    }

    @GetMapping("/summary")
    public SummaryMetricsDTO getSummary() {
        return new SummaryMetricsDTO(
                495000.0,     // totalRevenue
                9825,         // totalOrders
                50.38,        // avgOrderValue
                1248          // newCustomers
        );
    }

    @GetMapping("/top-drivers")
    public List<TopDriverDTO> getTopDrivers(
            @RequestParam(name = "days", defaultValue = "30", required = false) int days) {

        // In future: query real delivery data grouped by driver
        return List.of(
                new TopDriverDTO("Thabo Mokoena", 187, 37400.0, 4.9),
                new TopDriverDTO("Sipho Dlamini", 165, 33000.0, 4.8),
                new TopDriverDTO("Lerato Nkosi", 152, 30400.0, 5.0),
                new TopDriverDTO("David Pillay", 141, 28200.0, 4.7),
                new TopDriverDTO("Naledi Zuma", 128, 25600.0, 4.9)
        );
    }
}