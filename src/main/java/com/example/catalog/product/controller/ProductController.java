package com.example.catalog.product.controller;

import com.example.catalog.product.dto.CreateProductRequest;
import com.example.catalog.product.entity.Product;
import com.example.catalog.product.service.ProductService;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public Product addProduct(CreateProductRequest createProductRequest) {
        return productService.createProduct(createProductRequest);
    }

    @GetMapping("{/id}")
    public Product getProduct(Long id) {
        return productService.getProduct(id);
    }

    @GetMapping
    public Product getAllProducts() {
        return (Product) productService.getAllProducts();
    }

    @DeleteMapping("/{id}")
    public Product deleteProduct(Long id) {
        return productService.deleteProduct(id);
    }
}
