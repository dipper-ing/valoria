package com.valoria.backend.dto;

import com.valoria.backend.model.Frecuencia;
import com.valoria.backend.model.Mision;

public record MisionResponse(
        Long id,
        String nombre,
        Frecuencia frecuencia,
        ClaseResponse clase,
        boolean completada,
        int xpRecompensa,
        int oroRecompensa,
        int rachaDias,
        boolean rachaEnRiesgo
) {

    public static MisionResponse desde(Mision mision, boolean completada, int rachaVigente, boolean enRiesgo) {
        return new MisionResponse(
                mision.getId(),
                mision.getNombre(),
                mision.getFrecuencia(),
                ClaseResponse.desde(mision.getClase()),
                completada,
                mision.getXpRecompensa(),
                mision.getOroRecompensa(),
                rachaVigente,
                enRiesgo);
    }
}
