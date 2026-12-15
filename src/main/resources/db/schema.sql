CREATE DATABASE IF NOT EXISTS etaquasur;
USE etaquasur;

CREATE TABLE cliente (
    rut       VARCHAR(12)  PRIMARY KEY,
    nombres   VARCHAR(60)  NOT NULL,
    apellidos VARCHAR(60)  NOT NULL,
    telefono  VARCHAR(15)  NOT NULL,
    correo    VARCHAR(100) NOT NULL
);

CREATE TABLE orden (
    codigo        VARCHAR(20) PRIMARY KEY,
    fecha_ingreso DATE        NOT NULL,
    servicio      VARCHAR(30) NOT NULL,
    modalidad     VARCHAR(30) NOT NULL,
    estado        VARCHAR(30) NOT NULL,
    rut_cliente   VARCHAR(12) NOT NULL,
    peso          DOUBLE      NULL,
    categoria     VARCHAR(30) NULL,
    cantidad      INT         NULL,
    FOREIGN KEY (rut_cliente) REFERENCES cliente(rut)
);