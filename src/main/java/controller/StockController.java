package com.ecommerce.controller;

import com.ecommerce.entity.Stock;
import com.ecommerce.service.StockService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/stock")
@Tag(name = "Stock", description = "APIs for managing product stock levels")
public class StockController {

    private final StockService stockService;

    public StockController(StockService stockService) {
        this.stockService = stockService;
    }

    @Operation(summary = "Get all stock",
            description = "Returns stock details for all products")
    @ApiResponse(responseCode = "200", description = "Stock list returned successfully")
    @GetMapping
    public List<Stock> getAllStock() {
        return stockService.getAllStock();
    }

    @Operation(summary = "Get stock by product ID",
            description = "Returns stock details for a specific product")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Stock found"),
            @ApiResponse(responseCode = "404", description = "Stock not found for product")
    })
    @GetMapping("/{productId}")
    public Stock getStock(
            @Parameter(description = "Product ID to check stock", example = "1")
            @PathVariable Long productId) {
        Stock stock = stockService.getStock(productId);
        if (stock == null) throw new RuntimeException("Stock not found for product: " + productId);
        return stock;
    }

    @Operation(summary = "Restock a product",
            description = "Adds more quantity to available stock for a product")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Stock updated successfully"),
            @ApiResponse(responseCode = "404", description = "Product stock not found")
    })
    @PutMapping("/{productId}/restock")
    public Stock restock(
            @Parameter(description = "Product ID to restock", example = "1")
            @PathVariable Long productId,
            @Parameter(description = "Quantity to add", example = "50")
            @RequestParam int quantity) {
        return stockService.restock(productId, quantity);
    }
}