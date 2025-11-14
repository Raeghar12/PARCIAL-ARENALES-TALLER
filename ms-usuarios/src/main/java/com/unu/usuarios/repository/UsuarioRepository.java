package com.unu.usuarios.repository;

import com.unu.usuarios.entity.Usuario;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends MongoRepository<Usuario, String> {
    
    Optional<Usuario> findByNombreAndClave(String nombre, String clave);
    
    Optional<Usuario> findByNombre(String nombre);
}
