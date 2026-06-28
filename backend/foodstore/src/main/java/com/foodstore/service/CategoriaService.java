package com.foodstore.service;

import com.foodstore.dto.CategoriaCreateDto;
import com.foodstore.dto.CategoriaDto;
import com.foodstore.dto.CategoriaUpdateDto;

import java.util.List;

public interface CategoriaService {

    CategoriaDto crear(CategoriaCreateDto dto);

    List<CategoriaDto> listar();

    CategoriaDto buscarPorId(Long id);

    CategoriaDto actualizar(Long id, CategoriaUpdateDto dto);

    void eliminar(Long id);
}