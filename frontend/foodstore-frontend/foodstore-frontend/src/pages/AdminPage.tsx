import { useEffect, useState } from "react";
import type { FormEvent } from "react";
import { categoriaApi, pedidoApi, productoApi } from "../api";
import type { Categoria, EstadoPedido, Pedido, Producto } from "../types";

export default function AdminPage() {
  const [categorias, setCategorias] = useState<Categoria[]>([]);
  const [productos, setProductos] = useState<Producto[]>([]);
  const [pedidos, setPedidos] = useState<Pedido[]>([]);

  const [catForm, setCatForm] = useState({
    nombre: "",
    descripcion: "",
    imagenUrl: "",
  });

  const [prodForm, setProdForm] = useState({
    nombre: "",
    descripcion: "",
    precio: "",
    stock: "",
    imagenUrl: "",
    categoriaId: "",
  });

  async function cargarDatos() {
    setCategorias(await categoriaApi.getAll());
    setProductos(await productoApi.getAll());
    setPedidos(await pedidoApi.getAll());
  }

  useEffect(() => {
    cargarDatos();
  }, []);

  async function crearCategoria(e: FormEvent) {
    e.preventDefault();
    await categoriaApi.create(catForm);
    setCatForm({ nombre: "", descripcion: "", imagenUrl: "" });
    cargarDatos();
  }

  async function crearProducto(e: FormEvent) {
    e.preventDefault();

    await productoApi.create({
      nombre: prodForm.nombre,
      descripcion: prodForm.descripcion,
      precio: Number(prodForm.precio),
      stock: Number(prodForm.stock),
      disponible: true,
      imagenUrl: prodForm.imagenUrl,
      categoriaId: Number(prodForm.categoriaId),
    });

    setProdForm({
      nombre: "",
      descripcion: "",
      precio: "",
      stock: "",
      imagenUrl: "",
      categoriaId: "",
    });

    cargarDatos();
  }

  async function eliminarCategoria(id: number) {
    if (confirm("¿Eliminar categoría?")) {
      await categoriaApi.remove(id);
      cargarDatos();
    }
  }

  async function eliminarProducto(id: number) {
    if (confirm("¿Eliminar producto?")) {
      await productoApi.remove(id);
      cargarDatos();
    }
  }

  async function cambiarEstado(id: number, estado: EstadoPedido) {
    await pedidoApi.updateStatus(id, estado);
    cargarDatos();
  }

  return (
    <main className="p-6">
      <h1 className="text-3xl font-bold mb-6">Panel de administración</h1>

      <section className="grid grid-cols-1 md:grid-cols-3 gap-4 mb-8">
        <div className="bg-white p-4 rounded shadow">
          <h3 className="font-bold">Categorías</h3>
          <p className="text-2xl">{categorias.length}</p>
        </div>

        <div className="bg-white p-4 rounded shadow">
          <h3 className="font-bold">Productos</h3>
          <p className="text-2xl">{productos.length}</p>
        </div>

        <div className="bg-white p-4 rounded shadow">
          <h3 className="font-bold">Pedidos</h3>
          <p className="text-2xl">{pedidos.length}</p>
        </div>
      </section>

      <section className="bg-white p-4 rounded shadow mb-8">
        <h2 className="text-2xl font-bold mb-3">Nueva categoría</h2>

        <form onSubmit={crearCategoria} className="grid grid-cols-1 md:grid-cols-4 gap-3">
          <input className="input" placeholder="Nombre" value={catForm.nombre} onChange={(e) => setCatForm({ ...catForm, nombre: e.target.value })} />
          <input className="input" placeholder="Descripción" value={catForm.descripcion} onChange={(e) => setCatForm({ ...catForm, descripcion: e.target.value })} />
          <input className="input" placeholder="URL imagen" value={catForm.imagenUrl} onChange={(e) => setCatForm({ ...catForm, imagenUrl: e.target.value })} />
          <button className="btn">Guardar</button>
        </form>

        <div className="mt-4">
          {categorias.map((cat) => (
            <div key={cat.id} className="flex justify-between border-b py-2">
              <span>{cat.nombre}</span>
              <button className="text-red-600" onClick={() => eliminarCategoria(cat.id)}>
                Eliminar
              </button>
            </div>
          ))}
        </div>
      </section>

      <section className="bg-white p-4 rounded shadow mb-8">
        <h2 className="text-2xl font-bold mb-3">Nuevo producto</h2>

        <form onSubmit={crearProducto} className="grid grid-cols-1 md:grid-cols-3 gap-3">
          <input className="input" placeholder="Nombre" value={prodForm.nombre} onChange={(e) => setProdForm({ ...prodForm, nombre: e.target.value })} />
          <input className="input" placeholder="Descripción" value={prodForm.descripcion} onChange={(e) => setProdForm({ ...prodForm, descripcion: e.target.value })} />
          <input className="input" placeholder="Precio" value={prodForm.precio} onChange={(e) => setProdForm({ ...prodForm, precio: e.target.value })} />
          <input className="input" placeholder="Stock" value={prodForm.stock} onChange={(e) => setProdForm({ ...prodForm, stock: e.target.value })} />
          <input className="input" placeholder="URL imagen" value={prodForm.imagenUrl} onChange={(e) => setProdForm({ ...prodForm, imagenUrl: e.target.value })} />

          <select className="input" value={prodForm.categoriaId} onChange={(e) => setProdForm({ ...prodForm, categoriaId: e.target.value })}>
            <option value="">Seleccionar categoría</option>
            {categorias.map((cat) => (
              <option key={cat.id} value={cat.id}>
                {cat.nombre}
              </option>
            ))}
          </select>

          <button className="btn">Guardar producto</button>
        </form>

        <div className="mt-4">
          {productos.map((prod) => (
            <div key={prod.id} className="flex justify-between border-b py-2">
              <span>
                {prod.nombre} - ${prod.precio} - Stock: {prod.stock}
              </span>
              <button className="text-red-600" onClick={() => eliminarProducto(prod.id)}>
                Eliminar
              </button>
            </div>
          ))}
        </div>
      </section>

      <section className="bg-white p-4 rounded shadow">
        <h2 className="text-2xl font-bold mb-3">Gestión de pedidos</h2>

        {pedidos.map((pedido) => (
          <div key={pedido.id} className="border-b py-4">
            <h3 className="font-bold">Pedido #{pedido.id}</h3>
            <p>Cliente: {pedido.usuario.nombre} {pedido.usuario.apellido}</p>
            <p>Total: ${pedido.total}</p>
            <p>Estado actual: {pedido.estado}</p>

            <select
              className="input max-w-xs mt-2"
              value={pedido.estado}
              onChange={(e) => cambiarEstado(pedido.id, e.target.value as EstadoPedido)}
            >
              <option value="PENDIENTE">PENDIENTE</option>
              <option value="EN_PREPARACION">EN_PREPARACION</option>
              <option value="ENTREGADO">ENTREGADO</option>
              <option value="CANCELADO">CANCELADO</option>
            </select>
          </div>
        ))}
      </section>
    </main>
  );
}