package com.ecommerce.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)   // ← ADD THIS LINE
@Schema(description = "Product entity stored in the e-commerce system")
public class Product implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "Auto-generated product ID", example = "1")
    private Long id;

    @Schema(description = "Unique product name", example = "Laptop Pro 15")
    private String name;

    @Schema(description = "Price in rupees", example = "49999.99")
    private double price;

    @Schema(description = "Category or type of the product", example = "Electronics")
    private String productType;

    @Schema(description = "Unique item identifier (SKU)", example = "SKU-2024-LP15")
    private String uniqueItemId;

    @Schema(description = "Brand of the product", example = "Samsung")
    private String brand;

    @Schema(description = "Detailed product description", example = "15 inch laptop with 16GB RAM")
    private String description;

    @Schema(description = "URL of product image", example = "https://example.com/image.jpg")
    private String imageUrl;

    @Schema(description = "Discount percentage", example = "10.0")
    private double discount;

    @Schema(description = "Product rating out of 5", example = "4.5")
    private double rating;

    @Schema(description = "ID of the customer who listed this product", example = "CUST001")
    private String customerId;
}