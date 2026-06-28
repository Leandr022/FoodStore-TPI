package com.foodstore.repository;

import com.foodstore.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    List<Producto> findAllByEliminadoFalse();

    List<Producto> findAllByEliminadoFalseAndDisponibleTrue();

    List<Producto> findAllByCategoriaIdAndEliminadoFalse(Long categoriaId);

    Optional<Producto> findByIdAndEliminadoFalse(Long id);
}