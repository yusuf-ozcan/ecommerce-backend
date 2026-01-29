package com.example.ecommerce_backend.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.ecommerce_backend.dto.ProductDTO;
import com.example.ecommerce_backend.model.Product;
import com.example.ecommerce_backend.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Ürünleri sayfalama ile getirir ve her birini DTO'ya dönüştürür
    public Page<ProductDTO> getAllProducts(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return productRepository.findAll(pageable).map(this::convertToDTO);
    }

    // Yeni ürün kaydeder ve kaydedilen ürünü DTO olarak döner
    public ProductDTO saveProduct(Product product) {
        Product savedProduct = productRepository.save(product);
        return convertToDTO(savedProduct);
    }

    // Entity -> DTO Dönüştürücü (Mapping)
    private ProductDTO convertToDTO(Product product) {
        ProductDTO dto = new ProductDTO();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setDescription(product.getDescription());
        dto.setPrice(product.getPrice());
        dto.setImageUrl(product.getImageUrl());
        
        // Eğer ürünün bir kategorisi varsa sadece ID'sini set ediyoruz
        if (product.getCategory() != null) {
            dto.setCategoryId(product.getCategory().getId());
        }
        
        return dto;
    }
}