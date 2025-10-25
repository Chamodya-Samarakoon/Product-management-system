package com.example.productManagementSystem.service;

import com.example.productManagementSystem.dto.ProductDTO;
import com.example.productManagementSystem.model.Product;

import java.util.List;

public interface ProductService {
    Product addProduct(ProductDTO productDTO);
    List<Product> getAllProducts();
    List<Product> getProductsByCategory(String category);
    boolean deleteProductByName(String name);
}
