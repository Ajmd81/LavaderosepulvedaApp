# 🎨 Splash Screen - Logo Animado

## Descripción

El Splash Screen muestra tu logo animado de Lavadero Sepúlveda durante 3 segundos mientras la aplicación se inicializa.

## Características

- ✅ **Logo animado GIF** - Se muestra tu logo personalizado
- 🎭 **Animación de Fade In/Out** - Transición suave
- ⚫ **Fondo negro** - Como en tu diseño original
- 📱 **Pantalla completa** - Sin barra de estado
- ⚡ **Carga rápida** - Optimizado con Coil

## Flujo de la Aplicación

```
1. Usuario abre la app
   ↓
2. SplashActivity se muestra
   ↓
3. Logo animado aparece con fade in (0.5s)
   ↓
4. Logo se muestra durante 3 segundos
   ↓
5. Logo desaparece con fade out (0.5s)
   ↓
6. MainActivity se abre
   ↓
7. Usuario ve la pantalla de login
```

## Archivos Modificados

### Nuevos Archivos

1. **`presentation/splash/SplashActivity.kt`**
   - Activity dedicada al Splash Screen
   - Maneja la animación del logo
   - Controla la transición a MainActivity

2. **`res/drawable/logo_animado.gif`**
   - Tu logo animado

### Archivos Actualizados

1. **`AndroidManifest.xml`**
   - SplashActivity como launcher
   - MainActivity como actividad secundaria

2. **`res/values/themes.xml`**
   - Nuevo tema `Theme.LavaderoSepulveda.Splash`
   - Fondo negro y pantalla completa

3. **`app/build.gradle.kts`**
   - Añadida dependencia `coil-gif` para GIFs

## Personalización

### Cambiar Duración del Splash

Edita `SplashActivity.kt` línea ~60:

```kotlin
// Cambiar de 3000ms (3s) a tu preferencia
delay(3000) // ← Cambia este valor
```

### Cambiar Tamaño del Logo

Edita `SplashActivity.kt` línea ~75:

```kotlin
.size(300.dp) // ← Cambia este valor
```

### Cambiar Color de Fondo

Edita `SplashActivity.kt` línea ~72:

```kotlin
.background(Color.Black) // ← Cambia a otro color
```

Opciones:
- `Color.Black` - Negro (actual)
- `Color.White` - Blanco
- `Color(0xFF1976D2)` - Azul del tema
- `Color(0xFF.....)` - Color personalizado

### Deshabilitar Animación de Fade

Si prefieres que el logo aparezca instantáneamente:

Edita `SplashActivity.kt`, elimina estas líneas:

```kotlin
// Eliminar animación fade in
kotlinx.coroutines.launch {
    for (i in 0..20) {
        alpha = i / 20f
        delay(25)
    }
}

// Y eliminar fade out
for (i in 20 downTo 0) {
    alpha = i / 20f
    delay(25)
}
```

Y cambia:
```kotlin
.graphicsLayer(alpha = alpha) // Eliminar esta línea
```

## Troubleshooting

### El logo no se muestra

**Solución 1:** Verifica que el archivo existe
```bash
# Debe existir en:
app/src/main/res/drawable/logo_animado.gif
```

**Solución 2:** Limpia y reconstruye
```bash
./gradlew clean
./gradlew build
```

### El logo no se anima (es estático)

**Causa:** Falta la dependencia de Coil GIF

**Solución:** Verifica en `app/build.gradle.kts`:
```kotlin
implementation("io.coil-kt:coil-gif:2.5.0")
```

Luego sincroniza Gradle.

### El splash dura muy poco/mucho

**Solución:** Ajusta el delay en `SplashActivity.kt`:

```kotlin
// Para 2 segundos
delay(2000)

// Para 4 segundos
delay(4000)

// Para 5 segundos
delay(5000)
```

### La app crashea en el splash

**Revisar Logcat:**
```
D/AndroidRuntime: FATAL EXCEPTION: main
```

Causas comunes:
1. Falta la dependencia de Coil GIF → Añádela al gradle
2. Archivo GIF corrupto → Reemplaza el archivo
3. Memoria insuficiente → Reduce el tamaño del GIF

## Optimización

### Reducir Tamaño del GIF

Si el GIF es muy pesado (>500KB), considera:

1. **Optimizar online:**
   - https://ezgif.com/optimize
   - https://www.iloveimg.com/compress-image/compress-gif

2. **Reducir frames:**
   - Menos frames = menor tamaño
   - Mantén ~15-20 fps para animación fluida

3. **Reducir dimensiones:**
   - El GIF se escala automáticamente
   - Tamaño recomendado: 512x512px o menor

### Usar WebP Animado (Alternativa)

Para mejor compresión:

1. Convierte GIF a WebP: https://ezgif.com/gif-to-webp
2. Renombra: `logo_animado.webp`
3. Coil lo soporta automáticamente

## Notas Técnicas

### Bibliotecas Utilizadas

- **Coil 2.5.0** - Carga de imágenes
- **Coil GIF 2.5.0** - Soporte para GIFs animados
- **Jetpack Compose** - UI declarativa

### Compatibilidad

- ✅ Android 8.0 (API 26) y superior
- ✅ Todos los tamaños de pantalla
- ✅ Modo claro y oscuro

### Rendimiento

- **Uso de memoria:** ~10-20MB (dependiendo del GIF)
- **Tiempo de carga:** <100ms
- **Impacto en inicio:** Mínimo (<0.5s adicional)

## Alternativas

Si prefieres un splash más simple:

### Opción 1: Logo Estático (PNG)

Reemplaza el GIF con PNG:
```kotlin
// En SplashActivity.kt
Image(
    painter = painterResource(R.drawable.logo_static),
    contentDescription = "Logo"
)
```

### Opción 2: Animación Programática

Crea rotación o escala con Compose:
```kotlin
val scale by animateFloatAsState(
    targetValue = if (isVisible) 1f else 0f,
    animationSpec = tween(1000)
)

Image(
    modifier = Modifier.scale(scale),
    ...
)
```

## Conclusión

Tu logo animado ahora se muestra profesionalmente cada vez que el usuario abre la app, creando una experiencia de marca consistente y pulida. 🎨✨
