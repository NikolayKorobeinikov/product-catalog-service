package com.example.catalog.product.dto;

import java.math.BigDecimal;

public class UpdateProductRequest {
    private final String sku;
    private final String name;
    private final BigDecimal price;

    public UpdateProductRequest(String sku, String name, BigDecimal price) {
        this.sku = sku;
        this.name = name;
        this.price = price;
    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }
}
