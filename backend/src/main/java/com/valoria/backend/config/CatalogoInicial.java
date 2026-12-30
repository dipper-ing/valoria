package com.valoria.backend.config;

import com.valoria.backend.model.ClasePersonaje;
import com.valoria.backend.model.Nivel;
import com.valoria.backend.repository.ClasePersonajeRepository;
import com.valoria.backend.repository.NivelRepository;
import com.valoria.backend.service.CurvaExperiencia;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

// Carga los catalogos al arrancar. Solo inserta lo que falte, asi que se puede correr muchas veces.
@Component
public class CatalogoInicial implements ApplicationRunner {

    private final ClasePersonajeRepository claseRepository;
    private final NivelRepository nivelRepository;

    public CatalogoInicial(ClasePersonajeRepository claseRepository, NivelRepository nivelRepository) {
        this.claseRepository = claseRepository;
        this.nivelRepository = nivelRepository;
    }

    @Override
    public void run(ApplicationArguments args) {
        crearClase("Guerrero", "Habitos fisicos");
        crearClase("Mago", "Habitos de estudio");
        crearClase("Clérigo", "Habitos de bienestar");
        crearClase("Pícaro", "Habitos rapidos");

        for (int numero = 1; numero <= CurvaExperiencia.NIVEL_MAXIMO; numero++) {
            if (nivelRepository.findByNumero(numero).isEmpty()) {
                nivelRepository.save(new Nivel(numero, rango(numero), CurvaExperiencia.xpRequerido(numero)));
            }
        }
    }

    private void crearClase(String nombre, String descripcion) {
        if (!claseRepository.existsByNombre(nombre)) {
            claseRepository.save(new ClasePersonaje(nombre, descripcion));
        }
    }

    private String rango(int nivel) {
        if (nivel < 5) {
            return "Aprendiz";
        }
        if (nivel < 10) {
            return "Aventurero";
        }
        if (nivel < 20) {
            return "Veterano";
        }
        return nivel < 35 ? "Campeon" : "Leyenda";
    }
}
