package com.autoflex.service;

import com.autoflex.dto.ProductionSuggestionDTO;
import com.autoflex.model.Product;
import com.autoflex.model.ProductRawMaterial;
import com.autoflex.model.RawMaterial;
import com.autoflex.repository.ProductRepository;
import com.autoflex.repository.RawMaterialRepository;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@QuarkusTest
public class ProductionServiceTest {

    @Inject
    ProductionService productionService;

    @Inject
    ProductRepository productRepository;

    @Inject
    RawMaterialRepository rawMaterialRepository;

    @BeforeEach
    @Transactional
    public void setup() {
        // Clean database
        productRepository.deleteAll();
        rawMaterialRepository.deleteAll();
    }

    @Test
    @Transactional
    public void testProductionSuggestionWithSufficientStock() {
        // Create raw materials
        RawMaterial rm1 = new RawMaterial();
        rm1.setName("Steel");
        rm1.setStockQuantity(new BigDecimal("1000"));
        rawMaterialRepository.persist(rm1);

        RawMaterial rm2 = new RawMaterial();
        rm2.setName("Plastic");
        rm2.setStockQuantity(new BigDecimal("500"));
        rawMaterialRepository.persist(rm2);

        // Create product
        Product product = new Product();
        product.setName("Widget");
        product.setValue(new BigDecimal("100.00"));
        productRepository.persist(product);

        // Associate raw materials
        ProductRawMaterial prm1 = new ProductRawMaterial();
        prm1.setRawMaterial(rm1);
        prm1.setQuantityRequired(new BigDecimal("10"));
        product.addRawMaterial(prm1);

        ProductRawMaterial prm2 = new ProductRawMaterial();
        prm2.setRawMaterial(rm2);
        prm2.setQuantityRequired(new BigDecimal("5"));
        product.addRawMaterial(prm2);

        // Calculate suggestion
        ProductionSuggestionDTO suggestion = productionService.calculateProductionSuggestion();

        assertNotNull(suggestion);
        assertEquals(1, suggestion.getSuggestedProduction().size());
        
        // Should be able to produce 100 units (limited by Steel: 1000/10 = 100)
        assertEquals(new BigDecimal("100"), suggestion.getSuggestedProduction().get(0).getQuantity());
        assertEquals(new BigDecimal("10000.00"), suggestion.getTotalValue());
    }

    @Test
    @Transactional
    public void testProductionSuggestionWithLimitedStock() {
        RawMaterial rm1 = new RawMaterial();
        rm1.setName("Wood");
        rm1.setStockQuantity(new BigDecimal("50"));
        rawMaterialRepository.persist(rm1);

        Product product = new Product();
        product.setName("Chair");
        product.setValue(new BigDecimal("75.00"));
        productRepository.persist(product);

        ProductRawMaterial prm1 = new ProductRawMaterial();
        prm1.setRawMaterial(rm1);
        prm1.setQuantityRequired(new BigDecimal("10"));
        product.addRawMaterial(prm1);

        ProductionSuggestionDTO suggestion = productionService.calculateProductionSuggestion();

        assertEquals(1, suggestion.getSuggestedProduction().size());
        // Should be able to produce only 5 units (50/10 = 5)
        assertEquals(new BigDecimal("5"), suggestion.getSuggestedProduction().get(0).getQuantity());
        assertEquals(new BigDecimal("375.00"), suggestion.getTotalValue());
    }

    @Test
    @Transactional
    public void testProductionSuggestionPrioritizesByValue() {
        // Create raw material shared by two products
        RawMaterial rm1 = new RawMaterial();
        rm1.setName("Gold");
        rm1.setStockQuantity(new BigDecimal("100"));
        rawMaterialRepository.persist(rm1);

        // High value product
        Product expensiveProduct = new Product();
        expensiveProduct.setName("Jewelry");
        expensiveProduct.setValue(new BigDecimal("500.00"));
        productRepository.persist(expensiveProduct);

        ProductRawMaterial prm1 = new ProductRawMaterial();
        prm1.setRawMaterial(rm1);
        prm1.setQuantityRequired(new BigDecimal("10"));
        expensiveProduct.addRawMaterial(prm1);

        // Low value product
        Product cheapProduct = new Product();
        cheapProduct.setName("Coin");
        cheapProduct.setValue(new BigDecimal("50.00"));
        productRepository.persist(cheapProduct);

        ProductRawMaterial prm2 = new ProductRawMaterial();
        prm2.setRawMaterial(rm1);
        prm2.setQuantityRequired(new BigDecimal("5"));
        cheapProduct.addRawMaterial(prm2);

        ProductionSuggestionDTO suggestion = productionService.calculateProductionSuggestion();

        // Should prioritize expensive product
        assertEquals(1, suggestion.getSuggestedProduction().size());
        assertEquals("Jewelry", suggestion.getSuggestedProduction().get(0).getProductName());
        assertEquals(new BigDecimal("10"), suggestion.getSuggestedProduction().get(0).getQuantity());
    }
}
