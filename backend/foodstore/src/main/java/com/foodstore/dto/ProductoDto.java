package com.foodstore.dto;

public record ProductoDto(
        Long id,
        String nombre,
        String descripcion,
        Double precio,
        Integer stock,
        Boolean disponible,
        String imagenUrl,
        CategoriaDto categoria
) {
}