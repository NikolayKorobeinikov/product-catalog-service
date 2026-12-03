package com.example.catalog.product.service;

import com.example.catalog.product.dto.CreateProductRequest;
import com.example.catalog.product.dto.UpdateProductRequest;
import com.example.catalog.product.entity.Product;
import com.example.catalog.product.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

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

        if (!productRequest.getSku().matches("[A-Z]+-[0-9]+")) {
            throw new IllegalArgumentException("Invalid SKU format");
        } // я так понимаю это условие уже лишнее

        Product product = new Product(
                productRequest.getSku(),
                productRequest.getName(),
                productRequest.getPrice(),
                true);

        return productRepository.save(product);
    }

    public Product getProduct(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("404 Not Found"));
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll().stream().sorted().toList();
    }

    public Product deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("404 Not Found");
        }
        return productRepository.deleteProductById(id);
    }
}
