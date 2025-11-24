package com.TURCOLAS.LAB07;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    // Gumamit ako ng Field Injection (Mas maikli, walang constructor code)
    @Autowired
    private ProductService service;

    @GetMapping
    public ResponseEntity<List<Product>> getList() {
        // Direct return ng body
        return ResponseEntity.ok(service.getAllProducts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> findProduct(@PathVariable Long id) {
        Optional<Product> result = service.getProductById(id);

        // Gumamit ako ng Classic IF-ELSE instead na .map()
        if (result.isPresent()) {
            return ResponseEntity.ok(result.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody Product payload) {
        Product newProd = service.createProduct(payload);
        return new ResponseEntity<>(newProd, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> modifyProduct(@PathVariable Long id, @RequestBody Product details) {
        Optional<Product> updated = service.updateProduct(id, details);

        if (updated.isPresent()) {
            return ResponseEntity.ok(updated.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeProduct(@PathVariable Long id) {
        boolean isDeleted = service.deleteProduct(id);

        if (isDeleted) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}