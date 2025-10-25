package com.example.productManagementSystem.controller;

import com.example.productManagementSystem.dto.ProductDTO;
import com.example.productManagementSystem.model.Product;
import com.example.productManagementSystem.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    // POST /products → Add new product
    @PostMapping
    public ResponseEntity<?> addProduct(@Valid @RequestBody ProductDTO productDTO) {
        Product savedProduct = productService.addProduct(productDTO);
        return ResponseEntity.ok(" Product added successfully: " + savedProduct.getProductName());
    }

    // GET /products → Retrieve all products
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    // GET /products/category/{category} → Retrieve by category
    @GetMapping("/category/{category}")
    public ResponseEntity<?> getByCategory(@PathVariable String category) {
        List<Product> products = productService.getProductsByCategory(category);
        if (products.isEmpty()) {
            return ResponseEntity.status(404).body("No products found for category: " + category);
        }
        return ResponseEntity.ok(products);
    }

    // DELETE /products/{name} → Delete by product name
    @DeleteMapping("/{name}")
    public ResponseEntity<?> deleteByName(@PathVariable String name) {
        boolean deleted = productService.deleteProductByName(name);
        if (deleted) {
            return ResponseEntity.ok("🗑️ Product deleted successfully: " + name);
        } else {
            return ResponseEntity.status(404).body("Product not found: " + name);
        }
    }
}
