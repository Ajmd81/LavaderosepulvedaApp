package es.iesgrancapitan.lavaderosepulveda.data.local.dao

import androidx.room.*
import es.iesgrancapitan.lavaderosepulveda.data.local.entity.CitaEntity
import kotlinx.coroutines.flow.Flow

/**
 * DAO para operaciones de base de datos de Citas
 */
@Dao
interface CitaDao {

    /**
     * Obtener todas las citas ordenadas por fecha
     */
    @Query("SELECT * FROM citas ORDER BY fechaHora DESC")
    fun obtenerTodasLasCitas(): Flow<List<CitaEntity>>

    /**
     * Obtener citas por teléfono del cliente
     */
    @Query("SELECT * FROM citas WHERE clienteTelefono = :telefono ORDER BY fechaHora DESC")
    fun obtenerCitasPorTelefono(telefono: String): Flow<List<CitaEntity>>

    /**
     * Obtener una cita por ID
     */
    @Query("SELECT * FROM citas WHERE id = :id")
    suspend fun obtenerCitaPorId(id: Long): CitaEntity?

    /**
     * Obtener citas futuras
     */
    @Query("SELECT * FROM citas WHERE fechaHora >= :fechaActual ORDER BY fechaHora ASC")
    fun obtenerCitasFuturas(fechaActual: String): Flow<List<CitaEntity>>

    /**
     * Obtener citas pasadas (historial)
     */
    @Query("SELECT * FROM citas WHERE fechaHora < :fechaActual ORDER BY fechaHora DESC")
    fun obtenerHistorialCitas(fechaActual: String): Flow<List<CitaEntity>>

    /**
     * Obtener citas por estado
     */
    @Query("SELECT * FROM citas WHERE estado = :estado ORDER BY fechaHora DESC")
    fun obtenerCitasPorEstado(estado: String): Flow<List<CitaEntity>>

    /**
     * Insertar una cita
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarCita(cita: CitaEntity): Long

    /**
     * Insertar múltiples citas
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarCitas(citas: List<CitaEntity>)

    /**
     * Actualizar una cita
     */
    @Update
    suspend fun actualizarCita(cita: CitaEntity)

    /**
     * Eliminar una cita
     */
    @Delete
    suspend fun eliminarCita(cita: CitaEntity)

    /**
     * Eliminar todas las citas
     */
    @Query("DELETE FROM citas")
    suspend fun eliminarTodasLasCitas()

    /**
     * Contar citas por estado
     */
    @Query("SELECT COUNT(*) FROM citas WHERE estado = :estado")
    suspend fun contarCitasPorEstado(estado: String): Int

    /**
     * Obtener citas no sincronizadas
     */
    @Query("SELECT * FROM citas WHERE syncedWithServer = 0")
    suspend fun obtenerCitasNoSincronizadas(): List<CitaEntity>

    /**
     * Marcar cita como sincronizada
     */
    @Query("UPDATE citas SET syncedWithServer = 1 WHERE id = :id")
    suspend fun marcarComoSincronizada(id: Long)
}
