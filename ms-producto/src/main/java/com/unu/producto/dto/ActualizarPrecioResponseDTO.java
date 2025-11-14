package com.unu.producto.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ActualizarPrecioResponseDTO {
    
    private boolean success;
    private String message;
    private Long idProducto;
    private String nombre;
    private BigDecimal precioAnterior;
    private BigDecimal precioNuevo;
}
