-- Script de inicialización para MySQL
-- Base de datos: db_operacion
-- Tabla: operacion

-- Crear base de datos si no existe
CREATE DATABASE IF NOT EXISTS db_operacion;

-- Usar la base de datos
USE db_operacion;

-- Crear tabla operacion
CREATE TABLE IF NOT EXISTS operacion (
    id_operacion BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_cliente BIGINT NOT NULL,
    tipo_operacion VARCHAR(50) NOT NULL,
    total DECIMAL(10,2) NOT NULL,
    fecha_registro DATETIME DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_total CHECK (total > 0)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Crear índices para mejorar el rendimiento
CREATE INDEX idx_operacion_cliente ON operacion(id_cliente);
CREATE INDEX idx_operacion_tipo ON operacion(tipo_operacion);
CREATE INDEX idx_operacion_fecha ON operacion(fecha_registro);

-- Insertar operaciones de prueba
INSERT INTO operacion (id_cliente, tipo_operacion, total) VALUES
    (1, 'COMPRA', 250.00),
    (1, 'VENTA', 180.50),
    (2, 'COMPRA', 500.00),
    (3, 'TRANSFERENCIA', 1200.00),
    (2, 'VENTA', 350.75);

-- Verificar los datos insertados
SELECT * FROM operacion;

-- Información del script
SELECT 'Script de inicialización completado exitosamente' AS mensaje;
