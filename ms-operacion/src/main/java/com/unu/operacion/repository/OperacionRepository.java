package com.unu.operacion.repository;

import com.unu.operacion.entity.Operacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OperacionRepository extends JpaRepository<Operacion, Long> {
    
    List<Operacion> findByIdCliente(Long idCliente);
    
    List<Operacion> findByTipoOperacion(String tipoOperacion);
}
