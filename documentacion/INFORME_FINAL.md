# Final - Aplicaciones Móviles

## Integrantes
* Puchernau Baffa Theo
* Revel Chion Bautista

Comisión: ACN4BV

Repositorio: https://github.com/bautirevel/final-am-acn4bv-puchernau-revel

---

## 1. Temática
Seguimos con la app de la **Veterinaria Puchernau-Chion** que armamos en los parciales. Para el final le agregamos lo que pide la consigna: **inicio de sesión y registro con Firebase Authentication** y **datos del usuario guardados y leídos desde Cloud Firestore**.

La app sigue hecha en **Java** con un enfoque **multi-activity**: cada pantalla es una Activity y la navegación se hace con Intents.

---

## 2. Mapa de pantallas y flujo de uso

```
┌──────────────┐        ┌──────────────┐
│  A. Login    │◄──────►│ B. Registro  │
└──────┬───────┘        └──────┬───────┘
       └───────────┬───────────┘
                   ▼
        ┌──────────────────────┐
        │  1. Inicio (Landing) │
        └──────────┬───────────┘
   ┌───────────────┼────────────────────┐
   ▼               ▼                    ▼
┌──────────────┐ ┌───────────────┐ ┌─────────────────────┐
│ 2. Servicios │ │ 4. Pedir turno│ │ 5. Pacientes felices│
└──────┬───────┘ └───────▲───────┘ └─────────────────────┘
       ▼                 │
┌───────────────────────┐│
│ 3. Detalle de servicio│┘
└───────────────────────┘
```

**Flujo principal:** el usuario abre la app y ve el **Login**. Si no tiene cuenta toca *No tengo cuenta, registrarme*, completa nombre, email y contraseña y la cuenta se crea en Firebase. Sus datos se guardan en Firestore. Después entra al **Inicio**, que lo saluda con el nombre traído de Firestore. Desde ahí sigue el mismo flujo del parcial 2: servicios → detalle → pedir turno, y la galería de pacientes. Con *Cerrar sesión* vuelve al Login. Si la próxima vez abre la app con la sesión iniciada, entra directo al Inicio.

---

## 3. Pantallas nuevas

### Pantalla A - Login (`LoginActivity`)
**Objetivo:** que el usuario entre con su cuenta.

**Componentes:**
* Barra superior con el nombre de la veterinaria.
* Foto descargada desde internet con **Glide**.
* Título y subtítulo (TextView).
* Campos de **email** y **contraseña** (EditText).
* Botón **Ingresar** y botón **No tengo cuenta, registrarme**.
* **ProgressBar** que aparece mientras se valida el usuario.

**Funcionamiento:**
* `validarEntrada()` revisa que el email no esté vacío y que la contraseña tenga al menos 6 caracteres. Si falta algo marca el error en el campo.
* `iniciarSesion()` llama a `signInWithEmailAndPassword` de **FirebaseAuth**. Si sale bien muestra un Toast de bienvenida y abre el Inicio. Si sale mal muestra un Toast de error.
* `mostrarCargando()` muestra la ProgressBar y deshabilita el botón mientras se espera la respuesta.
* En `onStart()` se fija si ya hay un usuario con sesión iniciada (`getCurrentUser()`) y en ese caso va directo al Inicio.

### Pantalla B - Registro (`RegistroActivity`)
**Objetivo:** crear una cuenta nueva.

**Componentes:**
* Título y subtítulo (TextView).
* Campos de **nombre**, **email** y **contraseña** (EditText).
* Botón **Registrarme** y botón **Ya tengo cuenta, iniciar sesión**.
* **ProgressBar** mientras se crea la cuenta.

**Funcionamiento:**
* `validarEntrada()` revisa los tres campos.
* `registrarUsuario()` llama a `createUserWithEmailAndPassword` de **FirebaseAuth**.
* Si la cuenta se creó, `guardarUsuario()` guarda un documento en la colección **usuarios** de **Firestore** con el nombre y el email. El id del documento es el UID del usuario.
* Cuando se guarda, muestra un Toast y abre el Inicio.
