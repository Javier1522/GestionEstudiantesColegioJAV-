-- Esquema mínimo para el módulo "Alumnos"
CREATE DATABASE IF NOT EXISTS colegio CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE colegio;

CREATE TABLE IF NOT EXISTS alumnos (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  nombre   VARCHAR(80)  NOT NULL,
  apellido VARCHAR(80)  NOT NULL,
  correo   VARCHAR(120) NULL
);

-- Datos de ejemplo opcionales
INSERT INTO alumnos (nombre, apellido, correo) VALUES
('Ana', 'Pérez', 'ana.perez@colegio.edu'),
('Luis', 'García', 'luis.garcia@colegio.edu');
