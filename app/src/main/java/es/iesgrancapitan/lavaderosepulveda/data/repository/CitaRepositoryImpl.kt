package es.iesgrancapitan.lavaderosepulveda.data.repository

import es.iesgrancapitan.lavaderosepulveda.data.local.dao.CitaDao
import es.iesgrancapitan.lavaderosepulveda.data.local.entity.toEntity
import es.iesgrancapitan.lavaderosepulveda.data.local.entity.toDomain
import es.iesgrancapitan.lavaderosepulveda.data.remote.api.LavaderoApiService
import es.iesgrancapitan.lavaderosepulveda.data.remote.dto.toCrearCitaRequest
import es.iesgrancapitan.lavaderosepulveda.data.remote.dto.toDomain
import es.iesgrancapitan.lavaderosepulveda.domain.model.Cita
import es.iesgrancapitan.lavaderosepulveda.domain.model.TipoLavado
import es.iesgrancapitan.lavaderosepulveda.domain.repository.CitaRepository
import es.iesgrancapitan.lavaderosepulveda.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import retrofit2.HttpException
import java.io.IOException
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Implementación del repositorio de citas
 * Maneja la sincronización entre la API remota y la base de datos local
 */
@Singleton
class CitaRepositoryImpl @Inject constructor(
    private val api: LavaderoApiService,
    private val citaDao: CitaDao
) : CitaRepository {

    /**
     * Obtener citas por teléfono del cliente con sincronización
     */
    override fun obtenerCitasPorTelefono(telefono: String): Flow<Resource<List<Cita>>> = flow {
        // Primero emitir estado de carga
        emit(Resource.Loading())
        
        // Intentar obtener datos del servidor primero
        try {
            val response = api.obtenerCitasPorTelefono(telefono)
            if (response.isSuccessful) {
                response.body()?.let { citasDto ->
                    val citas = citasDto.map { it.toDomain() }
                    
                    // Guardar en base de datos local
                    citaDao.insertarCitas(citas.map { it.toEntity(syncedWithServer = true) })
                    
                    emit(Resource.Success(citas))
                } ?: run {
                    // Body es null pero response es exitoso (200)
                    emit(Resource.Success(emptyList()))
                }
            } else {
                // Si falla el servidor, intentar obtener datos locales
                try {
                    val citasLocales = mutableListOf<Cita>()
                    citaDao.obtenerCitasPorTelefono(telefono).collect { entities ->
                        citasLocales.addAll(entities.map { it.toDomain() })
                    }
                    emit(Resource.Error(
                        message = "Error del servidor: ${response.code()}",
                        data = citasLocales
                    ))
                } catch (e: Exception) {
                    emit(Resource.Error(
                        message = "Error del servidor: ${response.code()}",
                        data = emptyList()
                    ))
                }
            }
        } catch (e: HttpException) {
            // Error de HTTP, cargar datos locales
            try {
                val citasLocales = mutableListOf<Cita>()
                citaDao.obtenerCitasPorTelefono(telefono).collect { entities ->
                    citasLocales.addAll(entities.map { it.toDomain() })
                }
                emit(Resource.Error(
                    message = "Error de conexión: ${e.localizedMessage}",
                    data = citasLocales
                ))
            } catch (localException: Exception) {
                emit(Resource.Error(
                    message = "Error de conexión: ${e.localizedMessage}",
                    data = emptyList()
                ))
            }
        } catch (e: IOException) {
            // Sin internet, cargar datos locales
            try {
                val citasLocales = mutableListOf<Cita>()
                citaDao.obtenerCitasPorTelefono(telefono).collect { entities ->
                    citasLocales.addAll(entities.map { it.toDomain() })
                }
                emit(Resource.Error(
                    message = "No hay conexión a internet. Mostrando datos guardados.",
                    data = citasLocales
                ))
            } catch (localException: Exception) {
                emit(Resource.Error(
                    message = "No hay conexión a internet.",
                    data = emptyList()
                ))
            }
        } catch (e: Exception) {
            // Cualquier otro error
            emit(Resource.Error(
                message = "Error inesperado: ${e.localizedMessage ?: "Error desconocido"}",
                data = emptyList()
            ))
        }
    }

    /**
     * Obtener historial de citas (pasadas)
     */
    override fun obtenerHistorialCitas(telefono: String): Flow<List<Cita>> {
        val ahora = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
        return citaDao.obtenerHistorialCitas(ahora)
            .map { entities -> entities.map { it.toDomain() } }
    }

    /**
     * Obtener citas futuras
     */
    override fun obtenerCitasFuturas(telefono: String): Flow<List<Cita>> {
        val ahora = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
        return citaDao.obtenerCitasFuturas(ahora)
            .map { entities -> entities.map { it.toDomain() } }
    }

    /**
     * Obtener una cita por ID
     */
    override suspend fun obtenerCitaPorId(id: Long): Resource<Cita> {
        return try {
            val response = api.obtenerCitaPorId(id)
            if (response.isSuccessful) {
                response.body()?.let { citaDto ->
                    val cita = citaDto.toDomain()
                    citaDao.insertarCita(cita.toEntity(syncedWithServer = true))
                    Resource.Success(cita)
                } ?: Resource.Error("Cita no encontrada")
            } else {
                // Intentar obtener de la base de datos local
                val citaLocal = citaDao.obtenerCitaPorId(id)
                citaLocal?.let {
                    Resource.Success(it.toDomain())
                } ?: Resource.Error("Cita no encontrada")
            }
        } catch (e: Exception) {
            val citaLocal = citaDao.obtenerCitaPorId(id)
            citaLocal?.let {
                Resource.Success(it.toDomain())
            } ?: Resource.Error("Error: ${e.localizedMessage}")
        }
    }

    /**
     * Crear una nueva cita
     */
    override suspend fun crearCita(cita: Cita): Resource<Cita> {
        return try {
            val request = cita.toCrearCitaRequest()
            val response = api.crearCita(request)
            
            if (response.isSuccessful) {
                response.body()?.let { citaDto ->
                    // El mapper ya convierte el ID enum a descripción legible
                    val citaCreada = citaDto.toDomain()
                    
                    // Solo preservar precio y duración si el backend los envía como 0
                    val citaFinal = if (citaCreada.precioEstimado == 0.0 || citaCreada.duracionEstimadaMinutos <= 0) {
                        citaCreada.copy(
                            precioEstimado = if (citaCreada.precioEstimado == 0.0) cita.precioEstimado else citaCreada.precioEstimado,
                            duracionEstimadaMinutos = if (citaCreada.duracionEstimadaMinutos <= 0) cita.duracionEstimadaMinutos else citaCreada.duracionEstimadaMinutos
                        )
                    } else {
                        citaCreada
                    }
                    
                    citaDao.insertarCita(citaFinal.toEntity(syncedWithServer = true))
                    Resource.Success(citaFinal)
                } ?: Resource.Error("Error al crear la cita")
            } else {
                // Intentar extraer mensaje de error del body
                val errorBody = try {
                    response.errorBody()?.string() ?: ""
                } catch (e: Exception) {
                    ""
                }
                
                val mensajeError = when {
                    errorBody.contains("tapicería", ignoreCase = true) ||
                    errorBody.contains("tapiceria", ignoreCase = true) ||
                    errorBody.contains("lunes", ignoreCase = true) ||
                    errorBody.contains("jueves", ignoreCase = true) -> {
                        // Extraer el mensaje específico si está en el error body
                        if (errorBody.contains("lunes a jueves", ignoreCase = true)) {
                            "Las limpiezas de tapicería solo se realizan de lunes a jueves a las 8:00"
                        } else {
                            "Horario no disponible para servicios de tapicería"
                        }
                    }
                    response.code() == 400 -> "Horario o servicio no disponible. Por favor verifica los datos."
                    else -> "Error del servidor: ${response.code()}"
                }
                
                Resource.Error(mensajeError)
            }
        } catch (e: Exception) {
            Resource.Error("Error: ${e.localizedMessage ?: "Error desconocido"}")
        }
    }

    /**
     * Actualizar una cita existente
     */
    override suspend fun actualizarCita(cita: Cita): Resource<Cita> {
        return try {
            val request = cita.toCrearCitaRequest()
            val response = api.actualizarCita(cita.id, request)
            
            if (response.isSuccessful) {
                response.body()?.let { citaDto ->
                    val citaActualizada = citaDto.toDomain()
                    citaDao.actualizarCita(citaActualizada.toEntity(syncedWithServer = true))
                    Resource.Success(citaActualizada)
                } ?: Resource.Error("Error al actualizar la cita")
            } else {
                Resource.Error("Error del servidor: ${response.code()}")
            }
        } catch (e: Exception) {
            Resource.Error("Error: ${e.localizedMessage ?: "Error desconocido"}")
        }
    }

    /**
     * Cancelar una cita
     */
    override suspend fun cancelarCita(id: Long): Resource<Unit> {
        return try {
            val response = api.cancelarCita(id)
            
            if (response.isSuccessful) {
                citaDao.obtenerCitaPorId(id)?.let { citaDao.eliminarCita(it) }
                Resource.Success(Unit)
            } else {
                Resource.Error("Error al cancelar: ${response.code()}")
            }
        } catch (e: Exception) {
            Resource.Error("Error: ${e.localizedMessage ?: "Error desconocido"}")
        }
    }

    /**
     * Obtener tipos de lavado disponibles
     */
    override suspend fun obtenerTiposLavado(): Resource<List<TipoLavado>> {
        return try {
            val response = api.obtenerTiposLavado()
            
            if (response.isSuccessful) {
                response.body()?.let { tiposDto ->
                    val tipos = tiposDto.map { it.toDomain() }
                    Resource.Success(tipos)
                } ?: Resource.Error("No hay tipos de lavado disponibles")
            } else {
                Resource.Error("Error del servidor: ${response.code()}")
            }
        } catch (e: Exception) {
            Resource.Error("Error: ${e.localizedMessage ?: "Error desconocido"}")
        }
    }

    /**
     * Obtener horarios disponibles para una fecha
     */
    override suspend fun obtenerHorariosDisponibles(
        fecha: java.time.LocalDate
    ): Resource<List<String>> {
        return try {
            // Probar diferentes formatos de fecha
            val formatos = listOf(
                "dd/MM/yyyy",  // Formato español: 10/02/2026
                "yyyy-MM-dd",  // Formato ISO: 2026-02-10
                "dd-MM-yyyy"   // Formato alternativo: 10-02-2026
            )
            
            var ultimoError: String? = null
            
            for (patron in formatos) {
                try {
                    val fechaStr = fecha.format(DateTimeFormatter.ofPattern(patron))
                    val response = api.obtenerHorariosDisponibles(fechaStr)
                    
                    if (response.isSuccessful) {
                        response.body()?.let { horarios ->
                            if (horarios.isNotEmpty()) {
                                return Resource.Success(horarios)
                            }
                        }
                        // Si body es null o vacío, intentar siguiente formato
                        ultimoError = "No hay horarios disponibles para $fechaStr"
                    } else if (response.code() != 400 && response.code() != 403) {
                        // Si no es 400/403, es un error real
                        return Resource.Error("Error del servidor: ${response.code()}")
                    }
                    // Si es 400/403, intentar con siguiente formato
                } catch (formatException: Exception) {
                    ultimoError = formatException.localizedMessage
                    continue
                }
            }
            
            // Si llegamos aquí, ningún formato funcionó
            Resource.Error(ultimoError ?: "No hay horarios disponibles")
            
        } catch (e: Exception) {
            Resource.Error("Error: ${e.localizedMessage ?: "Error desconocido"}")
        }
    }

    /**
     * Obtener disponibilidad de citas por día para un rango de fechas
     */
    override suspend fun obtenerDisponibilidadMensual(
        fechaInicio: java.time.LocalDate,
        fechaFin: java.time.LocalDate
    ): Resource<Map<java.time.LocalDate, Int>> {
        return try {
            val disponibilidad = mutableMapOf<java.time.LocalDate, Int>()
            var fechaActual = fechaInicio
            
            while (!fechaActual.isAfter(fechaFin)) {
                // Obtener horarios disponibles para cada día
                when (val result = obtenerHorariosDisponibles(fechaActual)) {
                    is Resource.Success -> {
                        val horarios = result.data ?: emptyList()
                        
                        // Filtrar horarios pasados si es hoy
                        val horariosFiltrados = if (fechaActual == java.time.LocalDate.now()) {
                            val horaActual = java.time.LocalTime.now()
                            horarios.filter { horarioStr ->
                                try {
                                    val horario = java.time.LocalTime.parse(horarioStr)
                                    horario.isAfter(horaActual)
                                } catch (e: Exception) {
                                    false
                                }
                            }
                        } else {
                            horarios
                        }
                        
                        // Solo contar si no está cerrado
                        if (!es.iesgrancapitan.lavaderosepulveda.util.CalendarioLaboral.estaCerrado(fechaActual)) {
                            disponibilidad[fechaActual] = horariosFiltrados.size
                        } else {
                            disponibilidad[fechaActual] = 0
                        }
                    }
                    is Resource.Error -> {
                        disponibilidad[fechaActual] = 0
                    }
                    is Resource.Loading -> {
                        // Ignorar
                    }
                }
                
                fechaActual = fechaActual.plusDays(1)
            }
            
            Resource.Success(disponibilidad)
        } catch (e: Exception) {
            Resource.Error("Error al obtener disponibilidad: ${e.localizedMessage}")
        }
    }

    /**
     * Clasificar vehículo y obtener servicios disponibles
     */
    override suspend fun clasificarVehiculo(modeloVehiculo: String): Resource<Pair<String, List<String>>> {
        return try {
            val response = api.clasificarVehiculo(modeloVehiculo)
            
            if (response.isSuccessful) {
                response.body()?.let { classification ->
                    val categoryDescription = classification.categoryDescription
                    val availableServices = classification.availableServices
                    Resource.Success(Pair(categoryDescription, availableServices))
                } ?: Resource.Error("No se pudo clasificar el vehículo")
            } else {
                Resource.Error("Error del servidor: ${response.code()}")
            }
        } catch (e: Exception) {
            Resource.Error("Error: ${e.localizedMessage ?: "Error desconocido"}")
        }
    }

    /**
     * Sincronizar citas locales con el servidor
     */
    override suspend fun sincronizarCitas() {
        try {
            val citasNoSincronizadas = citaDao.obtenerCitasNoSincronizadas()
            citasNoSincronizadas.forEach { citaEntity ->
                val cita = citaEntity.toDomain()
                if (citaEntity.id == 0L) {
                    // Es una nueva cita
                    crearCita(cita)
                } else {
                    // Es una actualización
                    actualizarCita(cita)
                }
            }
        } catch (e: Exception) {
            // Log error but don't crash
            e.printStackTrace()
        }
    }
}
