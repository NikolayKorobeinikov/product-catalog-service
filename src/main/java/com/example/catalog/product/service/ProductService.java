package com.example.catalog.product.service;

import com.example.catalog.product.dto.CreateProductRequest;
import com.example.catalog.product.entity.Product;
import com.example.catalog.product.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Transactional
    public Product createProduct(CreateProductRequest productRequest) {

        if (productRepository.existsBySku(productRequest.getSku())) {
            throw new IllegalArgumentException("SKU already exists");
        }

        Product product = new Product(
                productRequest.getSku(),
                productRequest.getName(),
                productRequest.getPrice(),
                true);

        return productRepository.save(product);
    }
}
