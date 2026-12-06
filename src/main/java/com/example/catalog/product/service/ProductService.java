package com.example.catalog.product.service;

import com.example.catalog.product.dto.CreateProductRequest;
import com.example.catalog.product.dto.ProductResponse;
import com.example.catalog.product.dto.UpdateProductRequest;
import com.example.catalog.product.entity.Product;
import com.example.catalog.product.repository.ProductRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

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

//          я так понимаю это условие уже лишнее

//        if (!productRequest.getSku().matches("[A-Z]+-[0-9]+")) {
//            throw new IllegalArgumentException("Invalid SKU format");
//        }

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
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Product not found");
        }
        return productRepository.deleteProductById(id);
    }


    @Transactional
    public ProductResponse update(@Valid UpdateProductRequest request, Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("404 Not Found"));

        if (productRepository.existsBySkuAndIdNot(request.getSku(), id)) {
            throw new RuntimeException("Product with this SKU already exists");
        }

        product.setSku(request.getSku());
        product.setName(request.getName());
        product.setPrice(request.getPrice());

        Product updatedProduct = productRepository.save(product);

        return new ProductResponse(
                updatedProduct.getId(),
                updatedProduct.getSku(),
                updatedProduct.getName(),
                updatedProduct.getPrice(),
                updatedProduct.getActive()
        );
    }

}
