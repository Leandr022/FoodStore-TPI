import { useState } from "react";
import type { FormEvent } from "react";
import { useNavigate } from "react-router-dom";
import { pedidoApi } from "../api";
import { useAuth } from "../context/AuthContext";
import { useCart } from "../context/CartContext";

export default function CartPage() {
  const { usuario } = useAuth();
  const { items, removeFromCart, clearCart, total } = useCart();
  const [telefono, setTelefono] = useState("");
  const [direccion, setDireccion] = useState("");
  const [notas, setNotas] = useState("");
  const [error, setError] = useState("");
  const navigate = useNavigate();

  async function confirmarPedido(e: FormEvent) {
    e.preventDefault();
    setError("");

    if (!usuario) {
      setError("Debés iniciar sesión");
      return;
    }

    if (items.length === 0) {
      setError("El carrito está vacío");
      return;
    }

    try {
      await pedidoApi.create({
        usuarioId: usuario.id,
        telefono,
        direccion,
        notas,
        formaPago: "EFECTIVO",
        detalles: items.map((item) => ({
          productoId: item.producto.id,
          cantidad: item.cantidad,
        })),
      });

      clearCart();
      navigate("/orders");
    } catch (err: any) {
      setError(err.message);
    }
  }

  return (
    <main className="p-6 max-w-5xl mx-auto">
      <h1 className="text-3xl font-bold mb-4">Carrito</h1>

      {error && <p className="bg-red-100 text-red-700 p-2 mb-3">{error}</p>}

      {items.length === 0 ? (
        <p>El carrito está vacío.</p>
      ) : (
        <>
          <div className="space-y-3">
            {items.map((item) => (
              <div key={item.producto.id} className="bg-white p-4 rounded shadow flex justify-between">
                <div>
                  <h3 className="font-bold">{item.producto.nombre}</h3>
                  <p>Cantidad: {item.cantidad}</p>
                  <p>Subtotal: ${item.producto.precio * item.cantidad}</p>
                </div>

                <button className="btn-secondary" onClick={() => removeFromCart(item.producto.id)}>
                  Eliminar
                </button>
              </div>
            ))}
          </div>

          <h2 className="text-2xl font-bold mt-6">Total: ${total}</h2>

          <form onSubmit={confirmarPedido} className="bg-white p-4 rounded shadow mt-4 space-y-3">
            <h2 className="text-xl font-bold">Datos del pedido</h2>

            <input className="input" placeholder="Teléfono" value={telefono} onChange={(e) => setTelefono(e.target.value)} />
            <input className="input" placeholder="Dirección" value={direccion} onChange={(e) => setDireccion(e.target.value)} />
            <input className="input" placeholder="Notas" value={notas} onChange={(e) => setNotas(e.target.value)} />

            <button className="btn">Confirmar pedido</button>
          </form>
        </>
      )}
    </main>
  );
}