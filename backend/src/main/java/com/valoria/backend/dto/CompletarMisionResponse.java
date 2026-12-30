package com.valoria.backend.dto;

public record CompletarMisionResponse(
        int xpGanado,
        int oroGanado,
        int rachaActual,
        int rachaGeneral,
        int nivel,
        int xpActual,
        boolean subioDeNivel
) {
}
