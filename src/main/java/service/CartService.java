package com.ecommerce.service;

import com.ecommerce.entity.CartItem;
import com.ecommerce.entity.Product;
import com.ecommerce.util.CartFileStorage;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CartService {


    private Map<Long, List<CartItem>> customerCarts = new HashMap<>();
    private Long idCounter = 1L;

    private final ProductService productService;
    private final StockService stockService;
    private final CustomerService customerService;

    public CartService(ProductService productService,
                       StockService stockService,
                       CustomerService customerService) {
        this.productService = productService;
        this.stockService = stockService;
        this.customerService = customerService;
        // Load carts from file
        this.customerCarts = CartFileStorage.loadMap();
    }


    private void validateCustomer(Long customerId) {
        if (!customerService.exists(customerId)) {
            throw new RuntimeException("Customer not found with id: " + customerId +
                    ". Please register first at POST /customers/register");
        }
    }

    // Get or create cart for customer
    private List<CartItem> getOrCreateCart(Long customerId) {
        return customerCarts.computeIfAbsent(customerId, k -> new ArrayList<>());
    }

    public CartItem addToCart(Long customerId, Long productId, int quantity) {
        validateCustomer(customerId);

        Product product = productService.getProductById(productId);
        if (product == null) {
            throw new RuntimeException("Product not found with id: " + productId);
        }

        List<CartItem> cartItems = getOrCreateCart(customerId);


        CartItem existing = cartItems.stream()
                .filter(i -> i.getProductId().equals(productId))
                .findFirst()
                .orElse(null);

        if (existing != null) {
            stockService.reserve(productId, quantity);
            existing.setQuantity(existing.getQuantity() + quantity);
            CartFileStorage.saveMap(customerCarts);
            return existing;
        }


        stockService.reserve(productId, quantity);

        CartItem item = new CartItem();
        item.setId(idCounter++);
        item.setProductId(product.getId());
        item.setProductName(product.getName());
        item.setPrice(product.getPrice());
        item.setQuantity(quantity);

        cartItems.add(item);
        CartFileStorage.saveMap(customerCarts);
        return item;
    }

    public List<CartItem> getCartItems(Long customerId) {
        validateCustomer(customerId);
        return getOrCreateCart(customerId);
    }

    public void removeItem(Long customerId, Long itemId) {
        validateCustomer(customerId);
        List<CartItem> cartItems = getOrCreateCart(customerId);
        cartItems.stream()
                .filter(item -> item.getId().equals(itemId))
                .findFirst()
                .ifPresent(item -> {
                    stockService.releaseReservation(item.getProductId(), item.getQuantity());
                    cartItems.remove(item);
                    CartFileStorage.saveMap(customerCarts);
                });
    }

    public void clearCart(Long customerId) {
        List<CartItem> cartItems = getOrCreateCart(customerId);
        for (CartItem item : cartItems) {
            stockService.releaseReservation(item.getProductId(), item.getQuantity());
        }
        cartItems.clear();
        CartFileStorage.saveMap(customerCarts);
    }

    public double getCartTotal(Long customerId) {
        validateCustomer(customerId);
        return getOrCreateCart(customerId).stream()
                .mapToDouble(item -> item.getPrice() * item.getQuantity())
                .sum();
    }
}