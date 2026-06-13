package com.ecommerce.service;

import com.ecommerce.entity.Stock;
import com.ecommerce.util.StockFileStorage;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StockService {

    private List<Stock> stockList = StockFileStorage.load();

    private void persist() {
        StockFileStorage.save(stockList);
    }

    public Stock initStock(Long productId, int quantity) {
        Stock stock = new Stock(productId, quantity);
        stockList.add(stock);
        persist();
        return stock;
    }

    public Stock getStock(Long productId) {
        return stockList.stream()
                .filter(s -> s.getProductId().equals(productId))
                .findFirst()
                .orElse(null);
    }

    public void reserve(Long productId, int quantity) {
        Stock stock = getStock(productId);
        if (stock == null) {
            throw new RuntimeException("Stock not found for product: " + productId);
        }
        if (stock.getPurchasableQuantity() < quantity) {
            throw new RuntimeException(
                    "Not enough stock. Purchasable: " + stock.getPurchasableQuantity()
            );
        }
        stock.setReservedQuantity(stock.getReservedQuantity() + quantity);
        persist();
    }

    public void releaseReservation(Long productId, int quantity) {
        Stock stock = getStock(productId);
        if (stock == null) return;
        int newReserved = stock.getReservedQuantity() - quantity;
        stock.setReservedQuantity(Math.max(newReserved, 0));
        persist();
    }

    public void confirmPurchase(Long productId, int quantity) {
        Stock stock = getStock(productId);
        if (stock == null) {
            throw new RuntimeException("Stock not found for product: " + productId);
        }
        stock.setAvailableQuantity(stock.getAvailableQuantity() - quantity);
        int newReserved = stock.getReservedQuantity() - quantity;
        stock.setReservedQuantity(Math.max(newReserved, 0));
        persist();
    }

    public List<Stock> getAllStock() {
        return stockList;
    }

    public Stock restock(Long productId, int quantity) {
        Stock stock = getStock(productId);
        if (stock == null) {
            throw new RuntimeException("Stock not found for product: " + productId);
        }
        stock.setAvailableQuantity(stock.getAvailableQuantity() + quantity);
        persist();
        return stock;
    }

    public void deleteStock(Long productId) {
        stockList.removeIf(s -> s.getProductId().equals(productId));
        persist();
    }
}