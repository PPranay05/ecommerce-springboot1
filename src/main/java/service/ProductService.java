package com.ecommerce.service;

import com.ecommerce.entity.Product;
import com.ecommerce.util.JsonLoader;
import com.ecommerce.util.ProductFileStorage;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    private List<Product> products;
    private final StockService stockService;

    public ProductService(@Lazy StockService stockService) {
        this.stockService = stockService;
        this.products = ProductFileStorage.load();
        if (this.products.isEmpty()) {
            this.products = new ArrayList<>(JsonLoader.loadProducts());
            ProductFileStorage.save(this.products);
            for (Product p : this.products) {
                if (stockService.getStock(p.getId()) == null) {
                    stockService.initStock(p.getId(), 100);
                }
            }
        }
    }

    private void persist() {
        ProductFileStorage.save(products);
    }

    public Product addProduct(Product product) {
        products.add(product);
        persist();
        stockService.initStock(product.getId(), 0);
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
        stockService.deleteStock(id);
        persist();
    }

    public List<Product> getByTypeWithPagination(String type, int page) {
        int pageSize = 10;
        List<Product> filtered = products.stream()
                .filter(p -> p.getProductType().equalsIgnoreCase(type))
                .sorted((a, b) -> Long.compare(a.getId(), b.getId()))
                .toList();
        int start = (page - 1) * pageSize;
        int end = Math.min(start + pageSize, filtered.size());
        if (start >= filtered.size()) return List.of();
        return filtered.subList(start, end);
    }
}