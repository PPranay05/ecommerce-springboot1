package com.ecommerce.entity;

import java.io.Serializable;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Product implements Serializable {
    @Id
    private Long id;
    private String name;
    private double price;
    private int quantity;
    private String customerId;
    private String productType;
    private String uniqueItemId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getProductType() {
        return productType;
    }

    public void setProductType(String productType) {
        this.productType = productType;
    }

    public String getUniqueItemId() {
        return uniqueItemId;
    }

    public void setUniqueItemId(String uniqueItemId) {
        this.uniqueItemId = uniqueItemId;
    }
}