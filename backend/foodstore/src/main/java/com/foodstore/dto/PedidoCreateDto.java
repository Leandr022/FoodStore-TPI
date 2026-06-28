package com.foodstore.dto;

import com.foodstore.enums.FormaPago;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

public record PedidoCreateDto(
        @NotNull(message = "El usuario es obligatorio")
        Long usuarioId,

        @NotBlank(message = "El teléfono es obligatorio")
        String telefono,

        String direccion,

        String notas,

        FormaPago formaPago,

        @NotEmpty(message = "El pedido debe tener al menos un producto")
        List<@Valid DetallePedidoCreateDto> detalles
) {
}