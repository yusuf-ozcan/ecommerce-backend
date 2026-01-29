package com.example.ecommerce_backend.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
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

    // Hatanın sebebi olan eksik alan:
    private String imageUrl; 

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    @NotNull(message = "Kategori boş olamaz")
    private Category category;
}