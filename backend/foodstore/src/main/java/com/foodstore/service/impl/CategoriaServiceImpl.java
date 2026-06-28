package com.foodstore.service.impl;

import com.foodstore.dto.CategoriaCreateDto;
import com.foodstore.dto.CategoriaDto;
import com.foodstore.dto.CategoriaUpdateDto;
import com.foodstore.dto.Mapper;
import com.foodstore.exception.ResourceNotFoundException;
import com.foodstore.model.Categoria;
import com.foodstore.repository.CategoriaRepository;
import com.foodstore.service.CategoriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepository categoriaRepository;

    @Override
    public CategoriaDto crear(CategoriaCreateDto dto) {
        Categoria categoria = new Categoria();
        categoria.setNombre(dto.nombre().trim());
        categoria.setDescripcion(dto.descripcion());
        categoria.setImagenUrl(dto.imagenUrl());

        Categoria guardada = categoriaRepository.save(categoria);

        return Mapper.toCategoriaDto(guardada);
    }

    @Override
    public List<CategoriaDto> listar() {
        return categoriaRepository.findAllByEliminadoFalse()
                .stream()
                .map(Mapper::toCategoriaDto)
                .toList();
    }

    @Override
    public CategoriaDto buscarPorId(Long id) {
        Categoria categoria = obtenerCategoriaActiva(id);
        return Mapper.toCategoriaDto(categoria);
    }

    @Override
    public CategoriaDto actualizar(Long id, CategoriaUpdateDto dto) {
        Categoria categoria = obtenerCategoriaActiva(id);

        if (dto.nombre() != null) {
            categoria.setNombre(dto.nombre().trim());
        }

        if (dto.descripcion() != null) {
            categoria.setDescripcion(dto.descripcion());
        }

        if (dto.imagenUrl() != null) {
            categoria.setImagenUrl(dto.imagenUrl());
        }

        Categoria actualizada = categoriaRepository.save(categoria);

        return Mapper.toCategoriaDto(actualizada);
    }

    @Override
    public void eliminar(Long id) {
        Categoria categoria = obtenerCategoriaActiva(id);
        categoria.setEliminado(true);
        categoriaRepository.save(categoria);
    }

    private Categoria obtenerCategoriaActiva(Long id) {
        return categoriaRepository.findByIdAndEliminadoFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría con id " + id + " no encontrada"));
    }
}