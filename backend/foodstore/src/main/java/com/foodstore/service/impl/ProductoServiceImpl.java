package com.foodstore.service.impl;

import com.foodstore.dto.Mapper;
import com.foodstore.dto.ProductoCreateDto;
import com.foodstore.dto.ProductoDto;
import com.foodstore.dto.ProductoUpdateDto;
import com.foodstore.exception.ResourceNotFoundException;
import com.foodstore.model.Categoria;
import com.foodstore.model.Producto;
import com.foodstore.repository.CategoriaRepository;
import com.foodstore.repository.ProductoRepository;
import com.foodstore.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    @Override
    public ProductoDto crear(ProductoCreateDto dto) {
        Categoria categoria = obtenerCategoriaActiva(dto.categoriaId());

        Producto producto = new Producto();
        producto.setNombre(dto.nombre().trim());
        producto.setDescripcion(dto.descripcion());
        producto.setPrecio(dto.precio());
        producto.setStock(dto.stock());
        producto.setDisponible(dto.disponible() != null ? dto.disponible() : true);
        producto.setImagenUrl(dto.imagenUrl());
        producto.setCategoria(categoria);

        Producto guardado = productoRepository.save(producto);

        return Mapper.toProductoDto(guardado);
    }

    @Override
    public List<ProductoDto> listar(Long categoriaId, Boolean soloDisponibles) {
        List<Producto> productos;

        if (categoriaId != null) {
            productos = productoRepository.findAllByCategoriaIdAndEliminadoFalse(categoriaId);
        } else if (Boolean.TRUE.equals(soloDisponibles)) {
            productos = productoRepository.findAllByEliminadoFalseAndDisponibleTrue();
        } else {
            productos = productoRepository.findAllByEliminadoFalse();
        }

        return productos.stream()
                .map(Mapper::toProductoDto)
                .toList();
    }

    @Override
    public ProductoDto buscarPorId(Long id) {
        Producto producto = obtenerProductoActivo(id);
        return Mapper.toProductoDto(producto);
    }

    @Override
    public ProductoDto actualizar(Long id, ProductoUpdateDto dto) {
        Producto producto = obtenerProductoActivo(id);

        if (dto.nombre() != null) {
            producto.setNombre(dto.nombre().trim());
        }

        if (dto.descripcion() != null) {
            producto.setDescripcion(dto.descripcion());
        }

        if (dto.precio() != null) {
            producto.setPrecio(dto.precio());
        }

        if (dto.stock() != null) {
            producto.setStock(dto.stock());
        }

        if (dto.disponible() != null) {
            producto.setDisponible(dto.disponible());
        }

        if (dto.imagenUrl() != null) {
            producto.setImagenUrl(dto.imagenUrl());
        }

        if (dto.categoriaId() != null) {
            Categoria categoria = obtenerCategoriaActiva(dto.categoriaId());
            producto.setCategoria(categoria);
        }

        Producto actualizado = productoRepository.save(producto);

        return Mapper.toProductoDto(actualizado);
    }

    @Override
    public void eliminar(Long id) {
        Producto producto = obtenerProductoActivo(id);
        producto.setEliminado(true);
        productoRepository.save(producto);
    }

    private Producto obtenerProductoActivo(Long id) {
        return productoRepository.findByIdAndEliminadoFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto con id " + id + " no encontrado"));
    }

    private Categoria obtenerCategoriaActiva(Long id) {
        return categoriaRepository.findByIdAndEliminadoFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoría con id " + id + " no encontrada"));
    }
}