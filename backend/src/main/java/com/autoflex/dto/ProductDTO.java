package com.autoflex.dto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class ProductDTO {
    
    private Long id;
    private String name;
    private BigDecimal value;
    private List<ProductRawMaterialDTO> rawMaterials = new ArrayList<>();

    public ProductDTO() {
    }

    public ProductDTO(Long id, String name, BigDecimal value) {
        this.id = id;
        this.name = name;
        this.value = value;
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

    public BigDecimal getValue() {
        return value;
    }

    public void setValue(BigDecimal value) {
        this.value = value;
    }

    public List<ProductRawMaterialDTO> getRawMaterials() {
        return rawMaterials;
    }

    public void setRawMaterials(List<ProductRawMaterialDTO> rawMaterials) {
        this.rawMaterials = rawMaterials;
    }
}
