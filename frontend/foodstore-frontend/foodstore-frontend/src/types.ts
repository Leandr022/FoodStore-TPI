export type Rol = "ADMIN" | "USUARIO";

export type EstadoPedido =
  | "PENDIENTE"
  | "EN_PREPARACION"
  | "ENTREGADO"
  | "CANCELADO";

export type FormaPago = "EFECTIVO" | "TARJETA" | "TRANSFERENCIA";

export interface Usuario {
  id: number;
  nombre: string;
  apellido: string;
  email: string;
  celular: string;
  rol: Rol;
}

export interface Categoria {
  id: number;
  nombre: string;
  descripcion: string;
  imagenUrl: string;
}

export interface Producto {
  id: number;
  nombre: string;
  descripcion: string;
  precio: number;
  stock: number;
  disponible: boolean;
  imagenUrl: string;
  categoria: Categoria;
}

export interface CartItem {
  producto: Producto;
  cantidad: number;
}

export interface DetallePedido {
  productoId: number;
  productoNombre: string;
  imagenUrl: string;
  cantidad: number;
  precioUnitario: number;
  subtotal: number;
}

export interface Pedido {
  id: number;
  fecha: string;
  estado: EstadoPedido;
  formaPago: FormaPago;
  total: number;
  telefono: string;
  direccion: string;
  notas: string;
  usuario: Usuario;
  detalles: DetallePedido[];
}