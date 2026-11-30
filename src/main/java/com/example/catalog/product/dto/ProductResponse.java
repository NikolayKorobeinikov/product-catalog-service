package com.example.catalog.product.dto;

import java.math.BigDecimal;

public class ProductResponse {
    private String sku;
    private String name;
    private BigDecimal price;
    private Boolean active;

    public ProductResponse(String sku, String name, BigDecimal price, Boolean active) {
        this.sku = sku;
        this.name = name;
        this.price = price;
        this.active = active;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }
}
