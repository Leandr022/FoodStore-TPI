package com.foodstore.controller;

import com.foodstore.dto.ProductoCreateDto;
import com.foodstore.dto.ProductoDto;
import com.foodstore.dto.ProductoUpdateDto;
import com.foodstore.service.ProductoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoService productoService;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public ProductoDto crear(@Valid @RequestBody ProductoCreateDto dto) {
        return productoService.crear(dto);
    }

    @GetMapping
    public List<ProductoDto> listar(
            @RequestParam(required = false) Long categoriaId,
            @RequestParam(required = false) Boolean disponibles
    ) {
        return productoService.listar(categoriaId, disponibles);
    }

    @GetMapping("/{id}")
    public ProductoDto buscarPorId(@PathVariable Long id) {
        return productoService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public ProductoDto actualizar(@PathVariable Long id, @Valid @RequestBody ProductoUpdateDto dto) {
        return productoService.actualizar(id, dto);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        productoService.eliminar(id);
    }
}