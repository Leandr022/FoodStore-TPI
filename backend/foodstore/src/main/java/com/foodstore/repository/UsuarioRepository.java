package com.foodstore.repository;

import com.foodstore.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByEmailAndEliminadoFalse(String email);

    Optional<Usuario> findByIdAndEliminadoFalse(Long id);

    boolean existsByEmail(String email);

    List<Usuario> findAllByEliminadoFalse();
}