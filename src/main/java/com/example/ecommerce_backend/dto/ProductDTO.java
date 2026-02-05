package com.example.ecommerce_backend.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

/**
 * Data Transfer Object for Product entity.
 * Used for transferring data between the Controller and Service layers.
 */
@Data
public class ProductDTO {
    private Long id;

    @NotBlank(message = "Ürün adı boş olamaz")
    private String name;

    @NotBlank(message = "Ürün açıklaması boş olamaz")
    private String description;

    @NotNull(message = "Fiyat boş olamaz")
    @Positive(message = "Fiyat sıfırdan büyük olmalıdır")
    private Double price;

    private String imageUrl;

    @NotNull(message = "Kategori ID boş olamaz")
    private Long categoryId;
    
    /**
     * Represents the available quantity in inventory.
     * Required for stock validation during the checkout process.
     */
    @NotNull(message = "Stok bilgisi boş olamaz")
    @Min(value = 0, message = "Stok miktarı negatif olamaz")
    private Integer stock;
}