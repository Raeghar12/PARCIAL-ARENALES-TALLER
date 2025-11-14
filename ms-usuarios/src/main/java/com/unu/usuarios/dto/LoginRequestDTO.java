package com.unu.usuarios.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequestDTO {
    
    @NotBlank(message = "El nombre de usuario es obligatorio")
    private String nombre;
    
    @NotBlank(message = "La clave es obligatoria")
    private String clave;
}
