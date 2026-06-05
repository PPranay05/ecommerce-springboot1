package com.ecommerce.service;

import com.ecommerce.entity.Product;
import com.ecommerce.util.ProductFileStorage;
import org.springframework.stereotype.Service;
import com.ecommerce.util.JsonLoader;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    private  List<Product> products;

    // LOAD FROM SERIALIZED FILE
    public ProductService() {

        try {
            this.products = ProductFileStorage.load();

        } catch (Exception e) {

            List<Product> jsonProducts = JsonLoader.loadProducts();

            this.products = new ArrayList<>(jsonProducts);

            ProductFileStorage.save(this.products);
        }
    }

    // SAVE AFTER EVERY CHANGE
    private void persist() {
        ProductFileStorage.save(products);
    }

    public Product addProduct(Product product) {
        products.add(product);
        persist();
        return product;
    }

    public List<Product> getAllProducts() {
        return products;
    }

    public Product getProductById(Long id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void deleteProduct(Long id) {
        products.removeIf(p -> p.getId().equals(id));
        persist();
    }

    // FILTER + PAGINATION
    public List<Product> getByTypeWithPagination(String type, int page) {

        int pageSize = 10;

        List<Product> filtered = products.stream()
                .filter(p -> p.getProductType().equalsIgnoreCase(type))
                .sorted((a, b) -> Long.compare(a.getId(), b.getId()))
                .toList();

        int start = (page - 1) * pageSize;
        int end = Math.min(start + pageSize, filtered.size());

        if (start >= filtered.size()) {
            return List.of();
        }

        return filtered.subList(start, end);
    }
}