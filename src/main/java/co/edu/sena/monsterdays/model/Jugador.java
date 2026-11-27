package co.edu.sena.monsterdays.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/**
 * Entidad que representa a un jugador de monster_days.
 * Se mapea a la tabla "jugadores" de la base de datos.
 */
@Entity
@Table(name = "jugadores")
public class Jugador {

    /** Identificador unico del jugador (llave primaria autoincremental). */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_jugador")
    private Long idJugador;

    /** Nombre de usuario: unico, de 3 a 30 caracteres (letras, numeros y guion bajo). */
    @NotBlank(message = "El nombre de usuario es obligatorio")
    @Size(min = 3, max = 30, message = "El nombre de usuario debe tener entre 3 y 30 caracteres")
    @Pattern(regexp = "^[A-Za-z0-9_]*$",
            message = "El nombre de usuario solo admite letras, numeros y guion bajo (sin espacios ni caracteres especiales)")
    @Column(name = "nombre_usuario", nullable = false, unique = true, length = 30)
    private String nombreUsuario;

    /** Correo electronico del jugador (maximo 100 caracteres). */
    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "El correo no tiene un formato valido")
    @Size(max = 100, message = "El correo admite maximo 100 caracteres")
    @Column(nullable = false, length = 100)
    private String correo;

    /** Fecha de nacimiento; debe ser anterior a la fecha actual. */
    @NotNull(message = "La fecha de nacimiento es obligatoria")
    @Past(message = "La fecha de nacimiento debe ser anterior a hoy")
    @Column(name = "fecha_nacimiento")
    private LocalDate fechaNacimiento;

    /** Nivel actual del jugador (el juego tiene 4 niveles). */
    @Min(value = 1, message = "El nivel minimo es 1")
    @Max(value = 4, message = "El nivel maximo es 4")
    @Column(name = "nivel_actual", nullable = false)
    private int nivelActual = 1;

    /** Puntaje acumulado, usado para el ranking. */
    @Min(value = 0, message = "El puntaje no puede ser negativo")
    @Max(value = 999999, message = "El puntaje maximo es 999999")
    @Column(name = "puntaje_total", nullable = false)
    private int puntajeTotal = 0;

    /** Fecha de registro; se asigna automaticamente al crear. */
    @Column(name = "fecha_registro", nullable = false)
    private LocalDate fechaRegistro;

    /** Asigna la fecha de registro antes de guardar por primera vez. */
    @PrePersist
    protected void asignarFechaRegistro() {
        if (fechaRegistro == null) {
            fechaRegistro = LocalDate.now();
        }
    }

    // ===== Getters y setters =====

    public Long getIdJugador() {
        return idJugador;
    }

    public void setIdJugador(Long idJugador) {
        this.idJugador = idJugador;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public int getNivelActual() {
        return nivelActual;
    }

    public void setNivelActual(int nivelActual) {
        this.nivelActual = nivelActual;
    }

    public int getPuntajeTotal() {
        return puntajeTotal;
    }

    public void setPuntajeTotal(int puntajeTotal) {
        this.puntajeTotal = puntajeTotal;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
}
