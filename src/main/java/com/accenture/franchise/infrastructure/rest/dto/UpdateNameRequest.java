package com.accenture.franchise.infrastructure.rest.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para actualizar un nombre (franquicia, sucursal o producto).
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateNameRequest {
    
    @NotBlank(message = "El nuevo nombre es requerido")
    private String name;
}
