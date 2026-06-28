package com.foodstore.dto;

import com.foodstore.enums.EstadoPedido;
import jakarta.validation.constraints.NotNull;

public record PedidoStatusUpdateDto(
        @NotNull(message = "El estado es obligatorio")
        EstadoPedido estado
) {
}