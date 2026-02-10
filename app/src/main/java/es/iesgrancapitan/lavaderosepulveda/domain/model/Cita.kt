package es.iesgrancapitan.lavaderosepulveda.domain.model

import java.time.LocalDateTime

/**
 * Modelo de dominio para una Cita
 * Representa una cita en el sistema del lavadero
 */
data class Cita(
    val id: Long = 0,
    val clienteNombre: String,
    val clienteTelefono: String,
    val clienteEmail: String? = null,
    val vehiculoMatricula: String,
    val vehiculoMarca: String? = null,
    val vehiculoModelo: String? = null,
    val tipoLavadoId: String, // ID del tipo de lavado (enum del backend)
    val tipoLavado: String, // Nombre descriptivo del tipo de lavado
    val precioEstimado: Double,
    val fechaHora: LocalDateTime,
    val estado: EstadoCita = EstadoCita.PENDIENTE,
    val observaciones: String? = null,
    val duracionEstimadaMinutos: Int = 60,
    val fechaCreacion: LocalDateTime = LocalDateTime.now()
)

/**
 * Estados posibles de una cita
 */
enum class EstadoCita(val displayName: String, val color: String) {
    PENDIENTE("Pendiente", "#FFA726"),
    CONFIRMADA("Confirmada", "#66BB6A"),
    EN_PROCESO("En Proceso", "#42A5F5"),
    COMPLETADA("Completada", "#26A69A"),
    CANCELADA("Cancelada", "#EF5350"),
    NO_ASISTIO("No Asistió", "#78909C");

    companion object {
        fun fromString(value: String): EstadoCita {
            return entries.find { it.name.equals(value, ignoreCase = true) } ?: PENDIENTE
        }
    }
}

/**
 * Tipos de lavado disponibles
 */
data class TipoLavado(
    val id: String, // ID es un enum string del backend
    val nombre: String,
    val descripcion: String?,
    val precio: Double,
    val duracionMinutos: Int
)
