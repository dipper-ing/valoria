package com.valoria.backend.dto;

import com.valoria.backend.model.Frecuencia;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CrearMisionRequest(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 80, message = "El nombre debe tener maximo 80 caracteres")
        String nombre,

        @NotNull(message = "La frecuencia es obligatoria")
        Frecuencia frecuencia,

        @NotNull(message = "La categoria es obligatoria")
        Long claseId
) {
}
