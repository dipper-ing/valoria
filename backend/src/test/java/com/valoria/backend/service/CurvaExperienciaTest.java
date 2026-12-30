package com.valoria.backend.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CurvaExperienciaTest {

    @Test
    void sigueLaCurvaDefinidaEnLosRequisitos() {
        assertEquals(0, CurvaExperiencia.xpRequerido(1));
        assertEquals(283, CurvaExperiencia.xpRequerido(2));
        assertEquals(1118, CurvaExperiencia.xpRequerido(5));
        assertEquals(3162, CurvaExperiencia.xpRequerido(10));
    }
}
