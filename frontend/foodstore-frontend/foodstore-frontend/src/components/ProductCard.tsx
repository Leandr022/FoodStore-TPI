import { Link } from "react-router-dom";
import type { Producto } from "../types";

export default function ProductCard({ producto }: { producto: Producto }) {
    return (
    <div className="bg-white rounded-lg shadow p-4">
        <img
        src={producto.imagenUrl}
        alt={producto.nombre}
        className="w-full h-40 object-cover rounded"
        />

    <h3 className="text-xl font-bold mt-3">{producto.nombre}</h3>
    <p className="text-slate-600">{producto.descripcion}</p>
    <p className="text-red-600 font-bold mt-2">${producto.precio}</p>

    <p className="text-sm mt-1">
        Stock: {producto.stock} |{" "}
        {producto.disponible ? "Disponible" : "No disponible"}
    </p>

    <Link to={`/products/${producto.id}`} className="btn block text-center mt-3">
        Ver detalle
    </Link>
    </div>
    );
}