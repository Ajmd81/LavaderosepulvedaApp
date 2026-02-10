package es.iesgrancapitan.lavaderosepulveda

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.core.content.ContextCompat
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import dagger.hilt.android.AndroidEntryPoint
import es.iesgrancapitan.lavaderosepulveda.presentation.navigation.Screen
import es.iesgrancapitan.lavaderosepulveda.presentation.screens.auth.AuthScreen
import es.iesgrancapitan.lavaderosepulveda.presentation.screens.citas.CitasScreen
import es.iesgrancapitan.lavaderosepulveda.presentation.screens.crear.CrearCitaScreen
import es.iesgrancapitan.lavaderosepulveda.presentation.screens.detalle.DetalleScreen
import es.iesgrancapitan.lavaderosepulveda.presentation.screens.editar.EditarCitaScreen
import es.iesgrancapitan.lavaderosepulveda.presentation.theme.LavaderoSepulvedaTheme

/**
 * Actividad principal de la aplicación
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    
    // Launcher para solicitar permisos de notificaciones
    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        // Manejo del resultado del permiso
        if (!isGranted) {
            // Podríamos mostrar un diálogo explicando por qué necesitamos el permiso
        }
    }
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Solicitar permiso de notificaciones en Android 13+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }
        
        setContent {
            LavaderoSepulvedaTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

/**
 * Navegación principal de la aplicación
 */
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Auth.route
    ) {
        // Pantalla de autenticación
        composable(route = Screen.Auth.route) {
            AuthScreen(
                onAuthSuccess = { telefono ->
                    navController.navigate(Screen.Citas.createRoute(telefono)) {
                        popUpTo(Screen.Auth.route) { inclusive = true }
                    }
                }
            )
        }

        // Pantalla de lista de citas
        composable(
            route = Screen.Citas.route,
            arguments = listOf(
                navArgument("telefono") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val telefono = backStackEntry.arguments?.getString("telefono") ?: ""
            
            CitasScreen(
                telefono = telefono,
                onCitaClick = { citaId ->
                    navController.navigate(Screen.Detalle.createRoute(citaId))
                },
                onCrearCita = {
                    navController.navigate(Screen.CrearCita.createRoute(telefono))
                },
                onLogout = {
                    navController.navigate(Screen.Auth.route) {
                        popUpTo(Screen.Auth.route) { inclusive = true }
                    }
                },
                onEditCita = { citaId ->
                    navController.navigate(Screen.EditarCita.createRoute(citaId))
                }
            )
        }

        // Pantalla de crear cita
        composable(
            route = Screen.CrearCita.route,
            arguments = listOf(
                navArgument("telefono") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val telefono = backStackEntry.arguments?.getString("telefono") ?: ""
            
            CrearCitaScreen(
                telefono = telefono,
                onNavigateBack = {
                    navController.navigateUp()
                }
            )
        }

        // Pantalla de detalle de cita
        composable(
            route = Screen.Detalle.route,
            arguments = listOf(
                navArgument("citaId") { type = NavType.LongType }
            )
        ) { backStackEntry ->
            val citaId = backStackEntry.arguments?.getLong("citaId") ?: 0L
            
            DetalleScreen(
                citaId = citaId,
                onBackClick = {
                    navController.navigateUp()
                },
                onEditClick = { id ->
                    navController.navigate(Screen.EditarCita.createRoute(id))
                }
            )
        }
        
        // Pantalla de editar cita
        composable(
            route = Screen.EditarCita.route,
            arguments = listOf(
                navArgument("citaId") { type = NavType.LongType }
            )
        ) { backStackEntry ->
            val citaId = backStackEntry.arguments?.getLong("citaId") ?: 0L
            
            EditarCitaScreen(
                citaId = citaId,
                onNavigateBack = {
                    navController.navigateUp()
                }
            )
        }
    }
}
