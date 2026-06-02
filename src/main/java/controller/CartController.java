package com.ecommerce.controller;

import com.ecommerce.entity.CartItem;
import com.ecommerce.service.CartService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
public class CartController {

    private final CartService service;

    public CartController(CartService service) {
        this.service = service;
    }

    // 🛒 Add to cart
    @PostMapping("/{productId}")
    public CartItem addToCart(@PathVariable Long productId,
                              @RequestParam int quantity) {
        return service.addToCart(productId, quantity);
    }

    // 📦 View cart
    @GetMapping
    public List<CartItem> getCart() {
        return service.getCartItems();
    }

    // ❌ Remove item
    @DeleteMapping("/{id}")
    public String remove(@PathVariable Long id) {
        service.removeItem(id);
        return "Item removed";
    }
}