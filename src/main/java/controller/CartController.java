package com.ecommerce.controller;

import com.ecommerce.entity.CartItem;
import com.ecommerce.service.CartService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
//test
@RestController
@RequestMapping("/cart")
public class CartController {

    private final CartService service;

    public CartController(CartService service) {
        this.service = service;
    }


    @PostMapping("/{productId}")
    public CartItem addToCart(@PathVariable Long productId,
                              @RequestParam int quantity) {
        return service.addToCart(productId, quantity);
    }


    @GetMapping
    public List<CartItem> getCart() {
        return service.getCartItems();
    }


    @DeleteMapping("/{id}")
    public String remove(@PathVariable Long id) {
        service.removeItem(id);
        return "Item removed";
    }
}