# Food Store - Sistema de Gestión de Pedidos de Comida

## Descripción del proyecto

Food Store es una aplicación web full stack desarrollada como Trabajo Práctico Integrador de Programación 3.

El sistema permite gestionar pedidos de comida mediante dos perfiles principales:

* **ADMIN**: puede administrar categorías, productos y pedidos.
* **USUARIO**: puede registrarse, iniciar sesión, navegar el catálogo, agregar productos al carrito, confirmar pedidos y consultar el estado de sus compras.

---

## Tecnologías utilizadas

### Backend

* Java 21
* Spring Boot
* Spring Data JPA
* Hibernate
* H2 Database
* Gradle
* Lombok
* Validaciones con Jakarta Validation

### Frontend

* React
* TypeScript
* Vite
* Tailwind CSS
* React Router
* Context API
* LocalStorage

---

## Estructura del proyecto

```text
FoodStore-TPI
│
├── backend
│   └── foodstore
│
├── frontend
│   └── foodstore-frontend
│
├── README.md
│
└── Documentacion.pdf
```

---

## Funcionalidades principales

### Usuario

* Registro de usuario.
* Inicio de sesión.
* Visualización del catálogo de productos.
* Búsqueda de productos.
* Filtro por categoría.
* Vista de detalle de producto.
* Agregado de productos al carrito.
* Confirmación de pedidos.
* Consulta de pedidos realizados.

### Administrador

* Inicio de sesión como administrador.
* Gestión de categorías.
* Gestión de productos.
* Visualización de pedidos.
* Cambio de estado de pedidos.

---

## Usuarios de prueba

### Administrador

```text
Email: admin@foodstore.com
Contraseña: admin123
```

### Usuario

```text
Email: juan@email.com 
Contraseña: usuario123
```

---

## Ejecución del Backend

Abrir una terminal en la carpeta del backend:

```bash
cd backend/foodstore
```

Ejecutar el proyecto:

```bash
./gradlew bootRun
```

En Windows también se puede ejecutar:

```bash
gradlew.bat bootRun
```

El backend queda disponible en:

```text
http://localhost:8080
```

---


## Endpoints principales del Backend

### Autenticación

```text
POST /api/auth/login
POST /api/auth/register
```

### Categorías

```text
GET    /api/categories
POST   /api/categories
PUT    /api/categories/{id}
DELETE /api/categories/{id}
```

### Productos

```text
GET    /api/products
GET    /api/products/{id}
POST   /api/products
PUT    /api/products/{id}
DELETE /api/products/{id}
```

### Pedidos

```text
GET   /api/orders
GET   /api/orders/user/{usuarioId}
POST  /api/orders
PATCH /api/orders/{id}/status
```

---

## Ejecución del Frontend

Abrir una terminal en la carpeta del frontend:

```bash
cd frontend/foodstore-frontend
```

Instalar dependencias:

```bash
npm install
```

Ejecutar el frontend:

```bash
npm run dev
```

El frontend queda disponible en:

```text
http://localhost:5173
```

---

## Flujo de uso recomendado

### Flujo del Usuario

1. Iniciar sesión como usuario.
2. Navegar el catálogo de productos.
3. Buscar o filtrar productos.
4. Ingresar al detalle de un producto.
5. Agregar productos al carrito.
6. Confirmar el pedido.
7. Consultar el pedido en la sección “Mis pedidos”.

### Flujo del Administrador

1. Iniciar sesión como administrador.
2. Ingresar al panel de administración.
3. Crear o eliminar categorías.
4. Crear o eliminar productos.
5. Visualizar pedidos realizados.
6. Cambiar el estado de los pedidos.

---

## Video demostrativo

Enlace al video:

```text
https://youtu.be/dUoWrS8Tr40
```

---

## Documentación

El archivo de documentación se encuentra en la raíz del proyecto:

```text
Trabajo Practico Integrador - Programacion 3.pdf
```

---

## Consideraciones

Este proyecto fue desarrollado con fines educativos.

La autenticación implementada es básica y utiliza localStorage en el frontend. No se implementó JWT ni seguridad avanzada, ya que el objetivo principal del trabajo es demostrar la integración full stack entre React, Spring Boot y una base de datos relacional.

---

## Autor

```text
Leandro Santagada
Tecnicatura Universitaria en Programación
Programación 3
```
