package com.ecommerce.entity;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

public class Purchase implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long purchaseId;
    private Long customerId;
    private List<CartItem> items;
    private double totalPrice;
    private String status;
    private LocalDateTime createdAt;

    public Long getPurchaseId() { return purchaseId; }
    public void setPurchaseId(Long purchaseId) { this.purchaseId = purchaseId; }

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }

    public List<CartItem> getItems() { return items; }
    public void setItems(List<CartItem> items) { this.items = items; }

    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}