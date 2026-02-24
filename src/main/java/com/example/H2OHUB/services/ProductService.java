package com.example.H2OHUB.services;

import com.example.H2OHUB.entity.Product;
import com.example.H2OHUB.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<Product> getProducts(String type, String brand, String size) {
        if (type != null && brand != null && size != null) {
            return productRepository.findByTypeAndBrandAndSize(type, brand, size);
        } else if (type != null) {
            return productRepository.findByType(type);
        }
        return productRepository.findAll();
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    public List<Product> searchProducts(String keyword) {
        return productRepository.searchProducts(keyword);
    }
}
