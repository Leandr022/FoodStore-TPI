import { useEffect, useState } from "react";
import type { Categoria, Producto } from "../types";
import { categoriaApi, productoApi } from "../api";
import ProductCard from "../components/ProductCard";


export default function HomePage() {
  const [productos, setProductos] = useState<Producto[]>([]);
  const [categorias, setCategorias] = useState<Categoria[]>([]);
  const [busqueda, setBusqueda] = useState("");
  const [categoriaId, setCategoriaId] = useState<number | "">("");

  useEffect(() => {
    productoApi.getAll().then(setProductos);
    categoriaApi.getAll().then(setCategorias);
  }, []);

  const filtrados = productos.filter((producto) => {
    const coincideNombre = producto.nombre.toLowerCase().includes(busqueda.toLowerCase());
    const coincideCategoria = categoriaId === "" || producto.categoria.id === categoriaId;
    return coincideNombre && coincideCategoria;
  });

  return (
    <main className="p-6">
      <h1 className="text-3xl font-bold mb-4">Catálogo de productos</h1>

      <div className="flex gap-3 mb-6">
        <input
          className="input"
          placeholder="Buscar producto..."
          value={busqueda}
          onChange={(e) => setBusqueda(e.target.value)}
        />

        <select
          className="input"
          value={categoriaId}
          onChange={(e) => setCategoriaId(e.target.value ? Number(e.target.value) : "")}
        >
          <option value="">Todas las categorías</option>
          {categorias.map((cat) => (
            <option key={cat.id} value={cat.id}>
              {cat.nombre}
            </option>
          ))}
        </select>
      </div>

      <p className="mb-4">Productos encontrados: {filtrados.length}</p>

      <section className="grid grid-cols-1 md:grid-cols-3 gap-5">
        {filtrados.map((producto) => (
          <ProductCard key={producto.id} producto={producto} />
        ))}
      </section>
    </main>
  );
}