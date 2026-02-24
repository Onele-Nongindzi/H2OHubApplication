package com.example.H2OHUB.repository;

import com.example.H2OHUB.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CartRepository extends JpaRepository<CartItem, Long> {

    // This method lets us find if a product is already in the cart
    Optional<CartItem> findByProductId(Long productId);
}