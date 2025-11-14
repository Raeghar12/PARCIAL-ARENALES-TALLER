package com.unu.usuarios.controller;

import com.unu.usuarios.config.ApiRoutes;
import com.unu.usuarios.dto.LoginRequestDTO;
import com.unu.usuarios.dto.LoginResponseDTO;
import com.unu.usuarios.entity.Usuario;
import com.unu.usuarios.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@Slf4j
@RestController
@RequestMapping(ApiRoutes.BASE_PATH)
@RequiredArgsConstructor
@Tag(name = "Usuarios", description = "API de gestión de usuarios")
public class UsuarioController {
    
    private final UsuarioService usuarioService;
    
    @PostMapping(ApiRoutes.LOGIN)
    @Operation(summary = "Login de usuario", description = "Autentica un usuario con su nombre y clave")
    public ResponseEntity<LoginResponseDTO> login(@Valid @RequestBody LoginRequestDTO request) {
        log.info("POST {} - Solicitud de login recibida", ApiRoutes.BASE_PATH + ApiRoutes.LOGIN);
        LoginResponseDTO response = usuarioService.login(request);
        return ResponseEntity.ok(response);
    }
    
    @PostMapping(ApiRoutes.CREAR)
    @Operation(summary = "Crear usuario", description = "Crea un nuevo usuario en el sistema")
    public ResponseEntity<Usuario> crearUsuario(@Valid @RequestBody Usuario usuario) {
        log.info("POST {} - Solicitud de creación de usuario recibida", ApiRoutes.BASE_PATH + ApiRoutes.CREAR);
        Usuario nuevoUsuario = usuarioService.crearUsuario(usuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoUsuario);
    }
}
