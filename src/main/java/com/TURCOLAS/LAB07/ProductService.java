package com.TURCOLAS.LAB07;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private List<Product> productList = new ArrayList<>();
    private long currentId = 100; // Start sa 100 para maiba lang

    public ProductService() {
        // Initialize mock data
        productList.add(new Product(currentId++, "Desktop PC", 25000.00));
        productList.add(new Product(currentId++, "Webcam 1080p", 1500.00));
        productList.add(new Product(currentId++, "Headset", 999.00));
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(productList);
    }

    public Optional<Product> getProductById(Long id) {
        return productList.stream()
                .filter(prod -> prod.getId().equals(id))
                .findFirst();
    }

    public Product createProduct(Product prod) {
        prod.setId(currentId++);
        productList.add(prod);
        return prod;
    }

    public Optional<Product> updateProduct(Long id, Product prodUpdates) {
        return getProductById(id).map(existing -> {
            existing.setName(prodUpdates.getName());
            existing.setPrice(prodUpdates.getPrice());
            return existing;
        });
    }

    public boolean deleteProduct(Long id) {
        return productList.removeIf(p -> p.getId().equals(id));
    }
}
