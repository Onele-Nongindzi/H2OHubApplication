package com.example.H2OHUB.controller;

import com.example.H2OHUB.entity.CartItem;
import com.example.H2OHUB.entity.Product;
import com.example.H2OHUB.repository.CartRepository;
import com.example.H2OHUB.repository.ProductRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "http://localhost:5500", allowCredentials = "true") // change port if needed
public class CartController {

    private final ProductRepository productRepository;
    private final CartRepository cartRepository;

    public CartController(ProductRepository productRepository, CartRepository cartRepository) {
        this.productRepository = productRepository;
        this.cartRepository = cartRepository;
    }

    // ADD TO CART – WORKS WITH productId ONLY
    @PostMapping("/add")
    public ResponseEntity<Map<String, Object>> addToCart(@RequestBody Map<String, Integer> request) {
        Integer productId = request.get("productId");
        Integer quantity = request.getOrDefault("quantity", 1);

        if (productId == null) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "productId is required"));
        }

        // 1. Find product by ID
        Optional<Product> productOpt = productRepository.findById(productId.longValue());
        if (productOpt.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Product not found with id: " + productId));
        }
        Product product = productOpt.get();

        // 2. Check if already in cart
        Optional<CartItem> existingItemOpt = cartRepository.findByProductId(productId.longValue());

        if (existingItemOpt.isPresent()) {
            CartItem existing = existingItemOpt.get();
            existing.setQuantity(existing.getQuantity() + quantity);
            cartRepository.save(existing);
        } else {
            CartItem newItem = new CartItem();
            newItem.setProduct(product);
            newItem.setQuantity(quantity);
            cartRepository.save(newItem);
        }

        // 3. Return updated count
        int totalItems = cartRepository.findAll().stream()
                .mapToInt(CartItem::getQuantity)
                .sum();

        return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Added to cart!",
                "count", totalItems
        ));
    }

    @GetMapping("/count")
    public Map<String, Integer> getCartCount() {
        int total = cartRepository.findAll().stream()
                .mapToInt(CartItem::getQuantity)
                .sum();
        return Map.of("count", total);
    }

    @GetMapping("/all")
    public Iterable<CartItem> getAllCartItems() {
        return cartRepository.findAll();
    }

    @PostMapping("/update/{id}")
    public ResponseEntity<Void> updateQuantity(@PathVariable Long id, @RequestParam int change) {
        CartItem item = cartRepository.findById(id).orElseThrow();
        int newQty = item.getQuantity() + change;

        if (newQty <= 0) {
            cartRepository.delete(item);
        } else {
            item.setQuantity(newQty);
            cartRepository.save(item);
        }
        return ResponseEntity.ok().build();
    }
}