package com.unu.operacion.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegistrarOperacionResponseDTO {
    
    private boolean success;
    private String message;
    private Long idOperacion;
    private Long idCliente;
    private String tipoOperacion;
    private BigDecimal total;
    private LocalDateTime fechaRegistro;
}
