package com.valoria.backend.service;

import com.valoria.backend.dto.ClaseResponse;
import com.valoria.backend.dto.CrearPersonajeRequest;
import com.valoria.backend.dto.PersonajeResponse;
import com.valoria.backend.exception.ConflictoException;
import com.valoria.backend.exception.RecursoNoEncontradoException;
import com.valoria.backend.model.ClasePersonaje;
import com.valoria.backend.model.Frecuencia;
import com.valoria.backend.model.Nivel;
import com.valoria.backend.model.Personaje;
import com.valoria.backend.model.Usuario;
import com.valoria.backend.repository.ClasePersonajeRepository;
import com.valoria.backend.repository.NivelRepository;
import com.valoria.backend.repository.PersonajeRepository;
import com.valoria.backend.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class PersonajeService {

    private final PersonajeRepository personajeRepository;
    private final UsuarioRepository usuarioRepository;
    private final ClasePersonajeRepository claseRepository;
    private final NivelRepository nivelRepository;
    private final Clock reloj;

    public PersonajeService(PersonajeRepository personajeRepository,
                            UsuarioRepository usuarioRepository,
                            ClasePersonajeRepository claseRepository,
                            NivelRepository nivelRepository,
                            Clock reloj) {
        this.personajeRepository = personajeRepository;
        this.usuarioRepository = usuarioRepository;
        this.claseRepository = claseRepository;
        this.nivelRepository = nivelRepository;
        this.reloj = reloj;
    }

    @Transactional(readOnly = true)
    public List<ClaseResponse> listarClases() {
        return claseRepository.findAll().stream().map(ClaseResponse::desde).toList();
    }

    public PersonajeResponse crear(String correo, CrearPersonajeRequest request) {
        if (personajeRepository.existsByUsuarioCorreo(correo)) {
            throw new ConflictoException("Ya tienes un personaje");
        }
        Usuario usuario = usuarioRepository.findByCorreo(correo)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado"));
        ClasePersonaje clase = buscarClase(request.claseId());

        Personaje personaje = new Personaje(usuario, clase, request.nombre().trim());
        return aRespuesta(personajeRepository.save(personaje));
    }

    @Transactional(readOnly = true)
    public PersonajeResponse obtenerMio(String correo) {
        return aRespuesta(buscarPorCorreo(correo));
    }

    public Personaje buscarPorCorreo(String correo) {
        return personajeRepository.findByUsuarioCorreo(correo)
                .orElseThrow(() -> new RecursoNoEncontradoException("Primero debes crear tu personaje"));
    }

    public ClasePersonaje buscarClase(Long claseId) {
        return claseRepository.findById(claseId)
                .orElseThrow(() -> new RecursoNoEncontradoException("La clase indicada no existe"));
    }

    // Suma XP y oro y sube los niveles que correspondan. Devuelve true si subio al menos uno
    public boolean sumarRecompensa(Personaje personaje, int xp, int oro) {
        personaje.setXpActual(personaje.getXpActual() + xp);
        personaje.setOro(personaje.getOro() + oro);

        int nivelAnterior = personaje.getNivel();
        while (true) {
            Nivel siguiente = nivelRepository.findByNumero(personaje.getNivel() + 1).orElse(null);
            if (siguiente == null || personaje.getXpActual() < siguiente.getXpRequerido()) {
                break;
            }
            personaje.setNivel(siguiente.getNumero());
        }
        return personaje.getNivel() > nivelAnterior;
    }

    // Racha general: cuenta dias seguidos con al menos una mision. Cada 7 dias regala una pocion
    public void registrarActividad(Personaje personaje, LocalDate hoy) {
        if (hoy.equals(personaje.getUltimaActividadFecha())) {
            return;
        }
        int racha = ReglasRacha.siguienteRacha(Frecuencia.DIARIA,
                personaje.getUltimaActividadFecha(), hoy, personaje.getRachaGeneralDias());
        personaje.setRachaGeneralDias(racha);
        personaje.setUltimaActividadFecha(hoy);
        if (racha % 7 == 0) {
            personaje.setPocionesDisponibles(personaje.getPocionesDisponibles() + 1);
        }
    }

    private PersonajeResponse aRespuesta(Personaje personaje) {
        Nivel actual = nivelRepository.findByNumero(personaje.getNivel()).orElseThrow();
        Integer xpSiguiente = nivelRepository.findByNumero(personaje.getNivel() + 1)
                .map(Nivel::getXpRequerido)
                .orElse(null);

        LocalDateTime ahora = LocalDateTime.now(reloj);
        int racha = ReglasRacha.rachaVigente(Frecuencia.DIARIA, personaje.getUltimaActividadFecha(),
                ahora.toLocalDate(), personaje.getRachaGeneralDias());

        return new PersonajeResponse(
                personaje.getId(),
                personaje.getNombre(),
                ClaseResponse.desde(personaje.getClase()),
                personaje.getNivel(),
                actual.getNombreRango(),
                personaje.getXpActual(),
                actual.getXpRequerido(),
                xpSiguiente,
                personaje.getOro(),
                racha,
                ReglasRacha.enRiesgo(Frecuencia.DIARIA, personaje.getUltimaActividadFecha(), ahora),
                personaje.getPocionesDisponibles());
    }
}
