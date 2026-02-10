package es.iesgrancapitan.lavaderosepulveda.domain.repository

import es.iesgrancapitan.lavaderosepulveda.domain.model.Cita
import es.iesgrancapitan.lavaderosepulveda.domain.model.TipoLavado
import es.iesgrancapitan.lavaderosepulveda.util.Resource
import kotlinx.coroutines.flow.Flow
import java.time.LocalDateTime

/**
 * Interfaz del repositorio de citas
 * Define las operaciones disponibles para manejar citas
 */
interface CitaRepository {

    /**
     * Obtener citas por teléfono del cliente
     */
    fun obtenerCitasPorTelefono(telefono: String): Flow<Resource<List<Cita>>>

    /**
     * Obtener historial de citas (pasadas)
     */
    fun obtenerHistorialCitas(telefono: String): Flow<List<Cita>>

    /**
     * Obtener citas futuras
     */
    fun obtenerCitasFuturas(telefono: String): Flow<List<Cita>>

    /**
     * Obtener una cita específica por ID
     */
    suspend fun obtenerCitaPorId(id: Long): Resource<Cita>

    /**
     * Crear una nueva cita
     */
    suspend fun crearCita(cita: Cita): Resource<Cita>

    /**
     * Actualizar una cita existente
     */
    suspend fun actualizarCita(cita: Cita): Resource<Cita>

    /**
     * Cancelar una cita
     */
    suspend fun cancelarCita(id: Long): Resource<Unit>

    /**
     * Obtener tipos de lavado disponibles
     */
    suspend fun obtenerTiposLavado(): Resource<List<TipoLavado>>

    /**
    * Obtener horarios disponibles para una fecha específica
    */
    suspend fun obtenerHorariosDisponibles(fecha: java.time.LocalDate): Resource<List<String>>
    
    /**
     * Obtener disponibilidad de citas por día para un rango de fechas
     * Retorna un mapa de fecha -> número de horarios disponibles
     */
    suspend fun obtenerDisponibilidadMensual(
        fechaInicio: java.time.LocalDate,
        fechaFin: java.time.LocalDate
    ): Resource<Map<java.time.LocalDate, Int>>

    /**
     * Clasificar vehículo y obtener servicios disponibles
     */
    suspend fun clasificarVehiculo(modeloVehiculo: String): Resource<Pair<String, List<String>>>
    
    /**
     * Sincronizar citas locales con el servidor
     */
    suspend fun sincronizarCitas()
}
