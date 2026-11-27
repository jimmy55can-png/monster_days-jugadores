package co.edu.sena.monsterdays.controller;

import co.edu.sena.monsterdays.model.Jugador;
import co.edu.sena.monsterdays.service.JugadorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Controlador REST del modulo de jugadores.
 * Expone el CRUD y el ranking bajo la ruta /api/jugadores.
 */
@RestController
@RequestMapping("/api/jugadores")
public class JugadorController {

    private final JugadorService jugadorService;

    /**
     * @param jugadorService servicio con la logica de negocio
     */
    public JugadorController(JugadorService jugadorService) {
        this.jugadorService = jugadorService;
    }

    /** GET /api/jugadores : lista todos los jugadores. */
    @GetMapping
    public List<Jugador> listar() {
        return jugadorService.listar();
    }

    /** GET /api/jugadores/ranking : top 10 por puntaje. */
    @GetMapping("/ranking")
    public List<Jugador> ranking() {
        return jugadorService.ranking();
    }

    /** GET /api/jugadores/{id} : consulta un jugador. */
    @GetMapping("/{id}")
    public Jugador buscarPorId(@PathVariable Long id) {
        return jugadorService.buscarPorId(id);
    }

    /** POST /api/jugadores : inserta un jugador. */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Jugador crear(@Valid @RequestBody Jugador jugador) {
        return jugadorService.crear(jugador);
    }

    /** PUT /api/jugadores/{id} : actualiza un jugador. */
    @PutMapping("/{id}")
    public Jugador actualizar(@PathVariable Long id, @Valid @RequestBody Jugador jugador) {
        return jugadorService.actualizar(id, jugador);
    }

    /** DELETE /api/jugadores/{id} : elimina un jugador. */
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        jugadorService.eliminar(id);
    }
}
