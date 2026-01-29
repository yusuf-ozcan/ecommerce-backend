package com.example.ecommerce_backend.dto;

import lombok.Data;

@Data
public class ProductDTO {
    private Long id;
    private String name;
    private String description;
    private Double price;
    private String imageUrl;
    private Long categoryId; // Sadece kategori ID'sini dönmek yeterlidir
}