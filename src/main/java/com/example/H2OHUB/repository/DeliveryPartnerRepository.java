package com.example.H2OHUB.repository;

import com.example.H2OHUB.entity.DeliveryPartner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DeliveryPartnerRepository extends JpaRepository<DeliveryPartner, Long> {

    // Search by name, phone, or vehicle
    List<DeliveryPartner> findByFullNameContainingIgnoreCaseOrPhoneContainingOrVehicleRegistrationContainingIgnoreCase(
            String name, String phone, String vehicle);

    long countByStatus(String status);
}