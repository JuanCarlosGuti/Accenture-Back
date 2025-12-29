package com.accenture.franchise.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Entidad de dominio que representa una Franquicia.
 * Una franquicia se compone por un nombre y una lista de sucursales.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Franchise {
    
    private String id;
    private String name;
    
    @Builder.Default
    private List<Branch> branches = new ArrayList<>();
    
    public void addBranch(Branch branch) {
        if (this.branches == null) {
            this.branches = new ArrayList<>();
        }
        this.branches.add(branch);
    }
    
    public Optional<Branch> findBranchById(String branchId) {
        if (this.branches == null) {
            return Optional.empty();
        }
        return this.branches.stream()
                .filter(b -> b.getId().equals(branchId))
                .findFirst();
    }
    
    public void updateName(String newName) {
        this.name = newName;
    }
}
