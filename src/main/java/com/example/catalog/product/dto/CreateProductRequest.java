package com.example.catalog.product.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public class CreateProductRequest {
    @NotBlank
    @Size(min = 3, max = 32)
    @Pattern(regexp = "^[A-Z0-9_-]+$")
    private final String sku;

    @NotBlank
    @Size(min = 2, max = 200)
    @Pattern(regexp = ".*\\S.*")
    private final String name;

    @NotNull
    @DecimalMin(value = "0.00")
    @DecimalMax(value = "9999999999.99")
    @Digits(integer = 10, fraction = 2)
    private final BigDecimal price;
    private final Boolean active;

    public CreateProductRequest(String sku, String name, BigDecimal price, Boolean active) {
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

    public Boolean getActive() {
        return active;
    }
}
