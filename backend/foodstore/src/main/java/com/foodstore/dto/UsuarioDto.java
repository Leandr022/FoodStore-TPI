package com.foodstore.dto;

import com.foodstore.enums.Rol;

public record UsuarioDto(
        Long id,
        String nombre,
        String apellido,
        String email,
        String celular,
        Rol rol
) {
}