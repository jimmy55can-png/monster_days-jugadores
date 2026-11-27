package co.edu.sena.monsterdays.service;

import co.edu.sena.monsterdays.exception.RecursoNoEncontradoException;
import co.edu.sena.monsterdays.model.Jugador;
import co.edu.sena.monsterdays.repository.JugadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Capa de servicio: contiene la logica de negocio del modulo de jugadores.
 */
@Service
public class JugadorService {

    private final JugadorRepository jugadorRepository;

    /**
     * Inyeccion de dependencias por constructor.
     *
     * @param jugadorRepository repositorio de jugadores
     */
    public JugadorService(JugadorRepository jugadorRepository) {
        this.jugadorRepository = jugadorRepository;
    }

    /** Consulta todos los jugadores. */
    public List<Jugador> listar() {
        return jugadorRepository.findAll();
    }

    /**
     * Consulta un jugador por su id.
     *
     * @throws RecursoNoEncontradoException si no existe
     */
    public Jugador buscarPorId(Long id) {
        return jugadorRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe un jugador con id " + id));
    }

    /**
     * Inserta un nuevo jugador.
     *
     * @throws IllegalStateException si el nombre de usuario ya esta en uso
     */
    public Jugador crear(Jugador jugador) {
        if (jugadorRepository.existsByNombreUsuario(jugador.getNombreUsuario())) {
            throw new IllegalStateException("El nombre de usuario ya esta registrado");
        }
        jugador.setIdJugador(null); // garantiza que sea una insercion
        return jugadorRepository.save(jugador);
    }

    /**
     * Actualiza los datos de un jugador existente.
     *
     * @throws RecursoNoEncontradoException si no existe
     * @throws IllegalStateException si el nuevo nombre de usuario ya esta en uso
     */
    public Jugador actualizar(Long id, Jugador datos) {
        Jugador existente = buscarPorId(id);
        // Si cambia el nombre de usuario, verifica que el nuevo no este en uso
        if (!existente.getNombreUsuario().equals(datos.getNombreUsuario())
                && jugadorRepository.existsByNombreUsuario(datos.getNombreUsuario())) {
            throw new IllegalStateException("El nombre de usuario ya esta registrado");
        }
        existente.setNombreUsuario(datos.getNombreUsuario());
        existente.setCorreo(datos.getCorreo());
        existente.setFechaNacimiento(datos.getFechaNacimiento());
        existente.setNivelActual(datos.getNivelActual());
        existente.setPuntajeTotal(datos.getPuntajeTotal());
        return jugadorRepository.save(existente);
    }

    /**
     * Elimina un jugador por su id.
     *
     * @throws RecursoNoEncontradoException si no existe
     */
    public void eliminar(Long id) {
        jugadorRepository.delete(buscarPorId(id));
    }

    /** Devuelve el ranking de los 10 mejores puntajes. */
    public List<Jugador> ranking() {
        return jugadorRepository.findTop10ByOrderByPuntajeTotalDesc();
    }
}
