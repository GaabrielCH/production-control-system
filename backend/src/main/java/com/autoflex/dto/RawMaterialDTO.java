package com.autoflex.dto;

import java.math.BigDecimal;

public class RawMaterialDTO {
    
    private Long id;
    private String name;
    private BigDecimal stockQuantity;

    public RawMaterialDTO() {
    }

    public RawMaterialDTO(Long id, String name, BigDecimal stockQuantity) {
        this.id = id;
        this.name = name;
        this.stockQuantity = stockQuantity;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(BigDecimal stockQuantity) {
        this.stockQuantity = stockQuantity;
    }
}
