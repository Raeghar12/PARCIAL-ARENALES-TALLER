-- ============================================================================
-- SCRIPT COMPLETO MYSQL PARA DBEAVER
-- ============================================================================
-- Este script incluye la creación de la base de datos
-- Copiar TODO y ejecutar en DBeaver
-- ============================================================================

-- PASO 1: Crear la base de datos si no existe
CREATE DATABASE IF NOT EXISTS db_operacion;

-- PASO 2: Usar la base de datos
USE db_operacion;

-- PASO 3: Eliminar tabla si existe
DROP TABLE IF EXISTS operacion;

-- PASO 4: Crear la tabla operacion
CREATE TABLE operacion (
    id_operacion BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_cliente BIGINT NOT NULL,
    tipo_operacion VARCHAR(50) NOT NULL,
    total DECIMAL(10,2) NOT NULL,
    fecha_registro DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- PASO 5: Crear índices
CREATE INDEX idx_operacion_cliente ON operacion(id_cliente);
CREATE INDEX idx_operacion_tipo ON operacion(tipo_operacion);

-- PASO 6: Insertar 2 registros
INSERT INTO operacion (id_cliente, tipo_operacion, total) 
VALUES (1, 'COMPRA', 250.50);

INSERT INTO operacion (id_cliente, tipo_operacion, total) 
VALUES (2, 'VENTA', 180.75);

-- PASO 7: Verificar los datos insertados
SELECT * FROM operacion;

-- ============================================================================
-- FIN DEL SCRIPT
-- ============================================================================
