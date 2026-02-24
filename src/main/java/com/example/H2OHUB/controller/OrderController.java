package com.example.H2OHUB.controller;

import com.example.H2OHUB.entity.Order;
import com.example.H2OHUB.services.OrderServices;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin("*")     // allow frontend access
@RequiredArgsConstructor
public class OrderController {

    private final OrderServices service;

    @GetMapping
    public List<Order> getAll() {
        return service.getAllOrders();
    }

    @PostMapping
    public Order create(@RequestBody Order order) {
        return service.createOrder(order);
    }

    @PutMapping("/{id}/status")
    public Order updateStatus(
            @PathVariable Long id,
            @RequestParam String status
    ) {
        return service.updateStatus(id, status);
    }

    @GetMapping("/search")
    public List<Order> search(@RequestParam String keyword) {
        return service.search(keyword);
    }

    @GetMapping("/filter/status")
    public List<Order> filterByStatus(@RequestParam String status) {
        return service.filterByStatus(status);
    }

    @GetMapping("/filter/dates")
    public List<Order> filterByDate(
            @RequestParam String start,
            @RequestParam String end
    ) {
        return service.filterByDate(
                LocalDate.parse(start),
                LocalDate.parse(end)
        );
    }
}
