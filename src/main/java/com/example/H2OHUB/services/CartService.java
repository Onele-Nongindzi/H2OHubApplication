package com.example.H2OHUB.services;

import com.example.H2OHUB.entity.CartItem;
import com.example.H2OHUB.entity.Product;
import com.example.H2OHUB.repository.CartRepository;
import com.example.H2OHUB.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private ProductRepository productRepository;

    public CartItem addToCart(Long productId) {
        Product product = productRepository.findById(productId).orElse(null);
        if (product == null) return null;

        CartItem existing = cartRepository.findAll().stream()
                .filter(item -> item.getProduct().getId().equals(productId))
                .findFirst().orElse(null);

        if (existing != null) {
            existing.setQuantity(existing.getQuantity() + 1);
            return cartRepository.save(existing);
        } else {
            CartItem newItem = new CartItem();
            newItem.setProduct(product);
            return cartRepository.save(newItem);
        }
    }

    public List<CartItem> getCart() {
        return cartRepository.findAll();
    }

    public void removeFromCart(Long cartItemId) {
        cartRepository.deleteById(cartItemId);
    }

    public int getCartItemCount() {
        return cartRepository.findAll().stream()
                .mapToInt(CartItem::getQuantity)
                .sum();
    }
}