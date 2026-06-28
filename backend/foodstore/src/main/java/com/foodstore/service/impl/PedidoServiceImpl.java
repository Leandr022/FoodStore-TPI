package com.foodstore.service.impl;

import com.foodstore.dto.DetallePedidoCreateDto;
import com.foodstore.dto.Mapper;
import com.foodstore.dto.PedidoCreateDto;
import com.foodstore.dto.PedidoDto;
import com.foodstore.enums.EstadoPedido;
import com.foodstore.enums.FormaPago;
import com.foodstore.exception.BadRequestException;
import com.foodstore.exception.ResourceNotFoundException;
import com.foodstore.model.DetallePedido;
import com.foodstore.model.Pedido;
import com.foodstore.model.Producto;
import com.foodstore.model.Usuario;
import com.foodstore.repository.PedidoRepository;
import com.foodstore.repository.ProductoRepository;
import com.foodstore.repository.UsuarioRepository;
import com.foodstore.service.PedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository pedidoRepository;
    private final UsuarioRepository usuarioRepository;
    private final ProductoRepository productoRepository;

    @Override
    @Transactional
    public PedidoDto crear(PedidoCreateDto dto) {
        Usuario usuario = usuarioRepository.findByIdAndEliminadoFalse(dto.usuarioId())
                .orElseThrow(() -> new ResourceNotFoundException("Usuario con id " + dto.usuarioId() + " no encontrado"));

        Pedido pedido = new Pedido();
        pedido.setFecha(LocalDateTime.now());
        pedido.setEstado(EstadoPedido.PENDIENTE);
        pedido.setFormaPago(dto.formaPago() != null ? dto.formaPago() : FormaPago.EFECTIVO);
        pedido.setTelefono(dto.telefono());
        pedido.setDireccion(dto.direccion());
        pedido.setNotas(dto.notas());
        pedido.setUsuario(usuario);

        double total = 0.0;

        for (DetallePedidoCreateDto item : dto.detalles()) {
            Producto producto = productoRepository.findByIdAndEliminadoFalse(item.productoId())
                    .orElseThrow(() -> new ResourceNotFoundException("Producto con id " + item.productoId() + " no encontrado"));

            if (!producto.getDisponible()) {
                throw new BadRequestException("El producto " + producto.getNombre() + " no está disponible");
            }

            if (producto.getStock() < item.cantidad()) {
                throw new BadRequestException("Stock insuficiente para el producto: " + producto.getNombre());
            }

            DetallePedido detalle = new DetallePedido(
                    item.cantidad(),
                    producto.getPrecio(),
                    producto
            );

            producto.setStock(producto.getStock() - item.cantidad());

            if (producto.getStock() == 0) {
                producto.setDisponible(false);
            }

            productoRepository.save(producto);

            pedido.agregarDetalle(detalle);
            total += detalle.getSubtotal();
        }

        pedido.setTotal(total);

        Pedido guardado = pedidoRepository.save(pedido);

        return Mapper.toPedidoDto(guardado);
    }

    @Override
    public List<PedidoDto> listarTodos(EstadoPedido estado) {
        List<Pedido> pedidos;

        if (estado != null) {
            pedidos = pedidoRepository.findAllByEstadoAndEliminadoFalseOrderByFechaDesc(estado);
        } else {
            pedidos = pedidoRepository.findAllByEliminadoFalseOrderByFechaDesc();
        }

        return pedidos.stream()
                .map(Mapper::toPedidoDto)
                .toList();
    }

    @Override
    public List<PedidoDto> listarPorUsuario(Long usuarioId) {
        return pedidoRepository.findAllByUsuarioIdAndEliminadoFalseOrderByFechaDesc(usuarioId)
                .stream()
                .map(Mapper::toPedidoDto)
                .toList();
    }

    @Override
    public PedidoDto buscarPorId(Long id) {
        Pedido pedido = obtenerPedidoActivo(id);
        return Mapper.toPedidoDto(pedido);
    }

    @Override
    public PedidoDto actualizarEstado(Long id, EstadoPedido estado) {
        Pedido pedido = obtenerPedidoActivo(id);
        pedido.setEstado(estado);

        Pedido actualizado = pedidoRepository.save(pedido);

        return Mapper.toPedidoDto(actualizado);
    }

    @Override
    public void cancelarPedidoUsuario(Long pedidoId, Long usuarioId) {
        Pedido pedido = obtenerPedidoActivo(pedidoId);

        if (!pedido.getUsuario().getId().equals(usuarioId)) {
            throw new BadRequestException("El pedido no pertenece al usuario indicado");
        }

        if (pedido.getEstado() != EstadoPedido.PENDIENTE) {
            throw new BadRequestException("Solo se pueden cancelar pedidos en estado PENDIENTE");
        }

        pedido.setEstado(EstadoPedido.CANCELADO);
        pedidoRepository.save(pedido);
    }

    private Pedido obtenerPedidoActivo(Long id) {
        return pedidoRepository.findByIdAndEliminadoFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido con id " + id + " no encontrado"));
    }
}