package com.valoria.backend.service;

public final class CurvaExperiencia {

    public static final int NIVEL_MAXIMO = 50;

    private CurvaExperiencia() {
    }

    // XP total acumulado que hace falta para llegar a un nivel: round(100 * nivel^1.5)
    public static int xpRequerido(int nivel) {
        return nivel <= 1 ? 0 : (int) Math.round(100 * Math.pow(nivel, 1.5));
    }
}
