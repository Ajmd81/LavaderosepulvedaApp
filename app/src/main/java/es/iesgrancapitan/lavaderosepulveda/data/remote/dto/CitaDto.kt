package es.iesgrancapitan.lavaderosepulveda.data.remote.dto

import com.google.gson.annotations.SerializedName

/**
 * DTO para recibir citas desde el backend
 */
data class CitaDto(
    @SerializedName("id")
    val id: Long = 0,
    
    @SerializedName("nombre")
    val clienteNombre: String,
    
    @SerializedName("telefono")
    val clienteTelefono: String,
    
    @SerializedName("email")
    val clienteEmail: String? = null,
    
    @SerializedName("modeloVehiculo")
    val vehiculoModelo: String? = null,
    
    @SerializedName("tipoLavado")
    val tipoLavado: String,
    
    @SerializedName("precioEstimado")
    val precioEstimado: Double? = null,
    
    // El backend envía fecha y hora por separado
    @SerializedName("fecha")
    val fecha: String, // formato: "2026-02-09"
    
    @SerializedName("hora")
    val hora: String, // formato: "08:00"
    
    @SerializedName("estado")
    val estado: String,
    
    @SerializedName("pagoAdelantado")
    val pagoAdelantado: Boolean? = false,
    
    @SerializedName("referenciaPago")
    val referenciaPago: String? = null,
    
    @SerializedName("numeroBizum")
    val numeroBizum: String? = null,
    
    @SerializedName("observaciones")
    val observaciones: String? = null,
    
    @SerializedName("duracionEstimadaMinutos")
    val duracionEstimadaMinutos: Int? = null,
    
    @SerializedName("fechaCreacion")
    val fechaCreacion: String? = null
) {
    // Campos auxiliares que no están en el JSON pero necesitamos en el dominio
    val vehiculoMatricula: String get() = "" // El backend no envía matrícula
    val vehiculoMarca: String? get() = null // El backend no envía marca
    
    /**
     * Calcula la duración estimada basada en el tipo de lavado
     * cuando el backend no la envía
     */
    fun getDuracionEstimada(): Int {
        // Si el backend envía la duración, usarla
        if (duracionEstimadaMinutos != null && duracionEstimadaMinutos > 0) {
            return duracionEstimadaMinutos
        }
        
        // Duraciones por defecto
        return when {
            tipoLavado.contains("TAPICERIA", ignoreCase = true) -> 180
            else -> 60
        }
    }
}

/**
 * DTO para crear una nueva cita
 */
data class CrearCitaRequest(
    @SerializedName("nombre")
    val nombre: String,
    
    @SerializedName("telefono")
    val telefono: String,
    
    @SerializedName("email")
    val email: String? = null,
    
    @SerializedName("matricula")
    val matricula: String? = null,
    
    @SerializedName("modeloVehiculo")
    val modeloVehiculo: String? = null,
    
    @SerializedName("tipoLavado")
    val tipoLavado: String,
    
    @SerializedName("fecha")
    val fecha: String, // formato: "2026-02-09"
    
    @SerializedName("hora")
    val hora: String, // formato: "08:00"
    
    @SerializedName("observaciones")
    val observaciones: String? = null
)

/**
 * DTO para tipos de lavado
 */
data class TipoLavadoDto(
    @SerializedName("id")
    val id: String, // El backend envía enum como string
    
    @SerializedName("nombre")
    val nombre: String,
    
    @SerializedName("descripcion")
    val descripcion: String? = null,
    
    @SerializedName("precio")
    val precio: Double,
    
    @SerializedName("duracionMinutos")
    val duracionMinutos: Int? = null // Opcional porque el backend no siempre lo envía
) {
    /**
     * Duración estimada por defecto si el backend no la envía
     * Basada en el tipo de servicio
     */
    fun getDuracionEstimada(): Int {
        // Si el backend envía la duración, usarla
        if (duracionMinutos != null && duracionMinutos > 0) {
            return duracionMinutos
        }
        
        // Duraciones por defecto
        return when {
            id.contains("TAPICERIA", ignoreCase = true) -> 180
            else -> 60
        }
    }
}


/**
 * Respuesta genérica de la API
 */
data class ApiResponse<T>(
    @SerializedName("success")
    val success: Boolean,
    
    @SerializedName("data")
    val data: T? = null,
    
    @SerializedName("message")
    val message: String? = null,
    
    @SerializedName("error")
    val error: String? = null
)

/**
 * Respuesta de clasificación de vehículo
 */
data class VehicleClassificationResponse(
    @SerializedName("category")
    val category: String,
    
    @SerializedName("categoryDescription")
    val categoryDescription: String,
    
    @SerializedName("availableServices")
    val availableServices: List<String> // Lista de IDs de TipoLavado
)
