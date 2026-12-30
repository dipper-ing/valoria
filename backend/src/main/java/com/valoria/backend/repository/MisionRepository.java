package com.valoria.backend.repository;

import com.valoria.backend.model.Mision;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MisionRepository extends JpaRepository<Mision, Long> {

    // EntityGraph trae la clase en la misma consulta y evita el problema N+1
    @EntityGraph(attributePaths = "clase")
    List<Mision> findByPersonajeIdOrderById(Long personajeId);

    Optional<Mision> findByIdAndPersonajeId(Long id, Long personajeId);
}
