package com.valoria.backend.repository;

import com.valoria.backend.model.Nivel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface NivelRepository extends JpaRepository<Nivel, Long> {

    Optional<Nivel> findByNumero(int numero);
}
