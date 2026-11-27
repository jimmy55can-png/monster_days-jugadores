package co.edu.sena.monsterdays.repository;

import co.edu.sena.monsterdays.model.Jugador;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Repositorio de acceso a datos para la entidad Jugador.
 * Spring Data JPA genera automaticamente las consultas a partir del nombre
 * de los metodos, y ya incluye save, findAll, findById y deleteById.
 */
public interface JugadorRepository extends JpaRepository<Jugador, Long> {

    /**
     * Indica si ya existe un jugador con ese nombre de usuario.
     *
     * @param nombreUsuario nombre de usuario a buscar
     * @return true si existe
     */
    boolean existsByNombreUsuario(String nombreUsuario);

    /**
     * Obtiene los 10 jugadores con mayor puntaje (ranking).
     *
     * @return lista ordenada de mayor a menor puntaje
     */
    List<Jugador> findTop10ByOrderByPuntajeTotalDesc();
}
