package es.iesgrancapitan.lavaderosepulveda.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverter
import es.iesgrancapitan.lavaderosepulveda.domain.model.Cita
import es.iesgrancapitan.lavaderosepulveda.domain.model.EstadoCita
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

/**
 * Entidad Room para almacenar citas localmente
 */
@Entity(tableName = "citas")
data class CitaEntity(
    @PrimaryKey
    val id: Long = 0,
    val clienteNombre: String,
    val clienteTelefono: String,
    val clienteEmail: String? = null,
    val vehiculoMatricula: String,
    val vehiculoMarca: String? = null,
    val vehiculoModelo: String? = null,
    val tipoLavadoId: String,
    val tipoLavado: String,
    val precioEstimado: Double,
    val fechaHora: String, // Stored as ISO 8601 string
    val estado: String,
    val observaciones: String? = null,
    val duracionEstimadaMinutos: Int = 60,
    val fechaCreacion: String,
    val syncedWithServer: Boolean = false
)

/**
 * Conversión de CitaEntity a Cita (modelo de dominio)
 */
fun CitaEntity.toDomain(): Cita {
    return Cita(
        id = id,
        clienteNombre = clienteNombre,
        clienteTelefono = clienteTelefono,
        clienteEmail = clienteEmail,
        vehiculoMatricula = vehiculoMatricula,
        vehiculoMarca = vehiculoMarca,
        vehiculoModelo = vehiculoModelo,
        tipoLavadoId = tipoLavadoId,
        tipoLavado = tipoLavado,
        precioEstimado = precioEstimado,
        fechaHora = LocalDateTime.parse(fechaHora),
        estado = EstadoCita.fromString(estado),
        observaciones = observaciones,
        duracionEstimadaMinutos = duracionEstimadaMinutos,
        fechaCreacion = LocalDateTime.parse(fechaCreacion)
    )
}

/**
 * Conversión de Cita (modelo de dominio) a CitaEntity
 */
fun Cita.toEntity(syncedWithServer: Boolean = false): CitaEntity {
    return CitaEntity(
        id = id,
        clienteNombre = clienteNombre,
        clienteTelefono = clienteTelefono,
        clienteEmail = clienteEmail,
        vehiculoMatricula = vehiculoMatricula,
        vehiculoMarca = vehiculoMarca,
        vehiculoModelo = vehiculoModelo,
        tipoLavadoId = tipoLavadoId,
        tipoLavado = tipoLavado,
        precioEstimado = precioEstimado,
        fechaHora = fechaHora.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME),
        estado = estado.name,
        observaciones = observaciones,
        duracionEstimadaMinutos = duracionEstimadaMinutos,
        fechaCreacion = fechaCreacion.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME),
        syncedWithServer = syncedWithServer
    )
}

/**
 * TypeConverters para Room
 */
class Converters {
    @TypeConverter
    fun fromTimestamp(value: String?): LocalDateTime? {
        return value?.let { LocalDateTime.parse(it) }
    }

    @TypeConverter
    fun dateToTimestamp(date: LocalDateTime?): String? {
        return date?.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
    }
}
