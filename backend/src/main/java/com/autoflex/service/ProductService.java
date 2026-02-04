package com.autoflex.service;

import com.autoflex.dto.ProductDTO;
import com.autoflex.dto.ProductRawMaterialDTO;
import com.autoflex.model.Product;
import com.autoflex.model.ProductRawMaterial;
import com.autoflex.model.RawMaterial;
import com.autoflex.repository.ProductRepository;
import com.autoflex.repository.RawMaterialRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class ProductService {

    @Inject
    ProductRepository productRepository;

    @Inject
    RawMaterialRepository rawMaterialRepository;

    public List<ProductDTO> findAll() {
        return productRepository.listAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public ProductDTO findById(Long id) {
        Product product = productRepository.findById(id);
        if (product == null) {
            throw new NotFoundException("Product not found with id: " + id);
        }
        return convertToDTO(product);
    }

    @Transactional
    public ProductDTO create(ProductDTO productDTO) {
        Product product = new Product();
        product.setName(productDTO.getName());
        product.setValue(productDTO.getValue());
        
        productRepository.persist(product);
        
        // Add raw materials if provided
        if (productDTO.getRawMaterials() != null && !productDTO.getRawMaterials().isEmpty()) {
            for (ProductRawMaterialDTO rmDTO : productDTO.getRawMaterials()) {
                addRawMaterialToProduct(product, rmDTO);
            }
        }
        
        return convertToDTO(product);
    }

    @Transactional
    public ProductDTO update(Long id, ProductDTO productDTO) {
        Product product = productRepository.findById(id);
        if (product == null) {
            throw new NotFoundException("Product not found with id: " + id);
        }

        product.setName(productDTO.getName());
        product.setValue(productDTO.getValue());

        // Update raw materials
        product.getRawMaterials().clear();
        if (productDTO.getRawMaterials() != null) {
            for (ProductRawMaterialDTO rmDTO : productDTO.getRawMaterials()) {
                addRawMaterialToProduct(product, rmDTO);
            }
        }

        return convertToDTO(product);
    }

    @Transactional
    public void delete(Long id) {
        Product product = productRepository.findById(id);
        if (product == null) {
            throw new NotFoundException("Product not found with id: " + id);
        }
        productRepository.delete(product);
    }

    @Transactional
    public ProductDTO addRawMaterialToProduct(Long productId, ProductRawMaterialDTO rawMaterialDTO) {
        Product product = productRepository.findById(productId);
        if (product == null) {
            throw new NotFoundException("Product not found with id: " + productId);
        }

        addRawMaterialToProduct(product, rawMaterialDTO);
        return convertToDTO(product);
    }

    @Transactional
    public ProductDTO removeRawMaterialFromProduct(Long productId, Long rawMaterialAssociationId) {
        Product product = productRepository.findById(productId);
        if (product == null) {
            throw new NotFoundException("Product not found with id: " + productId);
        }

        product.getRawMaterials().removeIf(prm -> prm.getId().equals(rawMaterialAssociationId));
        return convertToDTO(product);
    }

    private void addRawMaterialToProduct(Product product, ProductRawMaterialDTO rmDTO) {
        RawMaterial rawMaterial = rawMaterialRepository.findById(rmDTO.getRawMaterialId());
        if (rawMaterial == null) {
            throw new NotFoundException("Raw material not found with id: " + rmDTO.getRawMaterialId());
        }

        ProductRawMaterial productRawMaterial = new ProductRawMaterial();
        productRawMaterial.setRawMaterial(rawMaterial);
        productRawMaterial.setQuantityRequired(rmDTO.getQuantityRequired());
        product.addRawMaterial(productRawMaterial);
    }

    private ProductDTO convertToDTO(Product product) {
        ProductDTO dto = new ProductDTO();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setValue(product.getValue());

        List<ProductRawMaterialDTO> rawMaterialDTOs = product.getRawMaterials().stream()
                .map(prm -> new ProductRawMaterialDTO(
                        prm.getId(),
                        prm.getRawMaterial().getId(),
                        prm.getRawMaterial().getName(),
                        prm.getQuantityRequired()
                ))
                .collect(Collectors.toList());

        dto.setRawMaterials(rawMaterialDTOs);
        return dto;
    }
}
