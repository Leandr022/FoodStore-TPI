import type { Categoria, EstadoPedido, Pedido, Producto, Usuario } from "./types";

const API_URL = "http://localhost:8080/api";

async function request<T>(url: string, options?: RequestInit): Promise<T> {
  const response = await fetch(`${API_URL}${url}`, {
    headers: {
      "Content-Type": "application/json",
    },
    ...options,
  });

  if (!response.ok) {
    const error = await response.json().catch(() => null);
    throw new Error(error?.mensajes?.[0] || "Error al conectar con el servidor");
  }

  return response.json();
}

export const authApi = {
  login: (email: string, password: string) =>
    request<Usuario>("/auth/login", {
      method: "POST",
      body: JSON.stringify({ email, password }),
    }),

  register: (data: {
    nombre: string;
    apellido: string;
    email: string;
    celular: string;
    password: string;
  }) =>
    request<Usuario>("/auth/register", {
      method: "POST",
      body: JSON.stringify(data),
    }),
};

export const categoriaApi = {
  getAll: () => request<Categoria[]>("/categories"),

  create: (data: Partial<Categoria>) =>
    request<Categoria>("/categories", {
      method: "POST",
      body: JSON.stringify(data),
    }),

  update: (id: number, data: Partial<Categoria>) =>
    request<Categoria>(`/categories/${id}`, {
      method: "PUT",
      body: JSON.stringify(data),
    }),

  remove: async (id: number) => {
    const response = await fetch(`${API_URL}/categories/${id}`, {
      method: "DELETE",
    });

    if (!response.ok) throw new Error("No se pudo eliminar la categoría");
  },
};

export const productoApi = {
  getAll: () => request<Producto[]>("/products"),

  getById: (id: number) => request<Producto>(`/products/${id}`),

  create: (data: any) =>
    request<Producto>("/products", {
      method: "POST",
      body: JSON.stringify(data),
    }),

  update: (id: number, data: any) =>
    request<Producto>(`/products/${id}`, {
      method: "PUT",
      body: JSON.stringify(data),
    }),

  remove: async (id: number) => {
    const response = await fetch(`${API_URL}/products/${id}`, {
      method: "DELETE",
    });

    if (!response.ok) throw new Error("No se pudo eliminar el producto");
  },
};

export const pedidoApi = {
  create: (data: any) =>
    request<Pedido>("/orders", {
      method: "POST",
      body: JSON.stringify(data),
    }),

  getAll: () => request<Pedido[]>("/orders"),

  getByUser: (usuarioId: number) => request<Pedido[]>(`/orders/user/${usuarioId}`),

  updateStatus: (id: number, estado: EstadoPedido) =>
    request<Pedido>(`/orders/${id}/status`, {
      method: "PATCH",
      body: JSON.stringify({ estado }),
    }),
};