package com.example.ecommerce_backend.dto;

import lombok.Data;

/**
 * Data Transfer Object for Product entity.
 * Used for transferring data between the Controller and Service layers.
 */
@Data
public class ProductDTO {
    private Long id;
    private String name;
    private String description;
    private Double price;
    private String imageUrl;
    private Long categoryId;
    
    /**
     * Represents the available quantity in inventory.
     * Required for stock validation during the checkout process.
     */
    private Integer stock;
}