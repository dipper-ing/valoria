package com.valoria.backend.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "mision")
public class Mision {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "personaje_id", nullable = false)
    private Personaje personaje;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "clase_personaje_id", nullable = false)
    private ClasePersonaje clase;

    @Column(nullable = false)
    private String nombre;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Frecuencia frecuencia;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoMision estado = EstadoMision.ACTIVA;

    private int rachaDias;

    private LocalDate ultimaCompletadaFecha;

    private int xpRecompensa;

    private int oroRecompensa;

    private String googleEventId;

    @Version
    private long version;

    protected Mision() {
    }

    public Mision(Personaje personaje, ClasePersonaje clase, String nombre, Frecuencia frecuencia) {
        this.personaje = personaje;
        this.clase = clase;
        this.nombre = nombre;
        this.frecuencia = frecuencia;
        this.xpRecompensa = frecuencia.getXp();
        this.oroRecompensa = frecuencia.getOro();
    }

    public Long getId() {
        return id;
    }

    public ClasePersonaje getClase() {
        return clase;
    }

    public String getNombre() {
        return nombre;
    }

    public Frecuencia getFrecuencia() {
        return frecuencia;
    }

    public EstadoMision getEstado() {
        return estado;
    }

    public void setEstado(EstadoMision estado) {
        this.estado = estado;
    }

    public int getRachaDias() {
        return rachaDias;
    }

    public void setRachaDias(int rachaDias) {
        this.rachaDias = rachaDias;
    }

    public LocalDate getUltimaCompletadaFecha() {
        return ultimaCompletadaFecha;
    }

    public void setUltimaCompletadaFecha(LocalDate ultimaCompletadaFecha) {
        this.ultimaCompletadaFecha = ultimaCompletadaFecha;
    }

    public int getXpRecompensa() {
        return xpRecompensa;
    }

    public int getOroRecompensa() {
        return oroRecompensa;
    }
}
