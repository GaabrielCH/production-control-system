package com.autoflex.service;

import com.autoflex.dto.RawMaterialDTO;
import com.autoflex.model.RawMaterial;
import com.autoflex.repository.RawMaterialRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class RawMaterialService {

    @Inject
    RawMaterialRepository rawMaterialRepository;

    public List<RawMaterialDTO> findAll() {
        return rawMaterialRepository.listAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public RawMaterialDTO findById(Long id) {
        RawMaterial rawMaterial = rawMaterialRepository.findById(id);
        if (rawMaterial == null) {
            throw new NotFoundException("Raw material not found with id: " + id);
        }
        return convertToDTO(rawMaterial);
    }

    @Transactional
    public RawMaterialDTO create(RawMaterialDTO rawMaterialDTO) {
        RawMaterial rawMaterial = new RawMaterial();
        rawMaterial.setName(rawMaterialDTO.getName());
        rawMaterial.setStockQuantity(rawMaterialDTO.getStockQuantity());
        
        rawMaterialRepository.persist(rawMaterial);
        return convertToDTO(rawMaterial);
    }

    @Transactional
    public RawMaterialDTO update(Long id, RawMaterialDTO rawMaterialDTO) {
        RawMaterial rawMaterial = rawMaterialRepository.findById(id);
        if (rawMaterial == null) {
            throw new NotFoundException("Raw material not found with id: " + id);
        }

        rawMaterial.setName(rawMaterialDTO.getName());
        rawMaterial.setStockQuantity(rawMaterialDTO.getStockQuantity());

        return convertToDTO(rawMaterial);
    }

    @Transactional
    public void delete(Long id) {
        RawMaterial rawMaterial = rawMaterialRepository.findById(id);
        if (rawMaterial == null) {
            throw new NotFoundException("Raw material not found with id: " + id);
        }
        rawMaterialRepository.delete(rawMaterial);
    }

    private RawMaterialDTO convertToDTO(RawMaterial rawMaterial) {
        return new RawMaterialDTO(
                rawMaterial.getId(),
                rawMaterial.getName(),
                rawMaterial.getStockQuantity()
        );
    }
}
