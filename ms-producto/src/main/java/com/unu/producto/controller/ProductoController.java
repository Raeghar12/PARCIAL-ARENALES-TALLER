package com.unu.producto.controller;

import com.unu.producto.config.ApiRoutes;
import com.unu.producto.dto.ActualizarPrecioRequestDTO;
import com.unu.producto.dto.ActualizarPrecioResponseDTO;
import com.unu.producto.entity.Producto;
import com.unu.producto.service.ProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@Slf4j
@RestController
@RequestMapping(ApiRoutes.BASE_PATH)
@RequiredArgsConstructor
@Tag(name = "Productos", description = "API de gestión de productos")
public class ProductoController {
    
    private final ProductoService productoService;
    
    @PutMapping(ApiRoutes.ACTUALIZAR_PRECIO)
    @Operation(summary = "Actualizar precio", description = "Actualiza el precio de un producto existente")
    public ResponseEntity<ActualizarPrecioResponseDTO> actualizarPrecio(
            @Valid @RequestBody ActualizarPrecioRequestDTO request) {
        log.info("PUT {} - Solicitud de actualización de precio recibida", 
                ApiRoutes.BASE_PATH + ApiRoutes.ACTUALIZAR_PRECIO);
        ActualizarPrecioResponseDTO response = productoService.actualizarPrecio(request);
        return ResponseEntity.ok(response);
    }
    
    @PostMapping(ApiRoutes.CREAR)
    @Operation(summary = "Crear producto", description = "Crea un nuevo producto en el sistema")
    public ResponseEntity<Producto> crearProducto(@Valid @RequestBody Producto producto) {
        log.info("POST {} - Solicitud de creación de producto recibida", 
                ApiRoutes.BASE_PATH + ApiRoutes.CREAR);
        Producto nuevoProducto = productoService.crearProducto(producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoProducto);
    }
    
    @GetMapping(ApiRoutes.LISTAR)
    @Operation(summary = "Listar productos", description = "Obtiene la lista de todos los productos")
    public ResponseEntity<List<Producto>> listarProductos() {
        log.info("GET {} - Solicitud de listado de productos recibida", 
                ApiRoutes.BASE_PATH + ApiRoutes.LISTAR);
        List<Producto> productos = productoService.listarProductos();
        return ResponseEntity.ok(productos);
    }
}
