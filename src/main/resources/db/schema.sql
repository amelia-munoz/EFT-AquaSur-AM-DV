CREATE DATABASE IF NOT EXISTS etaquasur;
USE etaquasur;

CREATE TABLE cliente (
    rut VARCHAR(12) PRIMARY KEY,
    nombres VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    telefono VARCHAR(20),
    correo VARCHAR(100)
);

CREATE TABLE tipo_servicio (
    id_tipo_servicio INT AUTO_INCREMENT PRIMARY KEY,
    nom_tipo_servicio VARCHAR(30) NOT NULL UNIQUE
);

CREATE TABLE modalidad (
    id_modalidad INT AUTO_INCREMENT PRIMARY KEY,
    nom_modalidad VARCHAR(30) NOT NULL UNIQUE
);

CREATE TABLE estado (
    id_estado INT AUTO_INCREMENT PRIMARY KEY,
    nom_estado VARCHAR(30) NOT NULL UNIQUE
);

CREATE TABLE categoria (
    id_categoria INT AUTO_INCREMENT PRIMARY KEY,
    nom_categoria VARCHAR(30) NOT NULL UNIQUE,
    precio_unitario INT NOT NULL
);

CREATE TABLE orden (
    cod_orden VARCHAR(20) PRIMARY KEY,
    fecha_ingreso DATE NOT NULL,
    rut_cliente VARCHAR(12) NOT NULL,
    id_tipo_servicio INT NOT NULL,
    id_modalidad INT NOT NULL,
    id_estado INT NOT NULL,

    FOREIGN KEY (rut_cliente)
        REFERENCES cliente(rut),

    FOREIGN KEY (id_tipo_servicio)
        REFERENCES tipo_servicio(id_tipo_servicio),

    FOREIGN KEY (id_modalidad)
        REFERENCES modalidad(id_modalidad),

    FOREIGN KEY (id_estado)
        REFERENCES estado(id_estado)
);

CREATE TABLE lavado_peso (
    cod_orden VARCHAR(20) PRIMARY KEY,
    peso DOUBLE NOT NULL,
    precio_por_kg INT NOT NULL DEFAULT 3500,

    FOREIGN KEY (cod_orden)
        REFERENCES orden(cod_orden)
        ON DELETE CASCADE
);

CREATE TABLE lavado_seco (
    cod_orden VARCHAR(20) PRIMARY KEY,
    id_categoria INT NOT NULL,
    cantidad INT NOT NULL,

    FOREIGN KEY (cod_orden)
        REFERENCES orden(cod_orden)
        ON DELETE CASCADE,

    FOREIGN KEY (id_categoria)
        REFERENCES categoria(id_categoria)
);

INSERT INTO tipo_servicio (nom_tipo_servicio) VALUES
('LAVADO_PESO'),
('LAVADO_SECO');

INSERT INTO modalidad (nom_modalidad) VALUES
('NORMAL'),
('EXPRESS');

INSERT INTO estado (nom_estado) VALUES
('PENDIENTE'),
('ENTREGADA');

INSERT INTO categoria (nom_categoria, precio_unitario) VALUES
('CAMISA', 2500),
('PANTALON', 3000),
('CHAQUETA', 5000),
('ABRIGO', 7000);
