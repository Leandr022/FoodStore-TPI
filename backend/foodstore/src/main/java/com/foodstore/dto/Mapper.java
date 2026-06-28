package com.foodstore.dto;

import com.foodstore.model.*;

import java.util.List;

public class Mapper {

    private Mapper() {
    }

    public static CategoriaDto toCategoriaDto(Categoria categoria) {
        return new CategoriaDto(
                categoria.getId(),
                categoria.getNombre(),
                categoria.getDescripcion(),
                categoria.getImagenUrl()
        );
    }

    public static ProductoDto toProductoDto(Producto producto) {
        return new ProductoDto(
                producto.getId(),
                producto.getNombre(),
                producto.getDescripcion(),
                producto.getPrecio(),
                producto.getStock(),
                producto.getDisponible(),
                producto.getImagenUrl(),
                toCategoriaDto(producto.getCategoria())
        );
    }

    public static UsuarioDto toUsuarioDto(Usuario usuario) {
        return new UsuarioDto(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getApellido(),
                usuario.getEmail(),
                usuario.getCelular(),
                usuario.getRol()
        );
    }

    public static AuthResponseDto toAuthResponseDto(Usuario usuario) {
        return new AuthResponseDto(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getApellido(),
                usuario.getEmail(),
                usuario.getCelular(),
                usuario.getRol()
        );
    }

    public static DetallePedidoDto toDetallePedidoDto(DetallePedido detalle) {
        return new DetallePedidoDto(
                detalle.getProducto().getId(),
                detalle.getProducto().getNombre(),
                detalle.getProducto().getImagenUrl(),
                detalle.getCantidad(),
                detalle.getPrecioUnitario(),
                detalle.getSubtotal()
        );
    }

    public static PedidoDto toPedidoDto(Pedido pedido) {
        List<DetallePedidoDto> detalles = pedido.getDetalles()
                .stream()
                .map(Mapper::toDetallePedidoDto)
                .toList();

        return new PedidoDto(
                pedido.getId(),
                pedido.getFecha(),
                pedido.getEstado(),
                pedido.getFormaPago(),
                pedido.getTotal(),
                pedido.getTelefono(),
                pedido.getDireccion(),
                pedido.getNotas(),
                toUsuarioDto(pedido.getUsuario()),
                detalles
        );
    }
}