ReadME.txt
====================================
EcoMarket SPA – Aplicación Android
====================================

📱 Descripción
--------------
EcoMarket SPA es una aplicación móvil desarrollada en **Android Studio** con **Kotlin** y **Jetpack Compose**.
Su objetivo es mostrar y gestionar productos agrícolas, como frutas, verduras, legumbres y hortalizas.

Está diseñada para simular un sistema de ventas, pedidos y pagos en un mercado sustentable.

-------------------------
🌾 Pantallas principales
-------------------------
La aplicación cuenta con las siguientes secciones:

1. **Login** → Permite acceder al sistema.
2. **Category** → Muestra las categorías de productos agrícolas.
3. **Product** → Lista los productos disponibles con nombre y precio.
4. **Order** → Permite gestionar pedidos realizados.
5. **Payment** → Simula los métodos de pago disponibles.
6. **Profile** → Muestra los datos del usuario y permite cerrar sesión.

-------------------------
🔑 Usuario de acceso
-------------------------
Usuario: **admin**  
Contraseña: **1234**

(Puedes cambiar estas credenciales en el archivo `AuthViewModel.kt`).

-------------------------
⚙️ Ejecución del proyecto
-------------------------
1. Abre el proyecto en **Android Studio (Electric Eel o superior)**.
2. Verifica que tu versión de **Kotlin sea 1.9.10 o posterior**.
3. Asegúrate de tener este permiso en tu `AndroidManifest.xml`:
   <uses-permission android:name="android.permission.INTERNET" />
4. Conecta tu celular por USB o usa un emulador Android.
5. Presiona el botón ▶️ **Run App** para ejecutar.

-------------------------
📂 Estructura principal
-------------------------
app/
 ├── MainActivity.kt           → Controla la navegación principal de la app.
 ├── viewmodel/
 │    └── AuthViewModel.kt     → Lógica de inicio y cierre de sesión.
 └── ui/screens/
      ├── category/            → Categorías de productos agrícolas.
      ├── login/               → Pantalla de acceso del usuario.
      ├── order/               → Pedidos de productos.
      ├── payment/             → Métodos de pago.
      ├── product/             → Lista de productos agrícolas.
      └── profile/             → Perfil del usuario.

-------------------------
👨‍💻 Desarrollador
-------------------------
Proyecto: **EcoMarket SPA**  
Desarrollado por: **Raimundo**  
Institución: **Duoc UC**  
Asignatura: **Desarrollo Full Stack II**  
Evaluación: **EP3 – 2025**
