package com.valoria.backend.service;

import com.valoria.backend.model.Frecuencia;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;

// Logica de fechas sin base de datos ni Spring, para poder probarla con cualquier "hoy"
public final class ReglasRacha {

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

    private static LocalDate lunes(LocalDate fecha) {
        return fecha.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
    }
}
