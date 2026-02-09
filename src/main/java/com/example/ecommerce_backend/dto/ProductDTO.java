package com.example.ecommerce_backend.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime; // Import eklendi

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductDTO {
    
    private Long id;

    @NotBlank(message = "Ürün adı boş olamaz")
    private String name;

    @NotBlank(message = "Ürün açıklaması boş olamaz")
    private String description;

    @NotNull(message = "Fiyat boş olamaz")
    @Positive(message = "Fiyat sıfırdan büyük olmalıdır")
    private BigDecimal price;

    private String imageUrl;

    @NotNull(message = "Kategori ID boş olamaz")
    private Long categoryId;

    private String categoryName;
    
    @NotNull(message = "Stok bilgisi boş olamaz")
    @Min(value = 0, message = "Stok miktarı negatif olamaz")
    private Integer stock;

    // --- Son Dokunuşlar: Yeni alanlar eklendi ---
    private boolean deleted; 
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}