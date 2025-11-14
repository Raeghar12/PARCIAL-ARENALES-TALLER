package com.unu.operacion.controller;

import com.unu.operacion.config.ApiRoutes;
import com.unu.operacion.dto.RegistrarOperacionRequestDTO;
import com.unu.operacion.dto.RegistrarOperacionResponseDTO;
import com.unu.operacion.entity.Operacion;
import com.unu.operacion.service.OperacionService;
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
@Tag(name = "Operaciones", description = "API de gestión de operaciones")
public class OperacionController {
    
    private final OperacionService operacionService;
    
    @PostMapping(ApiRoutes.REGISTRAR)
    @Operation(summary = "Registrar operación", description = "Registra una nueva operación en el sistema")
    public ResponseEntity<RegistrarOperacionResponseDTO> registrarOperacion(
            @Valid @RequestBody RegistrarOperacionRequestDTO request) {
        log.info("POST {} - Solicitud de registro de operación recibida", 
                ApiRoutes.BASE_PATH + ApiRoutes.REGISTRAR);
        RegistrarOperacionResponseDTO response = operacionService.registrarOperacion(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    @GetMapping(ApiRoutes.LISTAR)
    @Operation(summary = "Listar operaciones", description = "Obtiene la lista de todas las operaciones")
    public ResponseEntity<List<Operacion>> listarOperaciones() {
        log.info("GET {} - Solicitud de listado de operaciones recibida", 
                ApiRoutes.BASE_PATH + ApiRoutes.LISTAR);
        List<Operacion> operaciones = operacionService.listarOperaciones();
        return ResponseEntity.ok(operaciones);
    }
    
    @GetMapping(ApiRoutes.POR_CLIENTE)
    @Operation(summary = "Listar operaciones por cliente", description = "Obtiene todas las operaciones de un cliente específico")
    public ResponseEntity<List<Operacion>> listarOperacionesPorCliente(
            @PathVariable Long idCliente) {
        log.info("GET {} - Solicitud de listado de operaciones para cliente {} recibida", 
                ApiRoutes.BASE_PATH + "/cliente/" + idCliente, idCliente);
        List<Operacion> operaciones = operacionService.listarOperacionesPorCliente(idCliente);
        return ResponseEntity.ok(operaciones);
    }
}
