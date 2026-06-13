package com.ecommerce.controller;

import com.ecommerce.entity.CartItem;
import com.ecommerce.service.CartService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
@Tag(name = "Cart", description = "APIs for managing per-customer shopping cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @Operation(summary = "Add item to cart",
            description = "Adds product to the cart of a specific customer")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Item added to cart"),
            @ApiResponse(responseCode = "400", description = "Customer not found or insufficient stock")
    })
    @PostMapping("/add")
    public CartItem addToCart(
            @Parameter(description = "Customer ID", example = "1")
            @RequestParam Long customerId,
            @Parameter(description = "Product ID", example = "1")
            @RequestParam Long productId,
            @Parameter(description = "Quantity", example = "2")
            @RequestParam int quantity) {
        return cartService.addToCart(customerId, productId, quantity);
    }

    @Operation(summary = "View customer cart",
            description = "Returns all items in the cart for a specific customer")
    @ApiResponse(responseCode = "200", description = "Cart items returned")
    @GetMapping
    public List<CartItem> getCart(
            @Parameter(description = "Customer ID", example = "1")
            @RequestParam Long customerId) {
        return cartService.getCartItems(customerId);
    }

    @Operation(summary = "Remove item from cart",
            description = "Removes a specific item from customer cart")
    @ApiResponse(responseCode = "200", description = "Item removed")
    @DeleteMapping("/{itemId}")
    public String removeItem(
            @Parameter(description = "Customer ID", example = "1")
            @RequestParam Long customerId,
            @Parameter(description = "Cart Item ID", example = "1")
            @PathVariable Long itemId) {
        cartService.removeItem(customerId, itemId);
        return "Item removed from cart";
    }

    @Operation(summary = "Clear customer cart",
            description = "Removes all items from customer cart")
    @ApiResponse(responseCode = "200", description = "Cart cleared")
    @DeleteMapping("/clear")
    public String clearCart(
            @Parameter(description = "Customer ID", example = "1")
            @RequestParam Long customerId) {
        cartService.clearCart(customerId);
        return "Cart cleared successfully";
    }

    @Operation(summary = "Get cart total",
            description = "Returns total price of all items in customer cart")
    @ApiResponse(responseCode = "200", description = "Total returned")
    @GetMapping("/total")
    public double getCartTotal(
            @Parameter(description = "Customer ID", example = "1")
            @RequestParam Long customerId) {
        return cartService.getCartTotal(customerId);
    }
}