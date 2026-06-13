package com.ecommerce.service;

import com.ecommerce.entity.CartItem;
import com.ecommerce.entity.Purchase;
import com.ecommerce.entity.Stock;
import com.ecommerce.util.PurchaseFileStorage;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PurchaseService {

    private final CartService cartService;
    private final StockService stockService;
    private final CustomerService customerService;
    private Long idCounter = 1L;

    public PurchaseService(CartService cartService,
                           StockService stockService,
                           CustomerService customerService) {
        this.cartService = cartService;
        this.stockService = stockService;
        this.customerService = customerService;
    }

    public Purchase checkout(Long customerId) {


        if (!customerService.exists(customerId)) {
            throw new RuntimeException("Customer not found with id: " + customerId +
                    ". Please register first at POST /customers/register");
        }


        List<CartItem> items = cartService.getCartItems(customerId);
        if (items.isEmpty()) {
            throw new RuntimeException("Cart is empty for customer: " + customerId);
        }


        for (CartItem item : items) {
            Stock stock = stockService.getStock(item.getProductId());
            if (stock == null) {
                throw new RuntimeException(
                        "Stock not found for product: " + item.getProductId());
            }
            if (stock.getAvailableQuantity() < item.getQuantity()) {
                throw new RuntimeException(
                        "Not enough stock for: " + item.getProductName() +
                                ". Available: " + stock.getAvailableQuantity() +
                                ", Requested: " + item.getQuantity());
            }
        }


        double total = items.stream()
                .mapToDouble(i -> i.getPrice() * i.getQuantity())
                .sum();


        Purchase purchase = new Purchase();
        purchase.setPurchaseId(idCounter++);
        purchase.setCustomerId(customerId);
        purchase.setItems(List.copyOf(items));
        purchase.setTotalPrice(total);
        purchase.setStatus("CONFIRMED");
        purchase.setCreatedAt(LocalDateTime.now());


        for (CartItem item : items) {
            stockService.confirmPurchase(item.getProductId(), item.getQuantity());
        }


        List<Purchase> all = PurchaseFileStorage.load();
        all.add(purchase);
        PurchaseFileStorage.save(all);


        cartService.clearCart(customerId);

        return purchase;
    }

    public List<Purchase> getByCustomerId(Long customerId) {
        if (!customerService.exists(customerId)) {
            throw new RuntimeException("Customer not found with id: " + customerId);
        }
        return PurchaseFileStorage.load().stream()
                .filter(p -> p.getCustomerId().equals(customerId))
                .toList();
    }
}