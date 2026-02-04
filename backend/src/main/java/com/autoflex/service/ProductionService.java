package com.autoflex.service;

import com.autoflex.dto.ProductionItemDTO;
import com.autoflex.dto.ProductionSuggestionDTO;
import com.autoflex.model.Product;
import com.autoflex.model.ProductRawMaterial;
import com.autoflex.model.RawMaterial;
import com.autoflex.repository.ProductRepository;
import com.autoflex.repository.RawMaterialRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

@ApplicationScoped
public class ProductionService {

    @Inject
    ProductRepository productRepository;

    @Inject
    RawMaterialRepository rawMaterialRepository;

    public ProductionSuggestionDTO calculateProductionSuggestion() {
        ProductionSuggestionDTO suggestion = new ProductionSuggestionDTO();

        // Get all products ordered by value (highest first)
        List<Product> products = productRepository.findAllOrderedByValueDesc();

        // Create a map to track available raw materials
        Map<Long, BigDecimal> availableRawMaterials = new HashMap<>();
        List<RawMaterial> rawMaterials = rawMaterialRepository.listAll();
        
        for (RawMaterial rm : rawMaterials) {
            availableRawMaterials.put(rm.getId(), rm.getStockQuantity());
        }

        // Try to produce each product (from highest value to lowest)
        for (Product product : products) {
            if (product.getRawMaterials().isEmpty()) {
                continue; // Skip products without raw materials defined
            }

            // Calculate how many units can be produced
            BigDecimal maxQuantity = calculateMaxProductionQuantity(product, availableRawMaterials);

            if (maxQuantity.compareTo(BigDecimal.ZERO) > 0) {
                // Create production item
                ProductionItemDTO item = new ProductionItemDTO(
                        product.getId(),
                        product.getName(),
                        product.getValue(),
                        maxQuantity
                );

                suggestion.addProductionItem(item);

                // Update available raw materials
                for (ProductRawMaterial prm : product.getRawMaterials()) {
                    Long rmId = prm.getRawMaterial().getId();
                    BigDecimal used = prm.getQuantityRequired().multiply(maxQuantity);
                    BigDecimal remaining = availableRawMaterials.get(rmId).subtract(used);
                    availableRawMaterials.put(rmId, remaining);
                }
            }
        }

        return suggestion;
    }

    private BigDecimal calculateMaxProductionQuantity(Product product, Map<Long, BigDecimal> availableRawMaterials) {
        BigDecimal maxQuantity = null;

        for (ProductRawMaterial prm : product.getRawMaterials()) {
            Long rmId = prm.getRawMaterial().getId();
            BigDecimal available = availableRawMaterials.getOrDefault(rmId, BigDecimal.ZERO);
            BigDecimal required = prm.getQuantityRequired();

            if (required.compareTo(BigDecimal.ZERO) == 0) {
                continue; // Avoid division by zero
            }

            // Calculate how many units can be produced with this raw material
            BigDecimal possibleQuantity = available.divide(required, 0, RoundingMode.DOWN);

            if (maxQuantity == null || possibleQuantity.compareTo(maxQuantity) < 0) {
                maxQuantity = possibleQuantity;
            }
        }

        return maxQuantity != null ? maxQuantity : BigDecimal.ZERO;
    }
}
