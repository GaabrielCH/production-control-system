package com.autoflex.dto;

import java.math.BigDecimal;

public class ProductRawMaterialDTO {
    
    private Long id;
    private Long rawMaterialId;
    private String rawMaterialName;
    private BigDecimal quantityRequired;

    public ProductRawMaterialDTO() {
    }

    public ProductRawMaterialDTO(Long id, Long rawMaterialId, String rawMaterialName, BigDecimal quantityRequired) {
        this.id = id;
        this.rawMaterialId = rawMaterialId;
        this.rawMaterialName = rawMaterialName;
        this.quantityRequired = quantityRequired;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getRawMaterialId() {
        return rawMaterialId;
    }

    public void setRawMaterialId(Long rawMaterialId) {
        this.rawMaterialId = rawMaterialId;
    }

    public String getRawMaterialName() {
        return rawMaterialName;
    }

    public void setRawMaterialName(String rawMaterialName) {
        this.rawMaterialName = rawMaterialName;
    }

    public BigDecimal getQuantityRequired() {
        return quantityRequired;
    }

    public void setQuantityRequired(BigDecimal quantityRequired) {
        this.quantityRequired = quantityRequired;
    }
}
