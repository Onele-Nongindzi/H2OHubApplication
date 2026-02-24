package com.example.H2OHUB.repository;

import com.example.H2OHUB.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByStatus(String status);
    List<Order> findByOrderDateBetween(LocalDate start, LocalDate end);

    List<Order> findByOrderIdContainingIgnoreCaseOrCustomerNameContainingIgnoreCaseOrCustomerPhoneContainingIgnoreCase(
            String id, String name, String phone
    );
}

