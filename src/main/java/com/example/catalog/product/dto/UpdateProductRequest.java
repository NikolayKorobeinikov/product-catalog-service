package com.example.catalog.product.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public class UpdateProductRequest {
    @NotBlank
    @Size(min = 3, max = 32)
    @Pattern(regexp = "^[A-Za-z0-9_-]+$")
    private final String sku;

    @NotBlank
    @Size(min = 2, max = 200)
    @Pattern(regexp = ".*\\S.*")
    private final String name;

    @NotNull
    @DecimalMin(value = "0.00")
    @Digits(integer = 10, fraction = 2)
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

    public Boolean getActive() {
        return null;
    }
}
