-- ============================================================
-- Practica Individual #1 - CRUD de suculentas
-- Script de creacion de base de datos, tabla, usuario y datos de prueba
-- ============================================================

CREATE DATABASE IF NOT EXISTS practica;
USE practica;

DROP TABLE IF EXISTS suculenta;

CREATE TABLE suculenta (
    id_suculenta INT NOT NULL AUTO_INCREMENT,
    nombre_comun VARCHAR(80) NOT NULL,
    nombre_cientifico VARCHAR(120),
    familia VARCHAR(60),
    color_principal VARCHAR(40),
    altura_cm INT,
    precio_estimado DECIMAL(10,2),
    nivel_riego VARCHAR(20),
    ruta_imagen VARCHAR(1024),
    activo BOOLEAN NOT NULL DEFAULT TRUE,
    PRIMARY KEY (id_suculenta)
);

-- Usuario de acceso para la aplicacion practica01
CREATE USER IF NOT EXISTS 'usuario_practica'@'localhost' IDENTIFIED BY 'la_Clave';
GRANT ALL PRIVILEGES ON practica.* TO 'usuario_practica'@'localhost';
FLUSH PRIVILEGES;

-- Datos de prueba
INSERT INTO suculenta (nombre_comun, nombre_cientifico, familia, color_principal, altura_cm, precio_estimado, nivel_riego, ruta_imagen, activo) VALUES
('Echeveria Elegans', 'Echeveria elegans', 'Crassulaceae', 'Verde azulado', 10, 3500.00, 'Bajo', '', TRUE),
('Suculenta Orejas de Conejo', 'Crassula ovata', 'Crassulaceae', 'Verde', 25, 4200.50, 'Bajo', '', TRUE),
('Sedum Burrito', 'Sedum morganianum', 'Crassulaceae', 'Verde claro', 15, 5000.00, 'Medio', '', TRUE),
('Haworthia Cebra', 'Haworthia fasciata', 'Asphodelaceae', 'Verde oscuro', 12, 3800.00, 'Bajo', '', TRUE),
('Aloe Vera', 'Aloe barbadensis miller', 'Asphodelaceae', 'Verde', 30, 4500.00, 'Medio', '', FALSE);
