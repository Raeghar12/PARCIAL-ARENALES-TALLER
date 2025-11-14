package com.unu.operacion.service;

import com.unu.operacion.dto.RegistrarOperacionRequestDTO;
import com.unu.operacion.dto.RegistrarOperacionResponseDTO;
import com.unu.operacion.entity.Operacion;
import com.unu.operacion.exception.BusinessException;
import com.unu.operacion.repository.OperacionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class OperacionService {
    
    private final OperacionRepository operacionRepository;
    
    @Transactional
    public RegistrarOperacionResponseDTO registrarOperacion(RegistrarOperacionRequestDTO request) {
        log.info("Registrando nueva operación para cliente ID: {}", request.getIdCliente());
        
        try {
            Operacion operacion = new Operacion();
            operacion.setIdCliente(request.getIdCliente());
            operacion.setTipoOperacion(request.getTipoOperacion());
            operacion.setTotal(request.getTotal());
            
            Operacion operacionGuardada = operacionRepository.save(operacion);
            
            log.info("Operación registrada exitosamente con ID: {}", operacionGuardada.getIdOperacion());
            
            return RegistrarOperacionResponseDTO.builder()
                    .success(true)
                    .message("Operación registrada exitosamente")
                    .idOperacion(operacionGuardada.getIdOperacion())
                    .idCliente(operacionGuardada.getIdCliente())
                    .tipoOperacion(operacionGuardada.getTipoOperacion())
                    .total(operacionGuardada.getTotal())
                    .fechaRegistro(operacionGuardada.getFechaRegistro())
                    .build();
                    
        } catch (Exception e) {
            log.error("Error al registrar operación: {}", e.getMessage(), e);
            throw new BusinessException("Error al registrar la operación");
        }
    }
    
    public List<Operacion> listarOperaciones() {
        log.info("Listando todas las operaciones");
        
        try {
            List<Operacion> operaciones = operacionRepository.findAll();
            log.info("Se encontraron {} operaciones", operaciones.size());
            return operaciones;
            
        } catch (Exception e) {
            log.error("Error al listar operaciones: {}", e.getMessage(), e);
            throw new BusinessException("Error al obtener la lista de operaciones");
        }
    }
    
    public List<Operacion> listarOperacionesPorCliente(Long idCliente) {
        log.info("Listando operaciones para cliente ID: {}", idCliente);
        
        try {
            List<Operacion> operaciones = operacionRepository.findByIdCliente(idCliente);
            log.info("Se encontraron {} operaciones para el cliente {}", operaciones.size(), idCliente);
            return operaciones;
            
        } catch (Exception e) {
            log.error("Error al listar operaciones por cliente: {}", e.getMessage(), e);
            throw new BusinessException("Error al obtener las operaciones del cliente");
        }
    }
}
