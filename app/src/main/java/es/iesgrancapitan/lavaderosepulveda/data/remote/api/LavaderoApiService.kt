package es.iesgrancapitan.lavaderosepulveda.data.remote.api

import es.iesgrancapitan.lavaderosepulveda.data.remote.dto.ApiResponse
import es.iesgrancapitan.lavaderosepulveda.data.remote.dto.CitaDto
import es.iesgrancapitan.lavaderosepulveda.data.remote.dto.CrearCitaRequest
import es.iesgrancapitan.lavaderosepulveda.data.remote.dto.TipoLavadoDto
import es.iesgrancapitan.lavaderosepulveda.data.remote.dto.VehicleClassificationResponse
import retrofit2.Response
import retrofit2.http.*

/**
 * Servicio API para comunicarse con el backend de Lavadero Sepúlveda
 */
interface LavaderoApiService {

    /**
     * Obtener todas las citas
     */
    @GET("api/citas")
    suspend fun obtenerCitas(): Response<List<CitaDto>>

    /**
     * Obtener citas por teléfono del cliente
     */
    @GET("api/citas/cliente/{telefono}")
    suspend fun obtenerCitasPorTelefono(
        @Path("telefono") telefono: String
    ): Response<List<CitaDto>>

    /**
     * Obtener una cita específica
     */
    @GET("api/citas/{id}")
    suspend fun obtenerCitaPorId(
        @Path("id") id: Long
    ): Response<CitaDto>

    /**
     * Crear una nueva cita
     */
    @POST("api/citas")
    suspend fun crearCita(
        @Body cita: CrearCitaRequest
    ): Response<CitaDto>

    /**
     * Actualizar una cita existente
     */
    @PUT("api/citas/{id}")
    suspend fun actualizarCita(
        @Path("id") id: Long,
        @Body cita: CrearCitaRequest
    ): Response<CitaDto>

    /**
     * Cancelar una cita
     */
    @DELETE("api/citas/{id}")
    suspend fun cancelarCita(
        @Path("id") id: Long
    ): Response<ApiResponse<Unit>>

    /**
     * Obtener tipos de lavado disponibles
     */
    @GET("api/tipos-lavado")
    suspend fun obtenerTiposLavado(): Response<List<TipoLavadoDto>>

    /**
     * Obtener horarios disponibles para una fecha
     */
    @GET("api/citas/horarios-disponibles")
    suspend fun obtenerHorariosDisponibles(
        @Query("fecha") fecha: String
    ): Response<List<String>>
    
    /**
     * Clasificar vehículo y obtener servicios disponibles
     */
    @GET("api/vehicle/classify")
    suspend fun clasificarVehiculo(
        @Query("model") modelo: String
    ): Response<VehicleClassificationResponse>
}
