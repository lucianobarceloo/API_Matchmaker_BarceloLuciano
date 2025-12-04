CREATE DATABASE IF NOT EXISTS matchmaker_db;
USE matchmaker_db;

CREATE TABLE perfiles (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50),
    apellido_paterno VARCHAR(50),
    apellido_materno VARCHAR(50),
    fecha_nacimiento DATE,
    foto VARCHAR(255),
    email VARCHAR(100),
    genero VARCHAR(20),
    pais VARCHAR(50),
    telefono VARCHAR(20),
    celular VARCHAR(20),
    direccion VARCHAR(100),
    edad INT
);