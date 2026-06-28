import { useEffect, useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import { productoApi } from "../api";
import { useCart } from "../context/CartContext";
import type { Producto } from "../types";

export default function ProductDetailPage() {
const { id } = useParams();
const [producto, setProducto] = useState<Producto | null>(null);
const [cantidad, setCantidad] = useState(1);
const [mensaje, setMensaje] = useState("");
const { addToCart } = useCart();
const navigate = useNavigate();

useEffect(() => {
    if (id) productoApi.getById(Number(id)).then(setProducto);
}, [id]);

if (!producto) return <p className="p-6">Cargando producto...</p>;

function agregar() {
    if (!producto) return;

    if (!producto.disponible || producto.stock <= 0) {
    setMensaje("El producto no está disponible");
    return;
    }

    if (cantidad > producto.stock) {
    setMensaje("La cantidad supera el stock disponible");
    return;
    }

    addToCart(producto, cantidad);
    setMensaje("Producto agregado al carrito");
}

return (
    <main className="p-6 max-w-4xl mx-auto bg-white mt-6 rounded shadow">
    <img src={producto.imagenUrl} className="w-full h-80 object-cover rounded" />

    <h1 className="text-3xl font-bold mt-4">{producto.nombre}</h1>
    <p className="text-slate-600">{producto.descripcion}</p>
    <p className="text-2xl text-red-600 font-bold mt-2">${producto.precio}</p>
    <p>Stock disponible: {producto.stock}</p>

    <div className="flex gap-3 mt-4">
        <input
            className="input max-w-24"
            type="number"
            min="1"
            value={cantidad}
            onChange={(e) => setCantidad(Number(e.target.value))}
        />

        <button className="btn" onClick={agregar}>
            Agregar al carrito
        </button>

        <button className="btn-secondary" onClick={() => navigate("/")}>
            Volver
        </button>
    </div>

        {mensaje && <p className="mt-4 font-bold">{mensaje}</p>}
    </main>
    );
}