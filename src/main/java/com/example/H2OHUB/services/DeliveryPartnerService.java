package com.example.H2OHUB.services;

import com.example.H2OHUB.dto.DashboardStatsDTO;
import com.example.H2OHUB.dto.PartnerSummaryDTO;
import com.example.H2OHUB.entity.DeliveryPartner;
import com.example.H2OHUB.repository.DeliveryPartnerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DeliveryPartnerService {

    @Autowired
    private DeliveryPartnerRepository repository;

    public List<PartnerSummaryDTO> getAllPartners() {
        return repository.findAll().stream()
                .map(p -> new PartnerSummaryDTO(
                        p.getId(),
                        p.getFullName(),
                        p.getPhone(),
                        p.getVehicleMakeModel() + " • " + p.getVehicleRegistration(),
                        p.getStatus(),
                        p.getCurrentLat(),
                        p.getCurrentLng()
                ))
                .collect(Collectors.toList());
    }

    public List<PartnerSummaryDTO> searchPartners(String query) {
        return repository.findByFullNameContainingIgnoreCaseOrPhoneContainingOrVehicleRegistrationContainingIgnoreCase(
                        query, query, query).stream()
                .map(p -> new PartnerSummaryDTO(
                        p.getId(),
                        p.getFullName(),
                        p.getPhone(),
                        p.getVehicleMakeModel() + " • " + p.getVehicleRegistration(),
                        p.getStatus(),
                        p.getCurrentLat(),
                        p.getCurrentLng()
                ))
                .collect(Collectors.toList());
    }

    public DashboardStatsDTO getDashboardStats() {
        long active = repository.countByStatus("ONLINE");
        // Mock today's deliveries – replace with real order logic later
        long deliveriesToday = 67;
        return new DashboardStatsDTO(active, deliveriesToday);
    }

    public DeliveryPartner save(DeliveryPartner partner) {
        partner.setLastSeen(java.time.LocalDateTime.now());
        return repository.save(partner);
    }
}