package com.example.H2OHUB.controller;

import com.example.H2OHUB.dto.DashboardStatsDTO;
import com.example.H2OHUB.dto.PartnerSummaryDTO;
import com.example.H2OHUB.entity.DeliveryPartner;
import com.example.H2OHUB.services.DeliveryPartnerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/partners")
@CrossOrigin(origins = "*") // Change in production!
public class PartnerController {

    @Autowired
    private DeliveryPartnerService service;

    @GetMapping
    public List<PartnerSummaryDTO> getAllPartners() {
        return service.getAllPartners();
    }

    @GetMapping("/search")
    public List<PartnerSummaryDTO> search(@RequestParam String q) {
        return service.searchPartners(q);
    }

    @GetMapping("/stats")
    public DashboardStatsDTO getStats() {
        return service.getDashboardStats();
    }

    @PostMapping
    public DeliveryPartner addPartner(@RequestBody DeliveryPartner partner) {
        return service.save(partner);
    }
}