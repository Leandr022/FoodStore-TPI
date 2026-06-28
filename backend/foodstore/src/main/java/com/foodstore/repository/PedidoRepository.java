package com.foodstore.repository;

import com.foodstore.enums.EstadoPedido;
import com.foodstore.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    List<Pedido> findAllByEliminadoFalseOrderByFechaDesc();

    List<Pedido> findAllByUsuarioIdAndEliminadoFalseOrderByFechaDesc(Long usuarioId);

    List<Pedido> findAllByEstadoAndEliminadoFalseOrderByFechaDesc(EstadoPedido estado);

    Optional<Pedido> findByIdAndEliminadoFalse(Long id);
}