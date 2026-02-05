package com.example.ecommerce_backend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.ecommerce_backend.model.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    // İsime göre kategori bulmak için (Opsiyonel)
    Optional<Category> findByNameIgnoreCase(String name);
}