package com.example.H2OHUB.controller;

import com.example.H2OHUB.entity.Product;
import com.example.H2OHUB.services.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor // 👈 Use constructor injection (modern Spring best practice)
public class ProductController {

    private final ProductService productService; // final + no @Autowired needed

    @GetMapping
    public List<Product> getProducts(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String brand,
            @RequestParam(required = false) String size) {
        return productService.getProducts(type, brand, size);
    }

    @GetMapping("/{id}")
    public Product getProduct(@PathVariable Long id) {
        return productService.getProductById(id);
    }
}