import { useState } from "react";
import type { FormEvent } from "react";
import { Link, useNavigate } from "react-router-dom";
import { authApi } from "../api";
import { useAuth } from "../context/AuthContext";

export default function LoginPage() {
  const [email, setEmail] = useState("admin@foodstore.com");
  const [password, setPassword] = useState("admin123");
  const [error, setError] = useState("");
  const { login } = useAuth();
  const navigate = useNavigate();

  async function handleSubmit(e: FormEvent) {
    e.preventDefault();
    setError("");

    try {
      const usuario = await authApi.login(email, password);
      login(usuario);
      navigate(usuario.rol === "ADMIN" ? "/admin" : "/");
    } catch (err: any) {
      setError(err.message);
    }
  }

  return (
    <main className="max-w-md mx-auto mt-10 bg-white p-6 rounded shadow">
      <h1 className="text-2xl font-bold mb-4">Iniciar sesión</h1>

      {error && <p className="bg-red-100 text-red-700 p-2 mb-3">{error}</p>}

      <form onSubmit={handleSubmit} className="space-y-3">
        <input className="input" value={email} onChange={(e) => setEmail(e.target.value)} />
        <input className="input" type="password" value={password} onChange={(e) => setPassword(e.target.value)} />

        <button className="btn w-full">Ingresar</button>
      </form>

      <p className="mt-4">
        ¿No tenés cuenta? <Link className="text-red-600" to="/register">Registrarse</Link>
      </p>
    </main>
  );
}