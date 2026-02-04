package com.autoflex.dto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class ProductionSuggestionDTO {
    
    private List<ProductionItemDTO> suggestedProduction = new ArrayList<>();
    private BigDecimal totalValue = BigDecimal.ZERO;

    public ProductionSuggestionDTO() {
    }

    // Getters and Setters
    public List<ProductionItemDTO> getSuggestedProduction() {
        return suggestedProduction;
    }

    public void setSuggestedProduction(List<ProductionItemDTO> suggestedProduction) {
        this.suggestedProduction = suggestedProduction;
    }

    public BigDecimal getTotalValue() {
        return totalValue;
    }

    public void setTotalValue(BigDecimal totalValue) {
        this.totalValue = totalValue;
    }

    public void addProductionItem(ProductionItemDTO item) {
        this.suggestedProduction.add(item);
        this.totalValue = this.totalValue.add(item.getTotalValue());
    }
}
