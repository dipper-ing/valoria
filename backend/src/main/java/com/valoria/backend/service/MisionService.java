package com.valoria.backend.service;

import com.valoria.backend.dto.CrearMisionRequest;
import com.valoria.backend.dto.ListaMisionesResponse;
import com.valoria.backend.dto.MisionResponse;
import com.valoria.backend.model.ClasePersonaje;
import com.valoria.backend.model.EstadoMision;
import com.valoria.backend.model.Mision;
import com.valoria.backend.model.Personaje;
import com.valoria.backend.repository.MisionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class MisionService {

    private final MisionRepository misionRepository;
    private final PersonajeService personajeService;
    private final Clock reloj;

    public MisionService(MisionRepository misionRepository, PersonajeService personajeService, Clock reloj) {
        this.misionRepository = misionRepository;
        this.personajeService = personajeService;
        this.reloj = reloj;
    }

    public MisionResponse crear(String correo, CrearMisionRequest request) {
        Personaje personaje = personajeService.buscarPorCorreo(correo);
        ClasePersonaje clase = personajeService.buscarClase(request.claseId());

        Mision mision = new Mision(personaje, clase, request.nombre().trim(), request.frecuencia());
        return MisionResponse.desde(misionRepository.save(mision), false);
    }

    @Transactional(readOnly = true)
    public ListaMisionesResponse listar(String correo) {
        Personaje personaje = personajeService.buscarPorCorreo(correo);
        LocalDate hoy = LocalDate.now(reloj);

        List<MisionResponse> pendientes = new ArrayList<>();
        List<MisionResponse> completadas = new ArrayList<>();

        for (Mision mision : misionRepository.findByPersonajeIdOrderById(personaje.getId())) {
            // Una mision unica ya cumplida solo se muestra el dia en que se completo
            if (mision.getEstado() == EstadoMision.COMPLETADA && !hoy.equals(mision.getUltimaCompletadaFecha())) {
                continue;
            }
            boolean completada = ReglasRacha.completadaEnCiclo(
                    mision.getFrecuencia(), mision.getUltimaCompletadaFecha(), hoy);
            (completada ? completadas : pendientes).add(MisionResponse.desde(mision, completada));
        }
        return new ListaMisionesResponse(pendientes, completadas);
    }
}
