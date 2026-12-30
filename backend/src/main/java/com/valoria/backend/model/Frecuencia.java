package com.valoria.backend.model;

// La recompensa vive aqui: el backend la decide, el cliente nunca la envia
public enum Frecuencia {
    UNICA(50, 20),
    DIARIA(25, 10),
    SEMANAL(100, 40);

    private final int xp;
    private final int oro;

    Frecuencia(int xp, int oro) {
        this.xp = xp;
        this.oro = oro;
    }

    public int getXp() {
        return xp;
    }

    public int getOro() {
        return oro;
    }
}
