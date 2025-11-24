# 🧮 Calculadora Android

Calculadora Android moderna desarrollada con Kotlin y Jetpack Compose. Incluye operaciones básicas, funciones adicionales y diseño minimalista estilo iOS con tema oscuro.

## ✨ Características

- ➕ Operaciones básicas: suma, resta, multiplicación, división
- 🔢 Funciones adicionales: porcentaje (%), cambio de signo (+/-)
- 🎨 Diseño moderno estilo iOS con tema oscuro
- 📱 Interfaz intuitiva y responsive
- ⚡ Arquitectura MVVM con ViewModel
- 🚀 Jetpack Compose para UI moderna

## 🛠️ Tecnologías

- **Lenguaje:** Kotlin
- **UI Framework:** Jetpack Compose
- **Arquitectura:** MVVM (Model-View-ViewModel)
- **Gestión de estado:** StateFlow
- **Build System:** Gradle (Kotlin DSL)
- **Min SDK:** 24 (Android 7.0)
- **Target SDK:** 35 (Android 15)

## 📦 Dependencias principales

```kotlin
- androidx.core:core-ktx
- androidx.lifecycle:lifecycle-runtime-ktx
- androidx.activity:activity-compose
- androidx.compose.material3
- androidx.lifecycle:lifecycle-viewmodel-compose
```

## 🚀 Instalación

1. Clona el repositorio:
```bash
git clone https://github.com/Frxnker/calculadora-android.git
```

2. Abre el proyecto en Android Studio

3. Espera a que Gradle sincronice las dependencias

4. Ejecuta la app en un emulador o dispositivo físico

## 📱 Capturas de pantalla

La calculadora presenta un diseño limpio y moderno con:
- Display amplio para visualizar números
- Botones circulares con colores distintivos
- Operadores en naranja (#FF9F0A)
- Números en gris oscuro (#505050)
- Funciones especiales en gris claro (#A5A5A5)

## 📂 Estructura del proyecto

```
app/src/main/java/com/example/calculadora/
├── MainActivity.kt              # Actividad principal
├── CalculatorViewModel.kt       # Lógica de negocio
├── CalculatorScreen.kt          # UI con Compose
└── ui/theme/                    # Configuración de tema
    ├── Color.kt
    ├── Theme.kt
    └── Type.kt
```

## 🎯 Funcionalidades

### Operaciones básicas
- ➕ Suma
- ➖ Resta
- ✖️ Multiplicación
- ➗ División

### Funciones especiales
- **%** - Calcula el porcentaje del número actual
- **+/-** - Cambia el signo del número
- **C** - Limpia la pantalla y reinicia
- **.** - Añade decimales

## 🏗️ Arquitectura

El proyecto sigue el patrón **MVVM (Model-View-ViewModel)**:

- **Model:** `CalculatorState` - Estado de la calculadora
- **ViewModel:** `CalculatorViewModel` - Lógica de negocio y manejo de operaciones
- **View:** `CalculatorScreen` - UI construida con Jetpack Compose

## 📄 Licencia

Este proyecto es de código abierto y está disponible bajo la licencia MIT.

## 👨‍💻 Autor

**Frxnker**
- GitHub: [@Frxnker](https://github.com/Frxnker)

---

⭐ Si te gusta este proyecto, ¡dale una estrella en GitHub!
