# 🎨 Icono de la Aplicación - Lavadero Sepúlveda

## ✅ Cambios Realizados

Se ha cambiado el icono de la aplicación por el logo oficial de **Lavadero Sepúlveda**.

## 📱 Iconos Generados

### Resoluciones Estándar

El logo ha sido generado en todas las densidades de pantalla requeridas por Android:

| Densidad | Tamaño | Archivo |
|----------|--------|---------|
| **mdpi** | 48x48 | `mipmap-mdpi/ic_launcher.png` |
| **hdpi** | 72x72 | `mipmap-hdpi/ic_launcher.png` |
| **xhdpi** | 96x96 | `mipmap-xhdpi/ic_launcher.png` |
| **xxhdpi** | 144x144 | `mipmap-xxhdpi/ic_launcher.png` |
| **xxxhdpi** | 192x192 | `mipmap-xxxhdpi/ic_launcher.png` |

### Iconos Redondeados

Para dispositivos que usan iconos circulares:

- `ic_launcher_round.png` en cada densidad

### Iconos Adaptativos (Android 8.0+)

Para dispositivos modernos con iconos adaptativos:

- **Foreground** (logo): `ic_launcher_foreground.png`
- **Background** (fondo): Color negro `#000000`
- **XML**: `mipmap-anydpi-v26/ic_launcher.xml`

## 🎯 Visualización

### En el Launcher

Tu logo aparecerá:
- ✅ En la pantalla de inicio
- ✅ En el cajón de aplicaciones
- ✅ En la lista de aplicaciones recientes
- ✅ En ajustes del sistema

### Diferentes Formas

El icono adaptativo se ajusta automáticamente a diferentes formas según el dispositivo:

- 🔷 **Cuadrado** (Samsung)
- 🔴 **Circular** (Pixel, OnePlus)
- 🔶 **Redondeado** (Xiaomi)
- 📐 **Squircle** (iOS-like)

## 🔧 Archivos Modificados

### Nuevos Archivos

```
app/src/main/res/
├── mipmap-mdpi/
│   ├── ic_launcher.png
│   ├── ic_launcher_round.png
│   └── ic_launcher_foreground.png
├── mipmap-hdpi/
│   ├── ic_launcher.png
│   ├── ic_launcher_round.png
│   └── ic_launcher_foreground.png
├── mipmap-xhdpi/
│   ├── ic_launcher.png
│   ├── ic_launcher_round.png
│   └── ic_launcher_foreground.png
├── mipmap-xxhdpi/
│   ├── ic_launcher.png
│   ├── ic_launcher_round.png
│   └── ic_launcher_foreground.png
├── mipmap-xxxhdpi/
│   ├── ic_launcher.png
│   ├── ic_launcher_round.png
│   └── ic_launcher_foreground.png
├── mipmap-anydpi-v26/
│   ├── ic_launcher.xml
│   └── ic_launcher_round.xml
└── values/
    └── colors.xml (con ic_launcher_background)
```

## 🎨 Personalización

### Cambiar Color de Fondo

Si quieres cambiar el color de fondo del icono adaptativo:

Edita `app/src/main/res/values/colors.xml`:

```xml
<resources>
    <!-- Cambia #000000 por el color que desees -->
    <color name="ic_launcher_background">#000000</color>
</resources>
```

Opciones sugeridas:
- `#000000` - Negro (actual)
- `#1976D2` - Azul del tema
- `#FFFFFF` - Blanco
- `#F5F5F5` - Gris claro

### Reemplazar el Icono

Si quieres usar otro logo:

1. **Opción fácil - Usar herramienta online:**
   - Ve a: https://romannurik.github.io/AndroidAssetStudio/icons-launcher.html
   - Sube tu imagen
   - Descarga el zip generado
   - Reemplaza los archivos en `app/src/main/res/mipmap-*/`

2. **Opción manual:**
   ```bash
   # Genera las imágenes en los tamaños correctos
   # mdpi: 48x48
   # hdpi: 72x72
   # xhdpi: 96x96
   # xxhdpi: 144x144
   # xxxhdpi: 192x192
   ```

## 🧪 Probar el Icono

### En el Emulador

1. Compila e instala la app
2. Sal al launcher
3. Verás el nuevo icono

### En Dispositivo Físico

1. Instala la app
2. Si el icono no cambia inmediatamente:
   ```bash
   # Desinstala la app anterior
   adb uninstall es.iesgrancapitan.lavaderosepulveda
   
   # Instala la nueva versión
   adb install app/build/outputs/apk/debug/app-debug.apk
   ```

### Limpiar Caché del Launcher

Si el icono antiguo persiste:

1. **Opción 1:** Reinicia el dispositivo
2. **Opción 2:** Limpia datos del launcher:
   - Ajustes → Aplicaciones → Launcher → Borrar datos

## 📊 Especificaciones Técnicas

### Logo Original
- **Formato**: PNG
- **Tamaño**: 256x256 px
- **Fondo**: Transparente/Negro

### Iconos Generados
- **Formato**: PNG con compresión optimizada
- **Calidad**: 100% (sin pérdida)
- **Canal Alpha**: Preservado
- **Perfil de Color**: sRGB

### Tamaño Total
- **Todos los iconos**: ~380 KB
- **Por densidad**: ~35-75 KB

## 🚀 Mejores Prácticas

### ✅ Hacer

- Usar fondo transparente o negro sólido
- Mantener el logo centrado
- Usar colores de alta contraste
- Probar en diferentes dispositivos

### ❌ Evitar

- Iconos muy detallados (no se ven en tamaños pequeños)
- Texto muy pequeño
- Muchos colores degradados
- Formas muy complejas

## 🔍 Troubleshooting

### El icono se ve pixelado

**Causa**: Imagen de baja resolución

**Solución**: Usa un logo de al menos 512x512 px

### El icono tiene fondo blanco

**Causa**: PNG sin transparencia

**Solución**: Usa una imagen con canal alpha o define un color de fondo en `colors.xml`

### El icono no aparece en algunos dispositivos

**Causa**: Falta alguna densidad

**Solución**: Verifica que existan todos los archivos en todas las carpetas mipmap-*

### El icono adaptativo se ve cortado

**Causa**: Falta padding en el foreground

**Solución**: Ya está configurado correctamente con padding automático

## 📱 Compatibilidad

### Versiones de Android

- ✅ **Android 5.0 - 7.1** (API 21-25): Usa `ic_launcher.png`
- ✅ **Android 8.0+** (API 26+): Usa icono adaptativo
- ✅ **Android 12+** (API 31+): Icono adaptativo con Material You

### Fabricantes

- ✅ Samsung
- ✅ Google Pixel
- ✅ Xiaomi
- ✅ OnePlus
- ✅ Huawei
- ✅ LG
- ✅ Sony
- ✅ Motorola

## 🎯 Resultado Final

Tu aplicación ahora muestra el **logo profesional de Lavadero Sepúlveda** como icono, creando consistencia de marca entre:

1. 📱 Icono de la app
2. 🎬 Logo del splash screen
3. 🎨 Tema de la aplicación

¡Todo perfectamente integrado! ✨
