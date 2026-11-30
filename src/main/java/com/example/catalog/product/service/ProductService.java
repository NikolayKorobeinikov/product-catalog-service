package com.example.catalog.product.service;

import com.example.catalog.product.dto.CreateProductRequest;
import com.example.catalog.product.entity.Product;
import com.example.catalog.product.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product createProduct(CreateProductRequest productRequest) {
        Product product = new Product(null,
                productRequest.getSku(),
                productRequest.getName(),
                productRequest.getPrice(),
                true);

        if (productRepository.existsBySku(product.getSku())) {
            throw new IllegalArgumentException("SKU already exists");
        }

        return productRepository.save(product);
    }


}
