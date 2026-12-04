package com.example.catalog.product.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public class ProductResponse {
    private final Long id;
    @NotBlank
    @Size(min = 3, max = 32)
    @Pattern(regexp = "^[A-Za-z0-9_-]+$")
    private final String sku;

    @NotBlank
    @Size(min = 2, max = 200)
    @Pattern(regexp = ".*\\S.*")
    private final String name;

    @DecimalMin(value = "0.00")
    @Digits(integer = 10, fraction = 2)
    private final BigDecimal price;
    private final boolean active;

    public ProductResponse(Long id, String sku, String name, BigDecimal price, boolean active) {
        this.id = id;
        this.sku = sku;
        this.name = name;
        this.price = price;
        this.active = active;
    }

    public String getSku() {
        return sku;
    }

    public Long getId() {
        return id;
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
