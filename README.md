# 📱 Lavadero Sepúlveda - Aplicación Móvil

Aplicación móvil moderna para Android desarrollada con las últimas tecnologías para gestión de citas del Lavadero Sepúlveda.

## 🎯 Características

- ✅ **Splash Screen animado** con logo personalizado
- ✅ **Autenticación simple** con número de teléfono
- 📅 **Consulta de citas** con historial completo
- 🔄 **Sincronización** con backend en Railway
- 💾 **Modo offline** con Room Database
- 🎨 **Material Design 3** con tema moderno
- 🌓 **Modo oscuro** automático
- 📊 **Estados de citas** visuales y claros

## 🏗️ Arquitectura

### Clean Architecture con MVVM

```
presentation/          # UI con Jetpack Compose
├── screens/
│   ├── auth/         # Pantalla de login
│   ├── citas/        # Lista de citas
│   └── detalle/      # Detalle de cita
├── components/       # Componentes reutilizables
├── theme/            # Tema Material Design 3
└── navigation/       # Navegación

domain/               # Lógica de negocio
├── model/            # Modelos de dominio
├── repository/       # Interfaces de repositorio
└── usecase/          # Casos de uso

data/                 # Capa de datos
├── local/            # Base de datos Room
│   ├── dao/
│   └── entity/
├── remote/           # API REST
│   ├── api/
│   └── dto/
└── repository/       # Implementación de repositorios

di/                   # Inyección de dependencias (Hilt)
util/                 # Utilidades
```

## 🛠️ Tecnologías Utilizadas

### Core
- **Kotlin** - Lenguaje principal
- **Jetpack Compose** - UI moderna y declarativa
- **Material Design 3** - Diseño profesional

### Arquitectura
- **MVVM** - Patrón de diseño
- **Clean Architecture** - Separación de capas
- **Hilt** - Inyección de dependencias
- **Coroutines & Flow** - Programación asíncrona

### Red y Datos
- **Retrofit** - Cliente HTTP
- **Room** - Base de datos local
- **OkHttp** - Interceptores y logging
- **Gson** - Serialización JSON

### Navegación
- **Navigation Compose** - Navegación entre pantallas

### Otras
- **Splash Screen API** - Pantalla de inicio
- **Material Icons** - Iconografía

## 📋 Requisitos

- Android Studio Hedgehog | 2023.1.1 o superior
- Android SDK 34
- Kotlin 1.9.22
- JDK 17
- Gradle 8.2.2

## 🚀 Instalación y Configuración

### 1. Clonar el repositorio (o abrir el proyecto)

```bash
# Si está en un repositorio
git clone <url-del-repositorio>
cd LavaderoSepulveda
```

### 2. Configurar la URL del Backend

Edita `app/build.gradle.kts` y actualiza la URL de tu backend en Railway:

```kotlin
buildConfigField(
    "String", 
    "BASE_URL", 
    "\"https://tu-app-railway.railway.app/\""
)
```

### 3. Sincronizar dependencias

En Android Studio:
- File → Sync Project with Gradle Files

### 4. Compilar y ejecutar

```bash
# Desde terminal
./gradlew assembleDebug
./gradlew installDebug

# O usar Android Studio
Run → Run 'app'
```

## 📱 Uso de la Aplicación

### Flujo de Usuario

0. **Splash Screen**
   - Al abrir la app, se muestra el logo animado
   - Duración: ~3 segundos
   - Transición suave a la pantalla de login

1. **Pantalla de Login**
   - Ingresar número de teléfono
   - Click en "Continuar"

2. **Lista de Citas**
   - Ver citas futuras y pasadas
   - Filtrado automático por fecha
   - Pull to refresh para actualizar
   - Click en una cita para ver detalles

3. **Detalle de Cita**
   - Ver toda la información de la cita
   - Cancelar cita (si está pendiente/confirmada)
   - Volver a la lista

### Estados de Citas

- 🟠 **Pendiente** - Cita creada pero no confirmada
- 🟢 **Confirmada** - Cita confirmada
- 🔵 **En Proceso** - Servicio en curso
- 🟦 **Completada** - Servicio finalizado
- 🔴 **Cancelada** - Cita cancelada
- ⚫ **No Asistió** - Cliente no se presentó

