package com.foodstore.dto;

import com.foodstore.enums.EstadoPedido;
import com.foodstore.enums.FormaPago;

import java.time.LocalDateTime;
import java.util.List;

public record PedidoDto(
        Long id,
        LocalDateTime fecha,
        EstadoPedido estado,
        FormaPago formaPago,
        Double total,
        String telefono,
        String direccion,
        String notas,
        UsuarioDto usuario,
        List<DetallePedidoDto> detalles
) {
}