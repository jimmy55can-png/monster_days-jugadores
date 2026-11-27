package co.edu.sena.monsterdays;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal del modulo de jugadores de monster_days.
 * La anotacion @SpringBootApplication activa la configuracion automatica
 * de Spring Boot y el escaneo de componentes del paquete.
 */
@SpringBootApplication
public class MonsterDaysApplication {

    /**
     * Punto de entrada de la aplicacion.
     *
     * @param args argumentos de linea de comandos
     */
    public static void main(String[] args) {
        SpringApplication.run(MonsterDaysApplication.class, args);
    }
}
