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

### Pantalla 1 - Inicio (`MainActivity`), cambios para el final
* Arriba muestra un saludo **"Hola, nombre"**. `cargarDatosUsuario()` busca en Firestore el documento del usuario en la colección **usuarios**, usando su UID, y lee el campo `nombre`. Mientras carga dice *Cargando tus datos...*. Si no lo puede traer, muestra el email y un Toast de error.
* Nuevo botón **Cerrar sesión**, que llama a `signOut()` de FirebaseAuth, muestra un Toast y vuelve al Login.

Las pantallas 2 a 5 (Servicios, Detalle, Pedir turno y Pacientes felices) quedan igual que en el parcial 2. Su descripción está en `INFORME_PARCIAL_2.md`.

---

## 4. Firebase

**Proyecto:** `centro-veterinario-app`, con la app Android registrada con el paquete `com.example.centroveterinarioapp`. El archivo `google-services.json` está en la carpeta `app`.

**Dependencias:** el plugin `com.google.gms.google-services` y, con el BoM de Firebase, `firebase-auth` y `firebase-firestore`.

**Authentication:** método de acceso con **correo electrónico y contraseña**.

**Firestore:** base creada en modo de prueba, con esta estructura:

```
usuarios (colección)
 └── {uid del usuario} (documento)
      ├── nombre: "Bautista"
      └── email: "bautista@mail.com"
```

---

## 5. Requisitos de la consigna

| Requisito | Dónde está |
|---|---|
| Varias pantallas con navegación | Login, Registro, Inicio, Servicios, Detalle, Pedir turno, Pacientes felices |
| Informe con cada pantalla y su flujo | Este informe e `INFORME_PARCIAL_2.md` |
| ConstraintLayout | Raíz de todas las pantallas |
| LinearLayout vertical y horizontal | Contenedores de los formularios, barra superior y botonera del Inicio |
| Button y TextView | En todas las pantallas |
| Contenidos reales con imágenes | Servicios con fotos reales, galería de perros desde una API |
| Eventos | `setOnClickListener` en los botones, click y click largo en las listas |
| Comportamiento dinámico | Turnos agregados a la lista, saludo con el nombre del usuario |
| Pasaje de datos entre activities | Servicio elegido (Serializable) y servicio del turno (Bundle) |
| Firebase Auth (login) | `LoginActivity` y `RegistroActivity` |
| Firestore trayendo un documento | `MainActivity.cargarDatosUsuario()` lee el documento del usuario |
| Toast | Login, registro, errores, cierre de sesión |
| Strings, dimensiones y colores organizados | `strings.xml`, `dimens.xml`, `colors.xml` |
| Convención de commits | Conventional commits (`feat`, `docs`, `build`, `chore`) |
