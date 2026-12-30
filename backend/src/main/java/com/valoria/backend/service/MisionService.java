package com.valoria.backend.service;

import com.valoria.backend.dto.CompletarMisionResponse;
import com.valoria.backend.dto.CrearMisionRequest;
import com.valoria.backend.dto.ListaMisionesResponse;
import com.valoria.backend.dto.MisionResponse;
import com.valoria.backend.exception.RecursoNoEncontradoException;
import com.valoria.backend.exception.ReglaNegocioException;
import com.valoria.backend.model.ClasePersonaje;
import com.valoria.backend.model.EstadoMision;
import com.valoria.backend.model.Frecuencia;
import com.valoria.backend.model.Mision;
import com.valoria.backend.model.Personaje;
import com.valoria.backend.repository.MisionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;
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
        return MisionResponse.desde(misionRepository.save(mision), false, 0, false);
    }

    @Transactional(readOnly = true)
    public ListaMisionesResponse listar(String correo) {
        Personaje personaje = personajeService.buscarPorCorreo(correo);
        LocalDateTime ahora = LocalDateTime.now(reloj);
        LocalDate hoy = ahora.toLocalDate();

        List<MisionResponse> pendientes = new ArrayList<>();
        List<MisionResponse> completadas = new ArrayList<>();

        for (Mision mision : misionRepository.findByPersonajeIdOrderById(personaje.getId())) {
            // Una mision unica ya cumplida solo se muestra el dia en que se completo
            if (mision.getEstado() == EstadoMision.COMPLETADA && !hoy.equals(mision.getUltimaCompletadaFecha())) {
                continue;
            }
            boolean completada = ReglasRacha.completadaEnCiclo(
                    mision.getFrecuencia(), mision.getUltimaCompletadaFecha(), hoy);
            (completada ? completadas : pendientes).add(aRespuesta(mision, completada, ahora));
        }
        return new ListaMisionesResponse(pendientes, completadas);
    }

    public CompletarMisionResponse completar(String correo, Long misionId) {
        Personaje personaje = personajeService.buscarPorCorreo(correo);
        // Se busca por id Y por dueno: nadie puede completar la mision de otra persona
        Mision mision = misionRepository.findByIdAndPersonajeId(misionId, personaje.getId())
                .orElseThrow(() -> new RecursoNoEncontradoException("La mision no existe"));

        LocalDate hoy = LocalDate.now(reloj);
        if (ReglasRacha.completadaEnCiclo(mision.getFrecuencia(), mision.getUltimaCompletadaFecha(), hoy)) {
            throw new ReglaNegocioException("La mision ya fue completada en este ciclo");
        }

        mision.setRachaDias(ReglasRacha.siguienteRacha(
                mision.getFrecuencia(), mision.getUltimaCompletadaFecha(), hoy, mision.getRachaDias()));
        mision.setUltimaCompletadaFecha(hoy);
        if (mision.getFrecuencia() == Frecuencia.UNICA) {
            mision.setEstado(EstadoMision.COMPLETADA);
        }

        personajeService.registrarActividad(personaje, hoy);
        boolean subio = personajeService.sumarRecompensa(
                personaje, mision.getXpRecompensa(), mision.getOroRecompensa());

        // No hace falta save(): al terminar la transaccion, JPA guarda lo que cambio
        return new CompletarMisionResponse(
                mision.getXpRecompensa(),
                mision.getOroRecompensa(),
                mision.getRachaDias(),
                personaje.getRachaGeneralDias(),
                personaje.getNivel(),
                personaje.getXpActual(),
                subio);
    }

    private MisionResponse aRespuesta(Mision mision, boolean completada, LocalDateTime ahora) {
        return MisionResponse.desde(
                mision,
                completada,
                ReglasRacha.rachaVigente(mision.getFrecuencia(), mision.getUltimaCompletadaFecha(),
                        ahora.toLocalDate(), mision.getRachaDias()),
                ReglasRacha.enRiesgo(mision.getFrecuencia(), mision.getUltimaCompletadaFecha(), ahora));
    }
}
