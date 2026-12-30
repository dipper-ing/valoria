package com.valoria.backend.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "personaje")
public class Personaje {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usuario_id", unique = true, nullable = false)
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "clase_personaje_id", nullable = false)
    private ClasePersonaje clase;

    @Column(nullable = false)
    private String nombre;

    private int nivel = 1;

    private int xpActual;

    private int oro;

    private int rachaGeneralDias;

    private int pocionesDisponibles;

    private LocalDate ultimaActividadFecha;

    // Bloqueo optimista: si dos peticiones modifican el mismo personaje a la vez, la segunda falla
    @Version
    private long version;

    protected Personaje() {
    }

    public Personaje(Usuario usuario, ClasePersonaje clase, String nombre) {
        this.usuario = usuario;
        this.clase = clase;
        this.nombre = nombre;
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

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public int getXpActual() {
        return xpActual;
    }

    public void setXpActual(int xpActual) {
        this.xpActual = xpActual;
    }

    public int getOro() {
        return oro;
    }

    public void setOro(int oro) {
        this.oro = oro;
    }

    public int getRachaGeneralDias() {
        return rachaGeneralDias;
    }

    public void setRachaGeneralDias(int rachaGeneralDias) {
        this.rachaGeneralDias = rachaGeneralDias;
    }

    public int getPocionesDisponibles() {
        return pocionesDisponibles;
    }

    public void setPocionesDisponibles(int pocionesDisponibles) {
        this.pocionesDisponibles = pocionesDisponibles;
    }

    public LocalDate getUltimaActividadFecha() {
        return ultimaActividadFecha;
    }

    public void setUltimaActividadFecha(LocalDate ultimaActividadFecha) {
        this.ultimaActividadFecha = ultimaActividadFecha;
    }
}
