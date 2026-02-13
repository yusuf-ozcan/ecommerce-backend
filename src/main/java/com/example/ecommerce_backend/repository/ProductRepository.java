package com.example.ecommerce_backend.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.ecommerce_backend.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    // İsme göre arama (Service katmanındaki searchProductsByName için)
    Page<Product> findByNameContainingIgnoreCase(String name, Pageable pageable);
    
    // Kategoriye göre listeleme (Service katmanındaki getProductsByCategory için)
    Page<Product> findByCategoryId(Long categoryId, Pageable pageable);

    // Gelişmiş Arama: Hem isim hem açıklama içinde ara
    @Query("SELECT p FROM Product p WHERE " +
           "(LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(p.description) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
           "AND p.deleted = false")
    Page<Product> searchByKeyword(@Param("keyword") String keyword, Pageable pageable);

    // Soft Delete: Sadece silinmemiş ürünleri getirmek için yardımcı metod
    Page<Product> findByDeletedFalse(Pageable pageable);
}