package com.unu.producto.service;

import com.unu.producto.dto.ActualizarPrecioRequestDTO;
import com.unu.producto.dto.ActualizarPrecioResponseDTO;
import com.unu.producto.entity.Producto;
import com.unu.producto.exception.BusinessException;
import com.unu.producto.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductoService {
    
    private final ProductoRepository productoRepository;
    
    @Transactional
    public ActualizarPrecioResponseDTO actualizarPrecio(ActualizarPrecioRequestDTO request) {
        log.info("Actualizando precio del producto ID: {}", request.getIdProducto());
        
        try {
            Producto producto = productoRepository.findById(request.getIdProducto())
                    .orElseThrow(() -> new BusinessException(
                        "Producto no encontrado con ID: " + request.getIdProducto()
                    ));
            
            BigDecimal precioAnterior = producto.getPrecio();
            producto.setPrecio(request.getNuevoPrecio());
            
            productoRepository.save(producto);
            
            log.info("Precio actualizado exitosamente para producto: {}. Precio anterior: {}, Precio nuevo: {}",
                    producto.getNombre(), precioAnterior, request.getNuevoPrecio());
            
            return ActualizarPrecioResponseDTO.builder()
                    .success(true)
                    .message("Precio actualizado exitosamente")
                    .idProducto(producto.getIdProducto())
                    .nombre(producto.getNombre())
                    .precioAnterior(precioAnterior)
                    .precioNuevo(producto.getPrecio())
                    .build();
                    
        } catch (BusinessException e) {
            log.error("Error de negocio al actualizar precio: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("Error inesperado al actualizar precio: {}", e.getMessage(), e);
            throw new BusinessException("Error al actualizar el precio del producto");
        }
    }
    
    public Producto crearProducto(Producto producto) {
        log.info("Creando nuevo producto: {}", producto.getNombre());
        
        try {
            Producto nuevoProducto = productoRepository.save(producto);
            log.info("Producto creado exitosamente con ID: {}", nuevoProducto.getIdProducto());
            return nuevoProducto;
            
        } catch (Exception e) {
            log.error("Error al crear producto: {}", e.getMessage(), e);
            throw new BusinessException("Error al crear el producto");
        }
    }
    
    public List<Producto> listarProductos() {
        log.info("Listando todos los productos");
        
        try {
            List<Producto> productos = productoRepository.findAll();
            log.info("Se encontraron {} productos", productos.size());
            return productos;
            
        } catch (Exception e) {
            log.error("Error al listar productos: {}", e.getMessage(), e);
            throw new BusinessException("Error al obtener la lista de productos");
        }
    }
}
