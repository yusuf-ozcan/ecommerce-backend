package com.example.ecommerce_backend.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.ecommerce_backend.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    // Ürün ismine göre (büyük/küçük harf duyarsız) arama yapma ve sayfalama
    Page<Product> findByNameContainingIgnoreCase(String name, Pageable pageable);
}