package com.autoflex.repository;

import com.autoflex.model.RawMaterial;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class RawMaterialRepository implements PanacheRepository<RawMaterial> {

    public List<RawMaterial> findByNameContaining(String name) {
        return list("LOWER(name) LIKE LOWER(?1)", "%" + name + "%");
    }
}
