package com.valoria.backend.repository;

import com.valoria.backend.model.Personaje;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PersonajeRepository extends JpaRepository<Personaje, Long> {

    Optional<Personaje> findByUsuarioCorreo(String correo);

    boolean existsByUsuarioCorreo(String correo);
}
