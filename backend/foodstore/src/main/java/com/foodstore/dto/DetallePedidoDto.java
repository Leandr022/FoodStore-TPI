package com.foodstore.dto;

public record DetallePedidoDto(
        Long productoId,
        String productoNombre,
        String imagenUrl,
        Integer cantidad,
        Double precioUnitario,
        Double subtotal
) {
}