## 🔌 Integración con el Backend

### Endpoints utilizados

```kotlin
GET    /api/citas/cliente/{telefono}         // Obtener citas del cliente
GET    /api/citas/{id}                       // Obtener detalle de cita
POST   /api/citas                            // Crear nueva cita
PUT    /api/citas/{id}                       // Actualizar cita
DELETE /api/citas/{id}                       // Cancelar cita
GET    /api/tipos-lavado                     // Obtener tipos de lavado
GET    /api/horarios/disponibles             // Obtener horarios
```

### Formato de DTOs

```json
{
  "id": 1,
  "clienteNombre": "Juan Pérez",
  "clienteTelefono": "612345678",
  "clienteEmail": "juan@email.com",
  "vehiculoMatricula": "1234ABC",
  "vehiculoMarca": "Seat",
  "vehiculoModelo": "Ibiza",
  "tipoLavado": "Lavado Completo",
  "precioEstimado": 25.00,
  "fechaHora": "2024-02-15T10:00:00",
  "estado": "CONFIRMADA",
  "observaciones": "Limpiar bien los asientos",
  "duracionEstimadaMinutos": 60
}
```

## 💾 Base de Datos Local (Room)

La app almacena las citas localmente para:
- Funcionamiento offline
- Carga rápida de datos
- Sincronización posterior con el servidor

### Entidades

- **CitaEntity** - Almacena todas las citas consultadas

## 🎨 Personalización del Tema

### Colores Primarios

Puedes modificar los colores en `presentation/theme/Color.kt`:

```kotlin
val Primary = Color(0xFF1976D2)      // Azul principal
val Secondary = Color(0xFF00ACC1)    // Cyan/Turquesa
val Tertiary = Color(0xFFFFA726)     // Naranja acentos
```

### Tipografía

La tipografía se define en `presentation/theme/Type.kt` siguiendo Material Design 3.

## 🐛 Depuración

### Logs de Red

Los logs de Retrofit están habilitados en modo DEBUG:

```
D/OkHttp: --> GET /api/citas/cliente/612345678
D/OkHttp: <-- 200 OK (234ms)
```

### Errores Comunes

1. **Error de conexión**
   - Verificar que la URL del backend sea correcta
   - Verificar conexión a internet
   - Revisar logs de Retrofit

2. **Error 404**
   - Verificar que los endpoints coincidan con el backend
   - Revisar los logs del servidor

3. **Error de parsing JSON**
   - Verificar que los DTOs coincidan con la respuesta del servidor
   - Revisar los nombres de los campos (@SerializedName)

## 📦 Generación de APK

### Debug APK

```bash
./gradlew assembleDebug
# APK en: app/build/outputs/apk/debug/app-debug.apk
```

### Release APK (firmado)

1. Crear keystore:
```bash
keytool -genkey -v -keystore lavadero-release-key.jks \
        -keyalg RSA -keysize 2048 -validity 10000 \
        -alias lavadero
```

2. Actualizar `app/build.gradle.kts`:
```kotlin
signingConfigs {
    create("release") {
        storeFile = file("../lavadero-release-key.jks")
        storePassword = "tu_password"
        keyAlias = "lavadero"
        keyPassword = "tu_password"
    }
}
```

3. Compilar:
```bash
./gradlew assembleRelease
# APK en: app/build/outputs/apk/release/app-release.apk
```

## 🧪 Testing

```bash
# Tests unitarios
./gradlew test

# Tests de instrumentación
./gradlew connectedAndroidTest
```

## 📄 Licencia

Proyecto desarrollado para I.E.S. Gran Capitán - 2º DAM

## 👥 Equipo

- Antonio Jesús Martínez Díaz
- Rocío Zuara Jiménez
- Lorena Barea Rot

## 📞 Contacto

- Email: info@lavaderosepulveda.es
- Proyecto: Lavadero Sepúlveda

---

**Versión:** 1.0.0  
**Última actualización:** Febrero 2026
