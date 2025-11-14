// Script de inicialización para MongoDB
// Base de datos: db_usuario
// Colección: usuario

// Conectar a la base de datos
use db_usuario;

// Crear la colección usuario si no existe
db.createCollection("usuario");

// Crear índice único para el nombre de usuario
db.usuario.createIndex({ "nombre": 1 }, { unique: true });

// Insertar usuarios de prueba
db.usuario.insertMany([
    {
        nombre: "admin",
        clave: "admin123"
    },
    {
        nombre: "usuario1",
        clave: "password123"
    },
    {
        nombre: "test",
        clave: "test123"
    }
]);

// Verificar los datos insertados
print("Usuarios insertados:");
db.usuario.find().pretty();

print("Script de inicialización completado exitosamente");
