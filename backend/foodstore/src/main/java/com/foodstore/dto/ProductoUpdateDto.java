package com.foodstore.dto;

import jakarta.validation.constraints.*;

public record ProductoUpdateDto(
        @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
        String nombre,

        @Size(max = 500, message = "La descripción no puede exceder 500 caracteres")
        String descripcion,

        @Positive(message = "El precio debe ser mayor a cero")
        Double precio,

        @Min(value = 0, message = "El stock no puede ser negativo")
        Integer stock,

        Boolean disponible,

        @Size(max = 1000, message = "La URL de imagen no puede exceder 1000 caracteres")
        String imagenUrl,

        Long categoriaId
) {
}
