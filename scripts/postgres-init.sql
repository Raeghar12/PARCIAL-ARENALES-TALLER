-- Script de inicialización para PostgreSQL
-- Base de datos: db_producto
-- Tabla: producto

-- Crear tabla producto
CREATE TABLE IF NOT EXISTS producto (
    id_producto BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(200) NOT NULL,
    precio DECIMAL(10,2) NOT NULL,
    CONSTRAINT chk_precio CHECK (precio > 0)
);

-- Crear índice para búsquedas por nombre
CREATE INDEX IF NOT EXISTS idx_producto_nombre ON producto(nombre);

-- Insertar productos de prueba
INSERT INTO producto (nombre, precio) VALUES
    ('Laptop HP', 2500.00),
    ('Mouse Logitech', 45.50),
    ('Teclado Mecánico', 150.00),
    ('Monitor LG 24"', 680.00),
    ('Disco Duro 1TB', 220.00);

-- Verificar los datos insertados
SELECT * FROM producto;

-- Información del script
SELECT 'Script de inicialización completado exitosamente' AS mensaje;
