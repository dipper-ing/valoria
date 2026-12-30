package com.valoria.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "nivel")
public class Nivel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nivel", unique = true, nullable = false)
    private int numero;

    private String nombreRango;

    @Column(nullable = false)
    private int xpRequerido;

    protected Nivel() {
    }

    public Nivel(int numero, String nombreRango, int xpRequerido) {
        this.numero = numero;
        this.nombreRango = nombreRango;
        this.xpRequerido = xpRequerido;
    }

    public int getNumero() {
        return numero;
    }

    public String getNombreRango() {
        return nombreRango;
    }

    public int getXpRequerido() {
        return xpRequerido;
    }
}
