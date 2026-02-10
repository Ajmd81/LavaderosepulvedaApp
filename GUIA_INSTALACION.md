# 📱 Guía de Instalación - Lavadero Sepúlveda Mobile

## Requisitos Previos

### Software Necesario

1. **Android Studio** (Hedgehog 2023.1.1 o superior)
   - Descargar desde: https://developer.android.com/studio
   
2. **JDK 17**
   - Android Studio lo incluye, pero puedes verificar con:
   ```bash
   java -version
   ```

3. **Android SDK 34**
   - Se instala automáticamente con Android Studio

## Paso 1: Abrir el Proyecto

1. Abre Android Studio
2. Click en **"Open"**
3. Navega hasta la carpeta `LavaderoSepulveda`
4. Click en **"OK"**
5. Espera a que Gradle sincronice (puede tardar algunos minutos)

## Paso 2: Configurar la URL del Backend

### Opción A: Configuración Manual

Edita el archivo `app/build.gradle.kts`:

```kotlin
buildConfigField(
    "String", 
    "BASE_URL", 
    "\"https://lavadero-sepulveda-production.up.railway.app/\""
)
```

Reemplaza la URL con la de tu backend en Railway.

### Opción B: Usando BuildConfig

Si prefieres usar variables de entorno:

1. Crea `local.properties` en la raíz del proyecto
2. Añade:
```properties
backend.url=https://tu-backend.railway.app/
```

3. Modifica `app/build.gradle.kts`:
```kotlin
val backendUrl = project.findProperty("backend.url") as String? 
    ?: "https://lavadero-sepulveda-production.up.railway.app/"

buildConfigField("String", "BASE_URL", "\"${backendUrl}\"")
```

## Paso 3: Sincronizar el Proyecto

1. En Android Studio, click en:
   ```
   File → Sync Project with Gradle Files
   ```

2. Espera a que termine la sincronización

3. Si hay errores:
   - Verifica la conexión a internet
   - Click en **"Try Again"**
   - Si persiste, limpia: `Build → Clean Project`

## Paso 4: Ejecutar en Emulador

### Crear un Emulador

1. Click en **"Device Manager"** (icono de teléfono)
2. Click en **"Create Device"**
3. Selecciona **"Pixel 6"** (recomendado)
4. Click **"Next"**
5. Selecciona **"Tiramisu (API 33)"** o superior
6. Click **"Next"** y luego **"Finish"**

### Ejecutar la App

1. Selecciona el emulador en la barra superior
2. Click en el botón **"Run"** (▶️) o presiona `Shift + F10`
3. Espera a que compile y se instale
4. La app se abrirá automáticamente

## Paso 5: Ejecutar en Dispositivo Físico

### Habilitar Depuración USB

1. En tu dispositivo Android:
   - Ir a **Ajustes**
   - **Acerca del teléfono**
   - Toca **"Número de compilación"** 7 veces
   - Vuelve a **Ajustes**
   - Busca **"Opciones de desarrollador"**
   - Activa **"Depuración USB"**

### Conectar el Dispositivo

1. Conecta tu dispositivo por USB
2. Autoriza la depuración USB en tu dispositivo
3. En Android Studio, selecciona tu dispositivo
4. Click en **"Run"**

## Paso 6: Verificar la Instalación

### Prueba Rápida

1. Abre la app
2. Deberías ver la pantalla de login con el logo
3. Ingresa un número de teléfono (ej: `612345678`)
4. Click en **"Continuar"**
5. Deberías ver la pantalla de citas (vacía o con datos)

### Verificar Conexión al Backend

1. Abre **Logcat** en Android Studio
2. Filtra por: `OkHttp`
3. Deberías ver logs como:
   ```
   D/OkHttp: --> GET /api/citas/cliente/612345678
   D/OkHttp: <-- 200 OK (234ms)
   ```

## Solución de Problemas Comunes

### Error: "SDK location not found"

**Solución:**
1. Crea `local.properties` en la raíz
2. Añade (ajusta la ruta según tu sistema):
```properties
sdk.dir=/Users/tu-usuario/Library/Android/sdk
# Windows: C\:\\Users\\tu-usuario\\AppData\\Local\\Android\\Sdk
# Linux: /home/tu-usuario/Android/Sdk
```

### Error: "Failed to resolve: com.google.dagger:hilt..."

**Solución:**
```bash
# Limpia y reconstruye
./gradlew clean
./gradlew build
```

### Error: "Cleartext HTTP traffic not permitted"

**Solución:**
Ya está configurado en el `AndroidManifest.xml`:
```xml
android:usesCleartextTraffic="true"
```

Si no funciona, verifica que la URL empiece con `https://`

### La app se cierra al abrir

**Verificar logs:**
1. Abre **Logcat**
2. Selecciona **"Error"** en el filtro
3. Busca la excepción
4. Típicamente será:
   - Error de conexión → Verifica la URL
   - Error de parsing → Verifica los DTOs
   - Crash en Hilt → Limpia y reconstruye

### No se ven las citas

**Posibles causas:**
1. El teléfono no existe en la base de datos
   - Verifica con el backend que el número exista
   
2. Error de conexión
   - Verifica los logs de red en Logcat
   - Prueba la URL del backend en un navegador
   
3. Error de parsing
   - Verifica que los DTOs coincidan con el backend

## Generar APK de Prueba

### Debug APK (para pruebas)

```bash
# Desde terminal
./gradlew assembleDebug

# La APK estará en:
# app/build/outputs/apk/debug/app-debug.apk
```

### Instalar APK manualmente

```bash
# Asegúrate de que el dispositivo esté conectado
adb install app/build/outputs/apk/debug/app-debug.apk
```

## Configuración Avanzada

### Cambiar Colores del Tema

Edita `presentation/theme/Color.kt`:

```kotlin
val Primary = Color(0xFF1976D2)      // Tu color primario
val Secondary = Color(0xFF00ACC1)    // Tu color secundario
```

### Cambiar Nombre de la App

Edita `app/src/main/res/values/strings.xml`:

```xml
<string name="app_name">Tu Nombre</string>
```

### Cambiar Icono de la App

1. Genera iconos en: https://romannurik.github.io/AndroidAssetStudio/
2. Descarga el zip
3. Reemplaza los archivos en:
   - `app/src/main/res/mipmap-*/`

## Próximos Pasos

Una vez instalada la app:

1. ✅ Prueba el flujo completo de autenticación
2. ✅ Verifica que se carguen las citas
3. ✅ Prueba abrir el detalle de una cita
4. ✅ Verifica el modo offline (desactiva internet y abre la app)
5. ✅ Prueba la sincronización (botón de refresh)

## Recursos Adicionales

- **Documentación de Jetpack Compose**: https://developer.android.com/jetpack/compose
- **Documentación de Hilt**: https://developer.android.com/training/dependency-injection/hilt-android
- **Material Design 3**: https://m3.material.io/

## Soporte

Si encuentras problemas:

1. Revisa el README.md
2. Consulta los logs en Logcat
3. Verifica la configuración del backend
4. Contacta al equipo: info@lavaderosepulveda.es

---

¡Éxito con tu proyecto! 🚀
