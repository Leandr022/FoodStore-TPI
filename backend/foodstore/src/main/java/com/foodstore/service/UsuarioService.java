package com.foodstore.service;

import com.foodstore.dto.UsuarioCreateDto;
import com.foodstore.dto.UsuarioDto;

import java.util.List;

public interface UsuarioService {

    UsuarioDto registrar(UsuarioCreateDto dto);

    List<UsuarioDto> listar();

    UsuarioDto buscarPorId(Long id);

    void eliminar(Long id);
}