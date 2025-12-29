package com.accenture.franchise.infrastructure.persistence.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

/**
 * Entidad de persistencia para Franquicia.
 * Documento raíz en MongoDB que contiene sucursales y productos embebidos.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "franchises")
public class FranchiseEntity {
    
    @Id
    private String id;
    private String name;
    
    @Builder.Default
    private List<BranchEntity> branches = new ArrayList<>();
}
