package com.valoria.backend.service;

import com.valoria.backend.model.Frecuencia;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ReglasRachaTest {

    // miercoles 30 de diciembre de 2026
    private final LocalDate hoy = LocalDate.of(2026, 12, 30);

    @Test
    void laRachaDiariaSubeSiAyerSeCumplio() {
        assertEquals(5, ReglasRacha.siguienteRacha(Frecuencia.DIARIA, hoy.minusDays(1), hoy, 4));
    }

    @Test
    void laRachaDiariaSeReiniciaSiSeSaltoUnDia() {
        assertEquals(1, ReglasRacha.siguienteRacha(Frecuencia.DIARIA, hoy.minusDays(2), hoy, 4));
        assertEquals(0, ReglasRacha.rachaVigente(Frecuencia.DIARIA, hoy.minusDays(2), hoy, 4));
    }

    @Test
    void laSemanaVaDeLunesADomingoAunqueCambieElAno() {
        LocalDate lunes = LocalDate.of(2026, 12, 28);
        LocalDate domingoSiguiente = LocalDate.of(2027, 1, 3);
        assertTrue(ReglasRacha.completadaEnCiclo(Frecuencia.SEMANAL, lunes, domingoSiguiente));
        assertEquals(3, ReglasRacha.siguienteRacha(Frecuencia.SEMANAL, lunes, domingoSiguiente.plusDays(1), 2));
    }

    @Test
    void unaMisionUnicaNoSePuedeRepetir() {
        assertTrue(ReglasRacha.completadaEnCiclo(Frecuencia.UNICA, hoy.minusYears(1), hoy));
        assertEquals(1, ReglasRacha.rachaVigente(Frecuencia.UNICA, hoy.minusYears(1), hoy, 1));
    }

    @Test
    void avisaRiesgoSoloEnLasUltimasHorasDelDia() {
        LocalDate ayer = hoy.minusDays(1);
        assertFalse(ReglasRacha.enRiesgo(Frecuencia.DIARIA, ayer, LocalDateTime.of(2026, 12, 30, 10, 0)));
        assertTrue(ReglasRacha.enRiesgo(Frecuencia.DIARIA, ayer, LocalDateTime.of(2026, 12, 30, 20, 0)));
        assertFalse(ReglasRacha.enRiesgo(Frecuencia.DIARIA, hoy, LocalDateTime.of(2026, 12, 30, 20, 0)));
    }
}
