package com.ecommerce.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;
import java.time.LocalDateTime;

@Schema(description = "Stock entity tracking available and reserved quantity per product")
public class Stock implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "Product ID this stock belongs to", example = "1")
    private Long productId;

    @Schema(description = "Total available quantity in warehouse", example = "100")
    private int availableQuantity;

    @Schema(description = "Quantity reserved by carts (not yet purchased)", example = "5")
    private int reservedQuantity;

    @Schema(description = "Last time stock was updated")
    private LocalDateTime lastUpdatedAt;

    public Stock() {}

    public Stock(Long productId, int availableQuantity) {
        this.productId = productId;
        this.availableQuantity = availableQuantity;
        this.reservedQuantity = 0;
        this.lastUpdatedAt = LocalDateTime.now();
    }

    // Purchasable stock = available - reserved
    public int getPurchasableQuantity() {
        return availableQuantity - reservedQuantity;
    }

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public int getAvailableQuantity() { return availableQuantity; }
    public void setAvailableQuantity(int availableQuantity) {
        this.availableQuantity = availableQuantity;
        this.lastUpdatedAt = LocalDateTime.now();
    }

    public int getReservedQuantity() { return reservedQuantity; }
    public void setReservedQuantity(int reservedQuantity) {
        this.reservedQuantity = reservedQuantity;
        this.lastUpdatedAt = LocalDateTime.now();
    }

    public LocalDateTime getLastUpdatedAt() { return lastUpdatedAt; }
    public void setLastUpdatedAt(LocalDateTime lastUpdatedAt) {
        this.lastUpdatedAt = lastUpdatedAt;
    }
}