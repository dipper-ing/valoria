package com.valoria.backend.controller;

import com.valoria.backend.dto.ClaseResponse;
import com.valoria.backend.service.PersonajeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/clases")
public class ClaseController {

    private final PersonajeService personajeService;

    public ClaseController(PersonajeService personajeService) {
        this.personajeService = personajeService;
    }

    @GetMapping
    public List<ClaseResponse> listar() {
        return personajeService.listarClases();
    }
}
