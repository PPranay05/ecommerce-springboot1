package com.ecommerce.controller;

import com.ecommerce.entity.Product;
import com.ecommerce.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // -----------------------------
    // ADD PRODUCT
    // -----------------------------
    @PostMapping
    public Product add(@RequestBody Product product) {
        return service.addProduct(product);
    }

    // -----------------------------
    // GET ALL PRODUCTS
    // -----------------------------
    @GetMapping
    public List<Product> getAll() {
        return service.getAllProducts();
    }

    // -----------------------------
    // GET PRODUCT BY ID
    // -----------------------------
    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        return service.getProductById(id);
    }

    // -----------------------------
    // DELETE PRODUCT
    // -----------------------------
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteProduct(id);
        return "Product deleted successfully";
    }

    // -----------------------------
    // 🔥 FILTER + PAGINATION API (MAIN REQUIREMENT)
    // -----------------------------
    @GetMapping("/filter")
    public List<Product> filterByType(
            @RequestParam String type,
            @RequestParam(defaultValue = "1") int page
    ) {
        return service.getByTypeWithPagination(type, page);
    }
}