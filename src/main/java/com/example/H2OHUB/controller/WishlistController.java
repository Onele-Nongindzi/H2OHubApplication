package com.example.H2OHUB.controller;

import com.example.H2OHUB.entity.Product;
import com.example.H2OHUB.entity.WishlistItem;
import com.example.H2OHUB.repository.ProductRepository;
import com.example.H2OHUB.repository.WishlistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wishlist")
@RequiredArgsConstructor
public class WishlistController {

    private final ProductRepository productRepository;
    private final WishlistRepository wishlistRepository;

    @PostMapping("/toggle")
    public ResponseEntity<String> toggleWishlist(@RequestBody WishlistRequest req) {
        // THIS IS THE ONLY CHANGE — ADD NULL CHECK
        if (req.productId() == null) {
            return ResponseEntity.badRequest().body("Product ID cannot be null");
        }

        Product product = productRepository.findById(req.productId())
                .orElseThrow(() -> new RuntimeException("Product not found: " + req.productId()));

        WishlistItem existing = wishlistRepository.findByProductId(product.getId());

        if (existing != null) {
            wishlistRepository.delete(existing);
            return ResponseEntity.ok("Removed from wishlist");
        } else {
            WishlistItem item = new WishlistItem();
            item.setProduct(product);
            wishlistRepository.save(item);
            return ResponseEntity.ok("Added to wishlist");
        }
    }

    @GetMapping("/count")
    public ResponseEntity<Long> getWishlistCount() {
        return ResponseEntity.ok(wishlistRepository.count());
    }

    @GetMapping
    public ResponseEntity<List<Product>> getWishlistItems() {
        return ResponseEntity.ok(
                wishlistRepository.findAll().stream()
                        .map(WishlistItem::getProduct)
                        .toList()
        );
    }

    public record WishlistRequest(Long productId) {}
}