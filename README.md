# monster_days - Modulo de jugadores (GA7-220501096-AA3-EV01)

Modulo del videojuego tower defense **monster_days** desarrollado con **Spring Boot 3 + Spring Data JPA + MySQL**,
con una interfaz web sencilla (HTML, CSS y JavaScript) para usar y probar el CRUD y el ranking.

## Requisitos
- JDK 17, Maven 3.9+, MySQL 8

## Ejecucion
1. Editar usuario y clave en `src/main/resources/application.properties`.
2. Ejecutar: `mvn spring-boot:run`
3. Abrir la interfaz: `http://localhost:8080/`
4. La API tambien se puede probar en `http://localhost:8080/api/jugadores`

## Endpoints
| Metodo | Ruta | Descripcion |
|---|---|---|
| GET | /api/jugadores | Listar jugadores |
| GET | /api/jugadores/{id} | Consultar por id |
| GET | /api/jugadores/ranking | Top 10 por puntaje |
| POST | /api/jugadores | Insertar |
| PUT | /api/jugadores/{id} | Actualizar |
| DELETE | /api/jugadores/{id} | Eliminar |

Ejemplo de cuerpo JSON (POST/PUT):
```json
{ "nombreUsuario": "omar_01", "correo": "omar@correo.com", "fechaNacimiento": "2001-05-20", "nivelActual": 1, "puntajeTotal": 250 }
```

## Validaciones del modulo
| Campo | Regla | Respuesta |
|---|---|---|
| nombreUsuario | Obligatorio, 3 a 30 caracteres, solo letras, numeros y guion bajo, unico | 400 / 409 |
| correo | Obligatorio, formato de correo valido, maximo 100 caracteres | 400 |
| fechaNacimiento | Obligatoria, formato AAAA-MM-DD, anterior a hoy | 400 |
| nivelActual | Entero entre 1 y 4 | 400 |
| puntajeTotal | Entero entre 0 y 999999 | 400 |

## Estandar de codificacion
- Paquetes en minuscula (`co.edu.sena.monsterdays.service`).
- Clases en PascalCase (`JugadorService`), metodos y variables en camelCase (`buscarPorId`).
- Constantes en MAYUSCULAS_CON_GUION_BAJO.
- Arquitectura por capas: `model`, `repository`, `service`, `controller`, `exception`.
- Javadoc en clases y metodos publicos; comentarios que explican el porque.
- Una clase por archivo, indentacion de 4 espacios.

## Control de versiones (Git)
El proyecto ya incluye el repositorio local con su historial de commits. Para subirlo a GitHub:
```
git remote add origin <URL_DEL_REPOSITORIO>
git push -u origin main
```
