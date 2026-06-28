package com.foodstore.controller;

import com.foodstore.dto.PedidoCreateDto;
import com.foodstore.dto.PedidoDto;
import com.foodstore.dto.PedidoStatusUpdateDto;
import com.foodstore.enums.EstadoPedido;
import com.foodstore.service.PedidoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService pedidoService;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public PedidoDto crear(@Valid @RequestBody PedidoCreateDto dto) {
        return pedidoService.crear(dto);
    }

    @GetMapping
    public List<PedidoDto> listarTodos(@RequestParam(required = false) EstadoPedido estado) {
        return pedidoService.listarTodos(estado);
    }

    @GetMapping("/user/{usuarioId}")
    public List<PedidoDto> listarPorUsuario(@PathVariable Long usuarioId) {
        return pedidoService.listarPorUsuario(usuarioId);
    }

    @GetMapping("/{id}")
    public PedidoDto buscarPorId(@PathVariable Long id) {
        return pedidoService.buscarPorId(id);
    }

    @PatchMapping("/{id}/status")
    public PedidoDto actualizarEstado(@PathVariable Long id, @Valid @RequestBody PedidoStatusUpdateDto dto) {
        return pedidoService.actualizarEstado(id, dto.estado());
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PatchMapping("/{pedidoId}/cancel/user/{usuarioId}")
    public void cancelarPedidoUsuario(@PathVariable Long pedidoId, @PathVariable Long usuarioId) {
        pedidoService.cancelarPedidoUsuario(pedidoId, usuarioId);
    }
}