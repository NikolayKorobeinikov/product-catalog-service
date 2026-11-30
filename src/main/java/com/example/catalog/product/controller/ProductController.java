package com.example.catalog.product.controller;

import com.example.catalog.product.service.ProductService;
import org.springframework.web.bind.annotation.RestController;

@RestController("/api/v1/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    
}
