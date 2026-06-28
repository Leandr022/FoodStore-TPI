import { useEffect, useState } from "react";
import { pedidoApi } from "../api";
import { useAuth } from "../context/AuthContext";
import type { Pedido } from "../types";

export default function OrdersPage() {
  const { usuario } = useAuth();
  const [pedidos, setPedidos] = useState<Pedido[]>([]);

  useEffect(() => {
    if (usuario) pedidoApi.getByUser(usuario.id).then(setPedidos);
  }, [usuario]);

  return (
    <main className="p-6 max-w-5xl mx-auto">
      <h1 className="text-3xl font-bold mb-4">Mis pedidos</h1>

      {pedidos.length === 0 ? (
        <p>No tenés pedidos realizados.</p>
      ) : (
        <div className="space-y-4">
          {pedidos.map((pedido) => (
            <div key={pedido.id} className="bg-white p-4 rounded shadow">
              <h2 className="text-xl font-bold">Pedido #{pedido.id}</h2>
              <p>Estado: <strong>{pedido.estado}</strong></p>
              <p>Total: ${pedido.total}</p>
              <p>Fecha: {new Date(pedido.fecha).toLocaleString()}</p>

              <ul className="mt-3">
                {pedido.detalles.map((d) => (
                  <li key={d.productoId}>
                    {d.productoNombre} x {d.cantidad} - ${d.subtotal}
                  </li>
                ))}
              </ul>
            </div>
          ))}
        </div>
      )}
    </main>
  );
}