package com.valoria.backend.dto;

public record PersonajeResponse(
        Long id,
        String nombre,
        ClaseResponse clase,
        int nivel,
        String rango,
        int xpActual,
        int xpNivelActual,
        Integer xpSiguienteNivel,
        int oro,
        int rachaGeneralDias,
        boolean rachaEnRiesgo,
        int pocionesDisponibles
) {
}
