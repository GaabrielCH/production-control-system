package com.autoflex.dto;

import java.math.BigDecimal;

public class ProductionItemDTO {
    
    private Long productId;
    private String productName;
    private BigDecimal productValue;
    private BigDecimal quantity;
    private BigDecimal totalValue;

    public ProductionItemDTO() {
    }

    public ProductionItemDTO(Long productId, String productName, BigDecimal productValue, BigDecimal quantity) {
        this.productId = productId;
        this.productName = productName;
        this.productValue = productValue;
        this.quantity = quantity;
        this.totalValue = productValue.multiply(quantity);
    }

    // Getters and Setters
    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public BigDecimal getProductValue() {
        return productValue;
    }

    public void setProductValue(BigDecimal productValue) {
        this.productValue = productValue;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
        this.totalValue = this.productValue.multiply(quantity);
    }

    public BigDecimal getTotalValue() {
        return totalValue;
    }

    public void setTotalValue(BigDecimal totalValue) {
        this.totalValue = totalValue;
    }
}
