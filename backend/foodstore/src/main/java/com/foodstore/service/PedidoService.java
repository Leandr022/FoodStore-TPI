package com.foodstore.service;

import com.foodstore.dto.PedidoCreateDto;
import com.foodstore.dto.PedidoDto;
import com.foodstore.enums.EstadoPedido;

import java.util.List;

public interface PedidoService {

    PedidoDto crear(PedidoCreateDto dto);

    List<PedidoDto> listarTodos(EstadoPedido estado);

    List<PedidoDto> listarPorUsuario(Long usuarioId);

    PedidoDto buscarPorId(Long id);

    PedidoDto actualizarEstado(Long id, EstadoPedido estado);

    void cancelarPedidoUsuario(Long pedidoId, Long usuarioId);
}