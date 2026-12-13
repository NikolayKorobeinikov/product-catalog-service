package com.example.catalog.product.service;

import com.example.catalog.product.dto.CreateProductRequest;
import com.example.catalog.product.dto.ProductResponse;
import com.example.catalog.product.entity.Product;
import com.example.catalog.product.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void shouldCreateProduct() {
        CreateProductRequest request = new CreateProductRequest(
                "MONITOR-24",
                "Монитор 24 дюйма",
                new BigDecimal("14990.00"),
                true
        );

        when(productRepository.existsBySku("MONITOR-24"))
                .thenReturn(false);

        when(productRepository.save(any(Product.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ProductResponse product = productService.createProduct(request);

        assertEquals("MONITOR-24", product.sku());
        assertEquals("Монитор 24 дюйма", product.name());
        assertEquals(new BigDecimal("14990.00"), product.price());
    }
}