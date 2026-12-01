package com.example.catalog.product.dto;

import java.math.BigDecimal;

public class ProductResponse {
    private final String sku;
    private final String name;
    private final BigDecimal price;
    private final boolean active;

    public ProductResponse(String sku, String name, BigDecimal price, boolean active) {
        this.sku = sku;
        this.name = name;
        this.price = price;
        this.active = active;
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

    public boolean isActive() {
        return active;
    }
}
