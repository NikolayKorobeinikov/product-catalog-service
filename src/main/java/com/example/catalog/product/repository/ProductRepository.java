package com.example.catalog.product.repository;

import com.example.catalog.product.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
    boolean existsBySku(String sku);
    Product deleteProductById(Long id);
    boolean existsBySkuAndIdNot(String sku, Long id);
}
