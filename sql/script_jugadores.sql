-- Script opcional: la tabla tambien se crea sola con spring.jpa.hibernate.ddl-auto=update
CREATE DATABASE IF NOT EXISTS monster_days;
USE monster_days;

CREATE TABLE IF NOT EXISTS jugadores (
    id_jugador       BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre_usuario   VARCHAR(30)  NOT NULL UNIQUE,
    correo           VARCHAR(100) NOT NULL,
    fecha_nacimiento DATE,
    nivel_actual     INT          NOT NULL DEFAULT 1,
    puntaje_total    INT          NOT NULL DEFAULT 0,
    fecha_registro   DATE         NOT NULL
);
