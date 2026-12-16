package com.example.catalog.product.controller;

import com.example.catalog.product.dto.ProductResponse;
import com.example.catalog.product.service.ProductService;
import org.junit.jupiter.api.Test;
import  org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(ProductController.class)
class ProductControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProductService productService;

    @Test
    void shouldGetProductById() throws Exception {

        ProductResponse product = new ProductResponse(
                1L,
                "MONITOR-24",
                "Монитор 24 дюйма",
                new BigDecimal("14990.00"),
                true
        );

        when(productService.getProduct(1L))
                .thenReturn(product);

        mockMvc.perform(get("/api/v1/products/1"))

                .andExpect(status().isOk())

                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.sku").value("MONITOR-24"))
                .andExpect(jsonPath("$.name").value("Монитор 24 дюйма"));
    }
}