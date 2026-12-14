package com.example.catalog.product.service;

import com.example.catalog.product.dto.CreateProductRequest;
import com.example.catalog.product.dto.ProductResponse;
import com.example.catalog.product.dto.UpdateProductRequest;
import com.example.catalog.product.entity.Product;
import com.example.catalog.product.exception.ProductNotFoundException;
import com.example.catalog.product.exception.ProductSkuConflictException;
import com.example.catalog.product.repository.ProductRepository;
import org.springframework.data.domain.Sort;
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

    private ProductResponse toResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getSku(),
                product.getName(),
                product.getPrice(),
                product.getActive()
        );
    }

    @Transactional
    public ProductResponse createProduct(CreateProductRequest productRequest) {

        if (productRepository.existsBySku(productRequest.getSku())) {
            throw new ProductSkuConflictException(productRequest.getSku());
        }

        Product product = new Product(
                productRequest.getSku(),
                productRequest.getName(),
                productRequest.getPrice(),
                productRequest.getActive() != null
                        ? productRequest.getActive()
                        : true
        );

        Product savedProduct = productRepository.save(product);

        return toResponse(savedProduct);
    }

    public ProductResponse getProduct(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        return toResponse(product);
    }

    public List<ProductResponse> getAllProducts() {
        return productRepository.findAll(Sort.by("id").ascending())
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        productRepository.delete(product);
    }

    @Transactional
    public ProductResponse update(UpdateProductRequest request, Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        if (productRepository.existsBySkuAndIdNot(request.getSku(), id)) {
            throw new ProductSkuConflictException(request.getSku());
        }

        product.setSku(request.getSku());
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setActive(request.getActive());

        return toResponse(product);
    }
}