package com.example.ecommerce_backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder // Test verisi oluştururken büyük kolaylık sağlar
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Ürün adı boş olamaz")
    private String name;

    private String description;

    @Positive(message = "Fiyat sıfırdan büyük olmalıdır")
    private double price;

    @Min(value = 0, message = "Stok miktarı negatif olamaz")
    private int stockQuantity;

    @NotBlank(message = "Kategori alanı boş olamaz")
    private String category;
}