package com.example.H2OHUB.data;

import com.example.H2OHUB.entity.Product;
import com.example.H2OHUB.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public void run(String... args) {
        if (productRepository.count() == 0) {
            addProduct("still", "aQuelle Still", "aQuelle", "330ml", 12.99, "images/images/aquelle still 330ml.jpg");
            addProduct("still", "aQuelle Still", "aQuelle", "500ml", 14.99, "images/images/aquelle still 500ml.jpg");
            addProduct("still", "aQuelle Still", "aQuelle", "750ml", 19.99, "images/images/aquelle still 750ml.jpg");
            addProduct("still", "aQuelle Still", "aQuelle", "1.5L", 25.99, "images/images/aquelle still 1.5L.jpg");
            addProduct("still", "aQuelle Still", "aQuelle", "5L", 35.99, "images/images/aquelle still 5L.jpg");
            addProduct("still", "aQuelle Still Bulk", "aQuelle", "6x1.5L", 69.99, "images/images/aquelle still bulk.jpg");

            addProduct("still", "Bonaqua Still", "Bonaqua", "330ml", 14.99, "images/images/bonaqua still 330ml.jpg");
            addProduct("still", "Bonaqua Still", "Bonaqua", "500ml", 19.99, "images/images/bonaqua still 500ml.jpg");
            addProduct("still", "Bonaqua Still", "Bonaqua", "750ml", 25.99, "images/images/bonaqua still pump 750ml.jpg");
            addProduct("still", "Bonaqua Still", "Bonaqua", "1.5L", 35.99, "images/images/bonaqua still 1,5L.jpg");
            addProduct("still", "Bonaqua Still", "Bonaqua", "5L", 49.99, "images/images/bonaqua still 5L.jpg");
            addProduct("still", "Bonaqua Still Bulk", "Bonaqua", "12x1,5L", 139.99, "images/images/Bonaqua still bulk.jpg");

            addProduct("still", "Thirsti Still", "Thirsti", "330ml", 14.99, "images/images/thirsti still 330ml.jpg");
            addProduct("still", "Thirsti Still Cap", "Thirsti", "330ml", 12.99, "images/images/Thirsti still 330ml cap.jpg");
            addProduct("still", "Thirsti Still", "Thirsti", "500ml", 19.99, "images/images/Thirsti still 500ml.jpg");
            addProduct("still", "Thirsti Still", "Thirsti", "750ml", 21.99, "images/images/Thirsti still 750ml.jpg");
            addProduct("still", "Thirsti Still", "Thirsti", "1.5L", 29.99, "images/images/Thirsti still 1,5L.jpg");
            addProduct("still", "Thirsti Still", "Thirsti", "5L", 39.99, "images/images/thirsti still 5L.jpg");
            addProduct("still", "Thirsti Still Bulk", "Thirsti", "6x500ml", 99.99, "images/images/Thirti still bulk.jpg");

            addProduct("sparkling", "aQuelle Sparkling", "aQuelle", "330ml", 16.99, "images/images/aquelle sparkling 330ml.jpg");
            addProduct("sparkling", "aQuelle Sparkling", "aQuelle", "500ml", 18.99, "images/images/aquelle sparkling 500ml.jpg");
            addProduct("sparkling", "aQuelle Sparkling", "aQuelle", "1.5L", 32.99, "images/images/aquelle sparkling 1.5L.jpeg");
            addProduct("sparkling", "aQuelle Sparkling Bulk", "aQuelle", "6x500ml", 89.99, "images/images/aquelle sparkling bulk.jpg");

            addProduct("sparkling", "Thirsti Sparkling", "Thirsti", "330ml", 14.99, "images/images/Thirsti sparkling 330ml.jpg");
            addProduct("sparkling", "Thirsti Sparkling", "Thirsti", "500ml", 16.99, "images/images/Thirsti Sparkling 500ml.jpg");
            addProduct("sparkling", "Thirsti Sparkling", "Thirsti", "1,5L", 18.99, "images/images/Thirsti Sparkling 1,5L.jpg");
            addProduct("sparkling", "Thirsti Sparkling Bulk", "Thirsti", "6x500ml", 19.99, "images/images/Thirsti Sparkling Bulk.jpg");
        }
    }

    private void addProduct(String type, String name, String brand, String size, double price, String image) {
        Product p = new Product();
        p.setType(type);
        p.setName(name);
        p.setBrand(brand);
        p.setSize(size);
        p.setPrice(price);
        p.setImage(image);
        productRepository.save(p);
    }
}