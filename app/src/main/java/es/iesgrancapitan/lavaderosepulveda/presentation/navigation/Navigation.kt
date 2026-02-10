package es.iesgrancapitan.lavaderosepulveda.presentation.navigation

/**
 * Rutas de navegación de la aplicación
 */
sealed class Screen(val route: String) {
    object Auth : Screen("auth")
    object Citas : Screen("citas/{telefono}") {
        fun createRoute(telefono: String) = "citas/$telefono"
    }
    object CrearCita : Screen("crear_cita/{telefono}") {
        fun createRoute(telefono: String) = "crear_cita/$telefono"
    }
    object EditarCita : Screen("editar_cita/{citaId}") {
        fun createRoute(citaId: Long) = "editar_cita/$citaId"
    }
    object Detalle : Screen("detalle/{citaId}") {
        fun createRoute(citaId: Long) = "detalle/$citaId"
    }
}
