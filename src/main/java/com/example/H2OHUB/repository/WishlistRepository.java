package com.example.H2OHUB.repository;

import com.example.H2OHUB.entity.WishlistItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WishlistRepository extends JpaRepository<WishlistItem, Long> {

    boolean existsByProductId(Long productId);

    void deleteByProductId(Long productId);

    WishlistItem findByProductId(Long productId);
}