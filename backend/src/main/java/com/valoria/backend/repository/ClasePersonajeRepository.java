package com.valoria.backend.repository;

import com.valoria.backend.model.ClasePersonaje;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClasePersonajeRepository extends JpaRepository<ClasePersonaje, Long> {

    boolean existsByNombre(String nombre);
}
