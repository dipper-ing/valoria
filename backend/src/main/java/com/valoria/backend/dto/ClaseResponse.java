package com.valoria.backend.dto;

import com.valoria.backend.model.ClasePersonaje;

public record ClaseResponse(Long id, String nombre, String descripcion) {

    public static ClaseResponse desde(ClasePersonaje clase) {
        return new ClaseResponse(clase.getId(), clase.getNombre(), clase.getDescripcion());
    }
}
