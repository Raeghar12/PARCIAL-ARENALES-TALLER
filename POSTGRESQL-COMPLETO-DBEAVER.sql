-- ============================================================================
-- SCRIPT COMPLETO POSTGRESQL PARA DBEAVER
-- ============================================================================
-- IMPORTANTE: Debes ejecutar este script conectado a la base de datos "postgres"
-- (la base de datos por defecto de PostgreSQL)
-- ============================================================================

-- PASO 1: Crear la base de datos si no existe
-- NOTA: Si ya existe, verás un mensaje pero no es error
CREATE DATABASE db_producto;

-- ============================================================================
-- AHORA DEBES CAMBIAR LA CONEXIÓN A db_producto EN DBEAVER
-- ============================================================================
-- 1. En DBeaver, click en el menú desplegable de bases de datos
-- 2. Selecciona "db_producto" en lugar de "postgres"
-- 3. Luego ejecuta el resto del script de abajo
-- ============================================================================

-- O puedes crear una nueva conexión específica para db_producto:
-- Host: localhost, Port: 5439, Database: db_producto

-- ============================================================================
-- SCRIPT PARA EJECUTAR DESPUÉS DE CONECTARTE A db_producto
-- ============================================================================

-- Eliminar tabla si existe
DROP TABLE IF EXISTS producto CASCADE;

-- Crear la tabla producto
CREATE TABLE producto (
    id_producto BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(200) NOT NULL,
    precio DECIMAL(10,2) NOT NULL,
    CONSTRAINT chk_precio CHECK (precio > 0)
);

-- Crear índice
CREATE INDEX idx_producto_nombre ON producto(nombre);

-- Insertar 2 registros
INSERT INTO producto (nombre, precio) 
VALUES ('Laptop HP', 2500.00);

INSERT INTO producto (nombre, precio) 
VALUES ('Mouse Logitech', 45.50);

-- Verificar los datos insertados
SELECT * FROM producto;

-- ============================================================================
-- FIN DEL SCRIPT
-- ============================================================================
