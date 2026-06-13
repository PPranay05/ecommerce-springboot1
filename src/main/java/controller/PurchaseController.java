package com.ecommerce.controller;

import com.ecommerce.entity.Purchase;
import com.ecommerce.service.PurchaseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/purchase")
@Tag(name = "Purchase", description = "APIs for checkout and purchase history")
public class PurchaseController {

    private final PurchaseService purchaseService;

    public PurchaseController(PurchaseService purchaseService) {
        this.purchaseService = purchaseService;
    }

    @Operation(summary = "Checkout",
            description = "Converts cart items into a confirmed purchase and reduces stock")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Purchase confirmed successfully"),
            @ApiResponse(responseCode = "400", description = "Cart is empty or insufficient stock")
    })
    @PostMapping("/checkout")
    public Purchase checkout(
            @Parameter(description = "ID of the customer checking out", example = "1")
            @RequestParam Long customerId) {
        return purchaseService.checkout(customerId);
    }

    @Operation(summary = "Get purchase history by customer",
            description = "Returns all past purchases made by a specific customer")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Purchase history returned successfully"),
            @ApiResponse(responseCode = "404", description = "No purchases found for customer")
    })
    @GetMapping("/customer/{id}")
    public List<Purchase> getByCustomer(
            @Parameter(description = "Customer ID to fetch purchase history", example = "1")
            @PathVariable Long id) {
        return purchaseService.getByCustomerId(id);
    }
}