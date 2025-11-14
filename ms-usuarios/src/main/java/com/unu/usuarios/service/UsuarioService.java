package com.unu.usuarios.service;

import com.unu.usuarios.dto.LoginRequestDTO;
import com.unu.usuarios.dto.LoginResponseDTO;
import com.unu.usuarios.entity.Usuario;
import com.unu.usuarios.exception.BusinessException;
import com.unu.usuarios.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class UsuarioService {
    
    private final UsuarioRepository usuarioRepository;
    
    public LoginResponseDTO login(LoginRequestDTO request) {
        log.info("Intentando login para usuario: {}", request.getNombre());
        
        try {
            Optional<Usuario> usuarioOpt = usuarioRepository.findByNombreAndClave(
                request.getNombre(), 
                request.getClave()
            );
            
            if (usuarioOpt.isPresent()) {
                Usuario usuario = usuarioOpt.get();
                log.info("Login exitoso para usuario: {}", usuario.getNombre());
                
                return LoginResponseDTO.builder()
                    .success(true)
                    .message("Login exitoso")
                    .idUsuario(usuario.getIdUsuario())
                    .nombre(usuario.getNombre())
                    .build();
            } else {
                log.warn("Login fallido para usuario: {}", request.getNombre());
                throw new BusinessException("Usuario o contraseña incorrectos");
            }
            
        } catch (BusinessException e) {
            log.error("Error de negocio en login: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("Error inesperado en login: {}", e.getMessage(), e);
            throw new BusinessException("Error al procesar la solicitud de login");
        }
    }
    
    public Usuario crearUsuario(Usuario usuario) {
        log.info("Creando nuevo usuario: {}", usuario.getNombre());
        
        try {
            Optional<Usuario> existente = usuarioRepository.findByNombre(usuario.getNombre());
            if (existente.isPresent()) {
                throw new BusinessException("El usuario ya existe");
            }
            
            Usuario nuevoUsuario = usuarioRepository.save(usuario);
            log.info("Usuario creado exitosamente con ID: {}", nuevoUsuario.getIdUsuario());
            
            return nuevoUsuario;
            
        } catch (BusinessException e) {
            log.error("Error de negocio al crear usuario: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("Error inesperado al crear usuario: {}", e.getMessage(), e);
            throw new BusinessException("Error al crear el usuario");
        }
    }
}
