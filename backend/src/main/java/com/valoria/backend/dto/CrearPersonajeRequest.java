package com.valoria.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CrearPersonajeRequest(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 30, message = "El nombre debe tener maximo 30 caracteres")
        String nombre,

        @NotNull(message = "La clase es obligatoria")
        Long claseId
) {
}
