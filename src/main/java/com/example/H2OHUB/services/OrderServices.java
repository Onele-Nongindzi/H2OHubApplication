package com.example.H2OHUB.services;

import com.example.H2OHUB.entity.Order;
import com.example.H2OHUB.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServices {

    private final OrderRepository repo;

    public List<Order> getAllOrders() {
        return repo.findAll();
    }

    public Order createOrder(Order order) {
        return repo.save(order);
    }

    public Order updateStatus(Long id, String status) {
        Order order = repo.findById(id).orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(status);
        return repo.save(order);
    }

    public List<Order> search(String keyword) {
        return repo.findByOrderIdContainingIgnoreCaseOrCustomerNameContainingIgnoreCaseOrCustomerPhoneContainingIgnoreCase(
                keyword, keyword, keyword
        );
    }

    public List<Order> filterByStatus(String status) {
        return repo.findByStatus(status);
    }

    public List<Order> filterByDate(LocalDate start, LocalDate end) {
        return repo.findByOrderDateBetween(start, end);
    }
}

