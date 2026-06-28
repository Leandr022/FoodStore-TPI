import { createContext, useContext, useState } from "react";
import type { ReactNode } from "react";
import type { CartItem, Producto } from "../types";

interface CartContextType {
  items: CartItem[];
  addToCart: (producto: Producto, cantidad: number) => void;
  removeFromCart: (productoId: number) => void;
  clearCart: () => void;
  total: number;
  cantidadItems: number;
}

const CartContext = createContext<CartContextType | null>(null);

export function CartProvider({ children }: { children: ReactNode }) {
  const [items, setItems] = useState<CartItem[]>(() => {
    const data = localStorage.getItem("carrito");
    return data ? JSON.parse(data) : [];
  });

  function saveCart(newItems: CartItem[]) {
    setItems(newItems);
    localStorage.setItem("carrito", JSON.stringify(newItems));
  }

  function addToCart(producto: Producto, cantidad: number) {
    const existe = items.find((item) => item.producto.id === producto.id);

    let newItems: CartItem[];

    if (existe) {
      newItems = items.map((item) =>
        item.producto.id === producto.id
          ? { ...item, cantidad: item.cantidad + cantidad }
          : item
      );
    } else {
      newItems = [...items, { producto, cantidad }];
    }

    saveCart(newItems);
  }

  function removeFromCart(productoId: number) {
    saveCart(items.filter((item) => item.producto.id !== productoId));
  }

  function clearCart() {
    saveCart([]);
  }

  const total = items.reduce(
    (acc, item) => acc + item.producto.precio * item.cantidad,
    0
  );

  const cantidadItems = items.reduce((acc, item) => acc + item.cantidad, 0);

  return (
    <CartContext.Provider
      value={{ items, addToCart, removeFromCart, clearCart, total, cantidadItems }}
    >
      {children}
    </CartContext.Provider>
  );
}

export function useCart() {
  const context = useContext(CartContext);
  if (!context) throw new Error("useCart debe usarse dentro de CartProvider");
  return context;
}