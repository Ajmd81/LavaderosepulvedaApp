package es.iesgrancapitan.lavaderosepulveda.presentation.splash

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.ImageLoader
import coil.compose.rememberAsyncImagePainter
import coil.decode.GifDecoder
import coil.decode.ImageDecoderDecoder
import coil.request.ImageRequest
import es.iesgrancapitan.lavaderosepulveda.MainActivity
import es.iesgrancapitan.lavaderosepulveda.R
import es.iesgrancapitan.lavaderosepulveda.presentation.theme.LavaderoSepulvedaTheme
import kotlinx.coroutines.delay

/**
 * Splash Screen con logo animado
 * Se muestra mientras la aplicación se inicializa
 */
@SuppressLint("CustomSplashScreen")
class SplashActivity : ComponentActivity() {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        setContent {
            LavaderoSepulvedaTheme {
                SplashScreen {
                    // Navegar a MainActivity después de la animación
                    startActivity(Intent(this@SplashActivity, MainActivity::class.java))
                    finish()
                }
            }
        }
    }
}

/**
 * Pantalla de splash con logo animado
 */
@Composable
fun SplashScreen(
    onAnimationFinished: () -> Unit
) {
    val context = LocalContext.current
    var alpha by remember { mutableFloatStateOf(0f) }
    
    // Configurar ImageLoader para GIFs
    val imageLoader = ImageLoader.Builder(context)
        .components {
            if (android.os.Build.VERSION.SDK_INT >= 28) {
                add(ImageDecoderDecoder.Factory())
            } else {
                add(GifDecoder.Factory())
            }
        }
        .build()
    
    // Crear request para el GIF
    val request = ImageRequest.Builder(context)
        .data(R.drawable.logo_animado)
        .build()
    
    // Painter para el logo animado
    val painter = rememberAsyncImagePainter(
        model = request,
        imageLoader = imageLoader
    )
    
    // Efecto para controlar la duración del splash y animación
    LaunchedEffect(Unit) {
        // Fade in del logo
        for (i in 0..20) {
            alpha = i / 20f
            delay(25)
        }
        
        // Esperar 3 segundos para que se vea la animación completa
        delay(3000)
        
        // Fade out
        for (i in 20 downTo 0) {
            alpha = i / 20f
            delay(25)
        }
        
        onAnimationFinished()
    }
    
    // UI del Splash Screen
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black), // Fondo negro como en tu GIF
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painter,
            contentDescription = "Logo Lavadero Sepúlveda",
            modifier = Modifier
                .size(300.dp)
                .padding(32.dp)
                .graphicsLayer(alpha = alpha),
            contentScale = ContentScale.Fit
        )
    }
}
