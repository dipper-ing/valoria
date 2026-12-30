package com.valoria.backend.controller;

import com.valoria.backend.dto.CrearPersonajeRequest;
import com.valoria.backend.dto.PersonajeResponse;
import com.valoria.backend.service.PersonajeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/personajes")
public class PersonajeController {

    private final PersonajeService personajeService;

    public PersonajeController(PersonajeService personajeService) {
        this.personajeService = personajeService;
    }

    // El usuario sale del token (Authentication), nunca del body
    @PostMapping
    public ResponseEntity<PersonajeResponse> crear(Authentication auth,
                                                   @Valid @RequestBody CrearPersonajeRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(personajeService.crear(auth.getName(), request));
    }

    @GetMapping("/me")
    public PersonajeResponse miPersonaje(Authentication auth) {
        return personajeService.obtenerMio(auth.getName());
    }
}
