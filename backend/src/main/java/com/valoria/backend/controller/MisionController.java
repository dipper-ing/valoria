package com.valoria.backend.controller;

import com.valoria.backend.dto.CompletarMisionResponse;
import com.valoria.backend.dto.CrearMisionRequest;
import com.valoria.backend.dto.ListaMisionesResponse;
import com.valoria.backend.dto.MisionResponse;
import com.valoria.backend.service.MisionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/misiones")
public class MisionController {

    private final MisionService misionService;

    public MisionController(MisionService misionService) {
        this.misionService = misionService;
    }

    @PostMapping
    public ResponseEntity<MisionResponse> crear(Authentication auth,
                                                @Valid @RequestBody CrearMisionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(misionService.crear(auth.getName(), request));
    }

    @GetMapping
    public ListaMisionesResponse listar(Authentication auth) {
        return misionService.listar(auth.getName());
    }

    @PostMapping("/{id}/completar")
    public CompletarMisionResponse completar(Authentication auth, @PathVariable Long id) {
        return misionService.completar(auth.getName(), id);
    }
}
