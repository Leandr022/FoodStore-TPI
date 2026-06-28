package com.foodstore.service;

import com.foodstore.dto.ProductoCreateDto;
import com.foodstore.dto.ProductoDto;
import com.foodstore.dto.ProductoUpdateDto;

import java.util.List;

public interface ProductoService {

    ProductoDto crear(ProductoCreateDto dto);

    List<ProductoDto> listar(Long categoriaId, Boolean soloDisponibles);

    ProductoDto buscarPorId(Long id);

    ProductoDto actualizar(Long id, ProductoUpdateDto dto);

    void eliminar(Long id);
}