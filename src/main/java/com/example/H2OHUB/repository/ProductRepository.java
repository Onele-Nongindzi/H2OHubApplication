package com.example.H2OHUB.repository;

import com.example.H2OHUB.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByTypeAndBrandAndSize(String type, String brand, String size);
    List<Product> findByType(String type);
    @Query("SELECT p FROM Product p WHERE p.name = :name AND p.brand = :brand AND p.size = :size")
    Optional<Product> findByNameAndBrandAndSize(String name, String brand, String size);
    // Search products by name, brand, or size (partial match)
    @Query("SELECT p FROM Product p WHERE " +
            "LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(p.brand) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(p.size) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Product> searchProducts(String keyword);

}