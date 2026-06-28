import { useState } from "react";
import type { FormEvent } from "react";
import { useNavigate } from "react-router-dom";
import { authApi } from "../api";
import { useAuth } from "../context/AuthContext";

export default function RegisterPage() {
  const [form, setForm] = useState({
    nombre: "",
    apellido: "",
    email: "",
    celular: "",
    password: "",
  });

  const [error, setError] = useState("");
  const { login } = useAuth();
  const navigate = useNavigate();

  function handleChange(e: React.ChangeEvent<HTMLInputElement>) {
    setForm({ ...form, [e.target.name]: e.target.value });
  }

  async function handleSubmit(e: FormEvent) {
    e.preventDefault();
    setError("");

    try {
      const usuario = await authApi.register(form);
      login(usuario);
      navigate("/");
    } catch (err: any) {
      setError(err.message);
    }
  }

  return (
    <main className="max-w-md mx-auto mt-10 bg-white p-6 rounded shadow">
      <h1 className="text-2xl font-bold mb-4">Registro</h1>

      {error && <p className="bg-red-100 text-red-700 p-2 mb-3">{error}</p>}

      <form onSubmit={handleSubmit} className="space-y-3">
        <input className="input" name="nombre" placeholder="Nombre" onChange={handleChange} />
        <input className="input" name="apellido" placeholder="Apellido" onChange={handleChange} />
        <input className="input" name="email" placeholder="Email" onChange={handleChange} />
        <input className="input" name="celular" placeholder="Celular" onChange={handleChange} />
        <input className="input" name="password" type="password" placeholder="Contraseña" onChange={handleChange} />

        <button className="btn w-full">Crear cuenta</button>
      </form>
    </main>
  );
}