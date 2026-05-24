package com.example.bai1.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class StockRequest {

    @NotBlank(message = "SKU must not be blank")
    private String sku;

    @Positive(message = "Quantity must be greater than 0")
    private int quantity;

    // Getter & Setter
    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
