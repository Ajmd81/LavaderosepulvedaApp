package es.iesgrancapitan.lavaderosepulveda.presentation.screens.crear

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import es.iesgrancapitan.lavaderosepulveda.domain.model.Cita
import es.iesgrancapitan.lavaderosepulveda.domain.model.TipoLavado
import es.iesgrancapitan.lavaderosepulveda.domain.repository.CitaRepository
import es.iesgrancapitan.lavaderosepulveda.util.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import javax.inject.Inject

@HiltViewModel
class CrearCitaViewModel @Inject constructor(
    private val repository: CitaRepository,
    private val reminderScheduler: es.iesgrancapitan.lavaderosepulveda.util.ReminderScheduler
) : ViewModel() {

    private val _uiState = MutableStateFlow(CrearCitaUiState())
    val uiState: StateFlow<CrearCitaUiState> = _uiState.asStateFlow()

    fun cargarDatosIniciales(telefono: String) {
        _uiState.update { it.copy(telefono = telefono, isLoading = true) }
        
        viewModelScope.launch {
            // Cargar tipos de lavado
            when (val result = repository.obtenerTiposLavado()) {
                is Resource.Success -> {
                    _uiState.update {
                        it.copy(
                            tiposLavado = result.data ?: emptyList(),
                            isLoading = false
                        )
                    }
                }
                is Resource.Error -> {
                    _uiState.update {
                        it.copy(
                            error = result.message,
                            isLoading = false
                        )
                    }
                }
                else -> {}
            }
            
            // Cargar disponibilidad mensual
            cargarDisponibilidadMensual()
        }
    }

    fun seleccionarTipoLavado(tipoLavadoId: String) {
        val tipo = _uiState.value.tiposLavado.find { it.id == tipoLavadoId }
        _uiState.update {
            it.copy(
                tipoLavadoSeleccionado = tipoLavadoId,
                // Usar descripción si existe, sino usar nombre
                tipoLavadoNombre = tipo?.descripcion ?: tipo?.nombre ?: "",
                error = null
            )
        }
    }

    fun seleccionarFecha(fecha: LocalDate) {
        _uiState.update {
            it.copy(
                fechaSeleccionada = fecha,
                horaSeleccionada = null,
                isLoadingHorarios = true,
                error = null
            )
        }
        
        cargarHorariosDisponibles(fecha)
    }

    private fun cargarHorariosDisponibles(fecha: LocalDate) {
        viewModelScope.launch {
            when (val result = repository.obtenerHorariosDisponibles(fecha)) {
                is Resource.Success -> {
                    val todosLosHorarios = result.data ?: emptyList()
                    
                    // Filtrar horarios pasados si es hoy
                    val horariosFiltrados = if (fecha == LocalDate.now()) {
                        val horaActual = LocalTime.now()
                        todosLosHorarios.filter { horarioStr ->
                            try {
                                val horario = LocalTime.parse(horarioStr)
                                horario.isAfter(horaActual)
                            } catch (e: Exception) {
                                false
                            }
                        }
                    } else {
                        todosLosHorarios
                    }
                    
                    // Si es hoy y no hay horarios disponibles, avanzar automáticamente a mañana
                    if (fecha == LocalDate.now() && horariosFiltrados.isEmpty() && todosLosHorarios.isNotEmpty()) {
                        // Buscar el próximo día disponible (no domingo, no festivo)
                        var proximaFecha = LocalDate.now().plusDays(1)
                        while (es.iesgrancapitan.lavaderosepulveda.util.CalendarioLaboral.estaCerrado(proximaFecha)) {
                            proximaFecha = proximaFecha.plusDays(1)
                        }
                        seleccionarFecha(proximaFecha)
                        return@launch
                    }
                    
                    _uiState.update {
                        it.copy(
                            horariosDisponibles = horariosFiltrados,
                            isLoadingHorarios = false
                        )
                    }
                }
                is Resource.Error -> {
                    _uiState.update {
                        it.copy(
                            error = result.message,
                            horariosDisponibles = emptyList(),
                            isLoadingHorarios = false
                        )
                    }
                }
                else -> {}
            }
        }
    }

    fun seleccionarHora(hora: String) {
        _uiState.update {
            it.copy(
                horaSeleccionada = hora,
                error = null
            )
        }
    }

    fun actualizarObservaciones(observaciones: String) {
        _uiState.update { it.copy(observaciones = observaciones) }
    }
    
    // Métodos para el calendario
    fun cambiarMes(nuevoMes: java.time.YearMonth) {
        _uiState.update { it.copy(mesActual = nuevoMes) }
        cargarDisponibilidadMensual()
    }
    
    fun mesAnterior() {
        cambiarMes(_uiState.value.mesActual.minusMonths(1))
    }
    
    fun mesSiguiente() {
        cambiarMes(_uiState.value.mesActual.plusMonths(1))
    }
    
    private fun cargarDisponibilidadMensual() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoadingDisponibilidad = true) }
            
            val mes = _uiState.value.mesActual
            val fechaInicio = mes.atDay(1)
            val fechaFin = mes.atEndOfMonth()
            
            when (val result = repository.obtenerDisponibilidadMensual(fechaInicio, fechaFin)) {
                is Resource.Success -> {
                    _uiState.update {
                        it.copy(
                            disponibilidadPorFecha = result.data ?: emptyMap(),
                            isLoadingDisponibilidad = false
                        )
                    }
                }
                is Resource.Error -> {
                    _uiState.update {
                        it.copy(
                            disponibilidadPorFecha = emptyMap(),
                            isLoadingDisponibilidad = false
                        )
                    }
                }
                else -> {}
            }
        }
    }

    fun actualizarNombreCliente(nombre: String) {
        _uiState.update { it.copy(nombreCliente = nombre) }
    }

    fun actualizarMatriculaVehiculo(matricula: String) {
        _uiState.update { it.copy(matriculaVehiculo = matricula) }
    }

    fun actualizarModeloVehiculo(modelo: String) {
        _uiState.update { it.copy(modeloVehiculo = modelo) }
        
        // Clasificar automáticamente cuando el usuario escribe más de 3 caracteres
        if (modelo.trim().length >= 3) {
            clasificarVehiculo(modelo.trim())
        } else {
            // Si borra el modelo, mostrar todos los tipos de lavado
            _uiState.update { 
                it.copy(
                    categoriaVehiculo = null,
                    serviciosDisponibles = emptyList()
                )
            }
        }
    }
    
    private fun clasificarVehiculo(modelo: String) {
        viewModelScope.launch {
            // Pequeño delay para evitar llamadas excesivas mientras escribe
            kotlinx.coroutines.delay(500)
            
            // Verificar que el modelo no haya cambiado durante el delay
            if (_uiState.value.modeloVehiculo.trim() == modelo) {
                when (val result = repository.clasificarVehiculo(modelo)) {
                    is Resource.Success -> {
                        val (categoria, serviciosIds) = result.data ?: return@launch
                        _uiState.update {
                            it.copy(
                                categoriaVehiculo = categoria,
                                serviciosDisponibles = serviciosIds
                            )
                        }
                    }
                    is Resource.Error -> {
                        // Si falla la clasificación, mostrar todos los servicios
                        _uiState.update {
                            it.copy(
                                categoriaVehiculo = null,
                                serviciosDisponibles = emptyList()
                            )
                        }
                    }
                    else -> {}
                }
            }
        }
    }

    fun crearCita() {
        val state = _uiState.value
        
        // Validaciones
        if (state.fechaSeleccionada == null) {
            _uiState.update { it.copy(error = "Selecciona una fecha") }
            return
        }
        if (state.horaSeleccionada == null) {
            _uiState.update { it.copy(error = "Selecciona una hora") }
            return
        }
        if (state.nombreCliente.isBlank()) {
            _uiState.update { it.copy(error = "Ingresa tu nombre completo") }
            return
        }
        if (state.modeloVehiculo.isBlank()) {
            _uiState.update { it.copy(error = "Ingresa el modelo del vehículo") }
            return
        }
        if (state.tipoLavadoSeleccionado == null) {
            _uiState.update { it.copy(error = "Selecciona un tipo de lavado") }
            return
        }
        
        // Validación de festivos y domingos
        if (es.iesgrancapitan.lavaderosepulveda.util.CalendarioLaboral.estaCerrado(state.fechaSeleccionada)) {
            val mensaje = es.iesgrancapitan.lavaderosepulveda.util.CalendarioLaboral.obtenerMensajeCierre(state.fechaSeleccionada)
            _uiState.update { it.copy(error = mensaje ?: "El lavadero está cerrado en la fecha seleccionada") }
            return
        }

        _uiState.update { it.copy(isLoading = true, error = null) }

        viewModelScope.launch {
            try {
                // Combinar fecha y hora
                val hora = LocalTime.parse(state.horaSeleccionada)
                val fechaHora = LocalDateTime.of(state.fechaSeleccionada, hora)
                
                // Obtener datos del tipo de lavado seleccionado
                val tipoSeleccionado = state.tiposLavado.find { it.id == state.tipoLavadoSeleccionado }

                // Crear objeto Cita usando el nombre ingresado por el cliente
                val nuevaCita = Cita(
                    id = 0,
                    clienteNombre = state.nombreCliente.trim(),
                    clienteTelefono = state.telefono,
                    clienteEmail = null,
                    vehiculoMatricula = state.matriculaVehiculo.trim().ifBlank { "" },
                    vehiculoMarca = null,
                    vehiculoModelo = state.modeloVehiculo,
                    tipoLavadoId = state.tipoLavadoSeleccionado ?: "",
                    tipoLavado = state.tipoLavadoNombre,
                    precioEstimado = tipoSeleccionado?.precio ?: 0.0,
                    fechaHora = fechaHora,
                    estado = es.iesgrancapitan.lavaderosepulveda.domain.model.EstadoCita.PENDIENTE,
                    observaciones = state.observaciones.ifBlank { null },
                    duracionEstimadaMinutos = tipoSeleccionado?.duracionMinutos ?: 60,
                    fechaCreacion = LocalDateTime.now()
                )

                // Enviar al repositorio
                when (val result = repository.crearCita(nuevaCita)) {
                    is Resource.Success -> {
                        // Programar recordatorios de la cita
                        result.data?.let { citaCreada ->
                            reminderScheduler.scheduleReminders(citaCreada)
                        }
                        
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                citaCreada = true,
                                error = null
                            )
                        }
                    }
                    is Resource.Error -> {
                        // Extraer mensaje específico del backend
                        val mensajeError = when {
                            result.message?.contains("tapicería", ignoreCase = true) == true ||
                            result.message?.contains("tapiceria", ignoreCase = true) == true -> 
                                "Las limpiezas de tapicería solo se realizan de lunes a jueves a las 8:00"
                            result.message?.contains("horario", ignoreCase = true) == true ->
                                result.message
                            result.message?.contains("400") == true ->
                                "Horario no disponible para este servicio"
                            else -> result.message ?: "Error al crear la cita"
                        }
                        
                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                error = mensajeError
                            )
                        }
                    }
                    else -> {}
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = "Error: ${e.message}"
                    )
                }
            }
        }
    }
}

data class CrearCitaUiState(
    val telefono: String = "",
    val clienteNombre: String = "Cliente",
    val nombreCliente: String = "", // Nombre ingresado por el cliente
    val tiposLavado: List<TipoLavado> = emptyList(),
    val tipoLavadoSeleccionado: String? = null, // String para el enum
    val tipoLavadoNombre: String = "",
    val fechaSeleccionada: LocalDate? = null,
    val horariosDisponibles: List<String> = emptyList(),
    val horaSeleccionada: String? = null,
    val modeloVehiculo: String = "", // Campo para modelo del vehículo
    val matriculaVehiculo: String = "", // Campo para matrícula (opcional)
    val categoriaVehiculo: String? = null, // Categoría detectada automáticamente
    val serviciosDisponibles: List<String> = emptyList(), // IDs de servicios filtrados
    val observaciones: String = "",
    val isLoading: Boolean = false,
    val isLoadingHorarios: Boolean = false, // Loading específico para horarios
    val error: String? = null,
    val citaCreada: Boolean = false,
    // Calendario
    val mesActual: java.time.YearMonth = java.time.YearMonth.now(),
    val disponibilidadPorFecha: Map<LocalDate, Int> = emptyMap(),
    val isLoadingDisponibilidad: Boolean = false
)
