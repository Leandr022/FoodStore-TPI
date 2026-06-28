package com.foodstore.controller;

import com.foodstore.dto.CategoriaCreateDto;
import com.foodstore.dto.CategoriaDto;
import com.foodstore.dto.CategoriaUpdateDto;
import com.foodstore.service.CategoriaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoriaController {

    private final CategoriaService categoriaService;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public CategoriaDto crear(@Valid @RequestBody CategoriaCreateDto dto) {
        return categoriaService.crear(dto);
    }

    @GetMapping
    public List<CategoriaDto> listar() {
        return categoriaService.listar();
    }

    @GetMapping("/{id}")
    public CategoriaDto buscarPorId(@PathVariable Long id) {
        return categoriaService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public CategoriaDto actualizar(@PathVariable Long id, @Valid @RequestBody CategoriaUpdateDto dto) {
        return categoriaService.actualizar(id, dto);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        categoriaService.eliminar(id);
    }
}