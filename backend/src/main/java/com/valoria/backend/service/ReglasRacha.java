package com.valoria.backend.service;

import com.valoria.backend.model.Frecuencia;

import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.TemporalAdjusters;

// Logica de fechas sin base de datos ni Spring, para poder probarla con cualquier "hoy"
public final class ReglasRacha {

    static final int HORAS_RIESGO_DIARIA = 6;
    static final int HORAS_RIESGO_SEMANAL = 24;

    private ReglasRacha() {
    }

    public static boolean completadaEnCiclo(Frecuencia frecuencia, LocalDate ultima, LocalDate hoy) {
        if (ultima == null) {
            return false;
        }
        return switch (frecuencia) {
            case UNICA -> true;
            case DIARIA -> ultima.equals(hoy);
            case SEMANAL -> lunes(ultima).equals(lunes(hoy));
        };
    }

    // Racha al completar: sube si el ciclo anterior se cumplio; si no, vuelve a empezar en 1
    public static int siguienteRacha(Frecuencia frecuencia, LocalDate ultima, LocalDate hoy, int racha) {
        return completadaEnCicloAnterior(frecuencia, ultima, hoy) ? racha + 1 : 1;
    }

    // Racha que se muestra hoy: se calcula al leer, sin necesidad de una tarea programada
    public static int rachaVigente(Frecuencia frecuencia, LocalDate ultima, LocalDate hoy, int racha) {
        boolean viva = completadaEnCiclo(frecuencia, ultima, hoy)
                || completadaEnCicloAnterior(frecuencia, ultima, hoy);
        return viva ? racha : 0;
    }

    // En riesgo: la racha sigue viva, falta cumplir este ciclo y quedan pocas horas
    public static boolean enRiesgo(Frecuencia frecuencia, LocalDate ultima, LocalDateTime ahora) {
        LocalDate hoy = ahora.toLocalDate();
        if (!completadaEnCicloAnterior(frecuencia, ultima, hoy)) {
            return false;
        }
        LocalDate finDelCiclo = frecuencia == Frecuencia.DIARIA ? hoy.plusDays(1) : lunes(hoy).plusWeeks(1);
        int umbral = frecuencia == Frecuencia.DIARIA ? HORAS_RIESGO_DIARIA : HORAS_RIESGO_SEMANAL;
        return Duration.between(ahora, finDelCiclo.atStartOfDay()).compareTo(Duration.ofHours(umbral)) <= 0;
    }

    private static boolean completadaEnCicloAnterior(Frecuencia frecuencia, LocalDate ultima, LocalDate hoy) {
        if (ultima == null) {
            return false;
        }
        return switch (frecuencia) {
            case UNICA -> false;
            case DIARIA -> ultima.equals(hoy.minusDays(1));
            case SEMANAL -> lunes(ultima).equals(lunes(hoy).minusWeeks(1));
        };
    }

    private static LocalDate lunes(LocalDate fecha) {
        return fecha.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
    }
}
