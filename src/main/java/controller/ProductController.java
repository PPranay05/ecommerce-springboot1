package com.ecommerce.controller;

import com.ecommerce.entity.Product;
import com.ecommerce.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@Tag(name = "Products", description = "APIs for managing products in the e-commerce store")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @Operation(summary = "Add a new product",
            description = "Adds a product to the list and saves it to the file store")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Product added successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid product data")
    })
    @PostMapping
    public Product add(@RequestBody Product product) {
        return service.addProduct(product);
    }

    @Operation(summary = "Get all products",
            description = "Returns the full list of all products from file storage")
    @ApiResponse(responseCode = "200", description = "List of all products returned successfully")
    @GetMapping
    public List<Product> getAll() {
        return service.getAllProducts();
    }

    @Operation(summary = "Get product by ID",
            description = "Returns a single product matching the given ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Product found and returned"),
            @ApiResponse(responseCode = "404", description = "Product not found")
    })
    @GetMapping("/{id}")
    public Product getById(
            @Parameter(description = "ID of the product to retrieve", example = "1")
            @PathVariable Long id) {
        return service.getProductById(id);
    }

    @Operation(summary = "Delete a product by ID",
            description = "Removes the product with the given ID from the store")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Product deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Product not found")
    })
    @DeleteMapping("/{id}")
    public String delete(
            @Parameter(description = "ID of the product to delete", example = "1")
            @PathVariable Long id) {
        service.deleteProduct(id);
        return "Product deleted successfully";
    }

    @Operation(summary = "Filter products by type with pagination",
            description = "Returns paginated products filtered by productType. Each page returns up to 10 results.")
    @ApiResponse(responseCode = "200", description = "Filtered and paginated product list returned")
    @GetMapping("/filter")
    public List<Product> filterByType(
            @Parameter(description = "Product type or category to filter by", example = "Electronics")
            @RequestParam String type,
            @Parameter(description = "Page number starting from 1", example = "1")
            @RequestParam(defaultValue = "1") int page) {
        return service.getByTypeWithPagination(type, page);
    }
}