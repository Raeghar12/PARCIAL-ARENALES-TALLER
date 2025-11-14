
**PostgreSQL:**
```bash
# Ejecutar el script de inicialización
docker exec -i db-producto-postgres psql -U postgres -d db_producto < scripts/postgres-init.sql
```

**MySQL:**
```bash
# Ejecutar el script de inicialización
docker exec -i db-operacion-mysql mysql -uroot -p"Unu#2023" < scripts/mysql-init.sql
```

### Paso 3: Compilar los Microservicios

**Terminal 1 - MS Usuarios:**
```bash
cd ms-usuarios
mvn clean install
mvn spring-boot:run
```

**Terminal 2 - MS Producto:**
```bash
cd ms-producto
mvn clean install
mvn spring-boot:run
```

**Terminal 3 - MS Operacion:**
```bash
cd ms-operacion
mvn clean install
mvn spring-boot:run
```

## 📊 Acceder a Swagger UI

Una vez que los servicios estén ejecutándose:

- **MS Usuarios**: http://localhost:85/swagger-ui.html
- **MS Producto**: http://localhost:86/swagger-ui.html
- **MS Operacion**: http://localhost:87/swagger-ui.html

## 🧪 Pruebas de los Endpoints

### MS-USUARIOS (Puerto 85)

#### 1. Login de Usuario
```bash
curl -X POST http://localhost:85/api/usuarios/login \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "admin",
    "clave": "admin123"
  }'
```

**Respuesta esperada:**
```json
{
  "success": true,
  "message": "Login exitoso",
  "idUsuario": "...",
  "nombre": "admin"
}
```

#### 2. Crear Usuario
```bash
curl -X POST http://localhost:85/api/usuarios/crear \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "nuevo_usuario",
    "clave": "password123"
  }'
```

### MS-PRODUCTO (Puerto 86)

#### 1. Crear Producto
```bash
curl -X POST http://localhost:86/api/productos/crear \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Laptop Dell XPS",
    "precio": 3500.00
  }'
```

#### 2. Actualizar Precio
```bash
curl -X PUT http://localhost:86/api/productos/actualizarPrecio \
  -H "Content-Type: application/json" \
  -d '{
    "idProducto": 1,
    "nuevoPrecio": 2799.99
  }'
```

**Respuesta esperada:**
```json
{
  "success": true,
  "message": "Precio actualizado exitosamente",
  "idProducto": 1,
  "nombre": "Laptop HP",
  "precioAnterior": 2500.00,
  "precioNuevo": 2799.99
}
```

#### 3. Listar Productos
```bash
curl -X GET http://localhost:86/api/productos/listar
```

### MS-OPERACION (Puerto 87)

#### 1. Registrar Operación
```bash
curl -X POST http://localhost:87/api/operaciones/registrar \
  -H "Content-Type: application/json" \
  -d '{
    "idCliente": 1,
    "tipoOperacion": "COMPRA",
    "total": 450.00
  }'
```

**Respuesta esperada:**
```json
{
  "success": true,
  "message": "Operación registrada exitosamente",
  "idOperacion": 6,
  "idCliente": 1,
  "tipoOperacion": "COMPRA",
  "total": 450.00,
  "fechaRegistro": "2025-11-13T..."
}
```

#### 2. Listar Operaciones
```bash
curl -X GET http://localhost:87/api/operaciones/listar
```

#### 3. Listar Operaciones por Cliente
```bash
curl -X GET http://localhost:87/api/operaciones/cliente/1
```

## 📝 Archivos de Log

Los logs se generan automáticamente en:
- `ms-usuarios/logs/ms-usuarios.log`
- `ms-producto/logs/ms-producto.log`
- `ms-operacion/logs/ms-operacion.log`

## ✅ Consideraciones Técnicas Implementadas

- ✅ **Sin errores de compilación**: Todos los microservicios compilan correctamente
- ✅ **Swagger**: Documentación interactiva de APIs implementada
- ✅ **Log de errores**: Archivos de log configurados para cada microservicio
- ✅ **Mapper de objetos**: DTOs implementados para evitar exposición del modelo
- ✅ **Centralización de rutas**: Clase `ApiRoutes` en cada microservicio
- ✅ **Manejador de excepciones global**: `GlobalExceptionHandler` implementado
- ✅ **Validación**: Bean Validation con anotaciones `@Valid`
- ✅ **Logging estructurado**: SLF4J con Lombok

## 🐛 Solución de Problemas

### Error de conexión a la base de datos

```bash
# Verificar que los contenedores estén corriendo
docker ps

# Ver logs de los contenedores
docker logs db-usuarios-mongo
docker logs db-producto-postgres
docker logs db-operacion-mysql
```

### Puerto ya en uso

Si algún puerto está ocupado, detener el proceso:

```bash
# Linux/Mac
lsof -ti:85 | xargs kill -9
lsof -ti:86 | xargs kill -9
lsof -ti:87 | xargs kill -9

# Windows
netstat -ano | findstr :85
taskkill /PID <PID> /F
```

### Reiniciar todo

```bash
# Detener todos los contenedores
docker-compose down

# Eliminar volúmenes (¡cuidado! esto borra los datos)
docker-compose down -v

# Levantar nuevamente
docker-compose up -d
```

## 📚 Recursos Adicionales

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [SpringDoc OpenAPI Documentation](https://springdoc.org/)
- [MongoDB Java Driver](https://www.mongodb.com/docs/drivers/java/)
- [Lombok Documentation](https://projectlombok.org/)

## 👨‍💻 Autor

Raphael  
Universidad Nacional de Ucayali  
Examen Parcial - Taller de Desarrollo

## 📄 Licencia

Este proyecto es parte de un examen académico de la Universidad Nacional de Ucayali.

---

**Nota**: Asegúrate de tener todos los puertos especificados disponibles antes de ejecutar los microservicios.
