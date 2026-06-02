package com.ecommerce.service;

import com.ecommerce.entity.Product;
import com.ecommerce.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    // ➕ Add Product
    public Product addProduct(Product product) {
        try {
            return repo.save(product);
        } catch (Exception e) {
            throw new RuntimeException("Product already exists with same name");
        }
    }

    // 📦 Get all products
    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    // 🔍 Get product by ID
    public Product getProductById(Long id) {
        return repo.findById(id).orElse(null);
    }

    // ❌ Delete product
    public void deleteProduct(Long id) {
        repo.deleteById(id);
    }
}