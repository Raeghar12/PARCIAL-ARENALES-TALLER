// ============================================================================
// MONGODB - VERSIÓN SIMPLIFICADA (Si la versión con validación da problemas)
// ============================================================================
// Copiar TODO este código y ejecutar en DBeaver
// ============================================================================

// Usar/Crear la base de datos
use db_usuario;

// Eliminar colección si existe
db.usuario.drop();

// Crear índice único en nombre
db.usuario.createIndex({ "nombre": 1 }, { unique: true });

// Insertar 2 documentos
db.usuario.insertOne({ nombre: "admin", clave: "admin123" });
db.usuario.insertOne({ nombre: "usuario1", clave: "password123" });

// Verificar
db.usuario.find();

// ============================================================================
// Deberías ver 2 documentos
// ============================================================================
