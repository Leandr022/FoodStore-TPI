import { Link, useNavigate } from "react-router-dom";
import { useAuth } from "../context/AuthContext";
import { useCart } from "../context/CartContext";

export default function Navbar() {
  const { usuario, logout } = useAuth();
  const { cantidadItems } = useCart();
  const navigate = useNavigate();

  function cerrarSesion() {
    logout();
    navigate("/login");
  }

  return (
    <nav className="bg-slate-900 text-white p-4 flex justify-between items-center">
      <Link to="/" className="text-xl font-bold">
        Food Store
      </Link>

      <div className="flex gap-4 items-center">
        {usuario && <span>{usuario.nombre} ({usuario.rol})</span>}

        <Link to="/">Catálogo</Link>

        {usuario?.rol === "USUARIO" && (
          <>
            <Link to="/cart">Carrito ({cantidadItems})</Link>
            <Link to="/orders">Mis pedidos</Link>
          </>
        )}

        {usuario?.rol === "ADMIN" && <Link to="/admin">Panel Admin</Link>}

        {usuario ? (
          <button onClick={cerrarSesion} className="btn-secondary">
            Salir
          </button>
        ) : (
          <Link to="/login">Ingresar</Link>
        )}
      </div>
    </nav>
  );
}