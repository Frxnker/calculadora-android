# 🧮 Calculadora Científica Android

Calculadora científica moderna desarrollada con Kotlin y Jetpack Compose. Incluye operaciones básicas, funciones científicas avanzadas y un diseño elegante con gradientes púrpura.

## ✨ Características

### Operaciones Básicas
- ➕ Suma, resta, multiplicación, división
- 🔢 Números decimales
- 📐 Cambio de signo (+/-) y porcentaje (%)
- ⌫ Función de retroceso

### Funciones Científicas
- 📊 **Trigonométricas:** sin, cos, tan (con modos DEG/RAD)
- 🔢 **Potencias:** x², raíz cuadrada (√)
- 📈 **Logaritmos:** ln (logaritmo natural), log (logaritmo base 10)
- ⚡ **Exponenciales:** e^x
- 🎯 **Constantes:** π (pi), e (número de Euler)

### Diseño y UX
- 🎨 Gradiente moderno púrpura/azul
- ✨ Animaciones suaves y feedback háptico
- 📱 Interfaz compacta con funciones científicas integradas
- 🌙 Tema oscuro elegante
- 💫 Efectos visuales y transiciones fluidas

## 🛠️ Tecnologías

- **Lenguaje:** Kotlin
- **UI Framework:** Jetpack Compose
- **Arquitectura:** MVVM (Model-View-ViewModel)
- **Gestión de estado:** StateFlow
- **Build System:** Gradle (Kotlin DSL)
- **Min SDK:** 26 (Android 8.0)
- **Target SDK:** 36 (Android 15)
- **Compile SDK:** 36

## 📦 Dependencias principales

```kotlin
- androidx.core:core-ktx:1.17.0
- androidx.lifecycle:lifecycle-runtime-ktx
- androidx.activity:activity-compose:1.11.0
- androidx.compose.material3
- androidx.lifecycle:lifecycle-viewmodel-compose:2.9.4
```

## 🚀 Instalación

1. Clona el repositorio:
```bash
git clone https://github.com/Frxnker/calculadora-android.git
```

2. Abre el proyecto en Android Studio

3. Espera a que Gradle sincronice las dependencias

4. Ejecuta la app en un emulador o dispositivo físico (Android 8.0+)

## 📱 Interfaz

La calculadora presenta un diseño científico completo:
- **Display con gradiente** que muestra la operación actual
- **Funciones científicas integradas** en dos filas compactas
- **Botones redondeados** con colores distintivos:
  - Operadores en púrpura (#560bad)
  - Números en azul oscuro (#3d405b)
  - Funciones especiales en rosa/fucsia
  - Igual en azul brillante (#3a86ff)
  - Funciones científicas en cyan (#00d2ff)

## 📂 Estructura del proyecto

```
app/src/main/java/com/example/calculadora/
├── MainActivity.kt              # Actividad principal
├── CalculatorViewModel.kt       # Lógica de negocio y operaciones
├── CalculatorScreen.kt          # UI con Compose
└── ui/theme/                    # Configuración de tema
    ├── Color.kt
    ├── Theme.kt
    └── Type.kt
```

## 🎯 Funcionalidades Detalladas

### Operaciones Matemáticas
- ➕ Suma
- ➖ Resta
- ✖️ Multiplicación
- ➗ División

### Funciones Científicas
- **sin, cos, tan** - Funciones trigonométricas
- **√** - Raíz cuadrada
- **x²** - Cuadrado
- **ln** - Logaritmo natural
- **log** - Logaritmo base 10
- **e^x** - Exponencial
- **π** - Constante Pi (3.14159...)
- **e** - Número de Euler (2.71828...)

### Modos y Configuración
- **DEG/RAD** - Alterna entre grados y radianes para funciones trigonométricas
- **Feedback háptico** - Vibración al presionar botones
- **Animaciones** - Transiciones suaves en el display y botones

## 🏗️ Arquitectura

El proyecto sigue el patrón **MVVM (Model-View-ViewModel)**:

- **Model:** `CalculatorState` - Estado de la calculadora con valores, operaciones y configuración
- **ViewModel:** `CalculatorViewModel` - Lógica de negocio, operaciones matemáticas y científicas
- **View:** `CalculatorScreen` - UI construida con Jetpack Compose usando Material 3

### Manejo de Estado
```kotlin
data class CalculatorState(
    val displayValue: String,
    val operation: String?,
    val previousValue: Double?,
    val waitingForOperand: Boolean,
    val isScientificMode: Boolean,
    val isDegreeMode: Boolean
)
```

## 🎨 Paleta de Colores

- **Fondo:** Gradiente púrpura oscuro (#0f0c29 → #302b63 → #24243e)
- **Display:** Gradiente azul oscuro (#1f1c2c → #2a2545)
- **Botones números:** #3d405b
- **Botones operadores:** #560bad
- **Botón igual:** #3a86ff
- **Funciones científicas:** #2d3142 con texto cyan (#00d2ff)
- **Botones especiales:** Rosa/Fucsia (#f72585, #b5179e, #7209b7)

## 📄 Licencia

Este proyecto es de código abierto y está disponible bajo la licencia MIT.

## 👨‍💻 Autor

**Frxnker**
- GitHub: [@Frxnker](https://github.com/Frxnker)

---

⭐ Si te gusta este proyecto, ¡dale una estrella en GitHub!
