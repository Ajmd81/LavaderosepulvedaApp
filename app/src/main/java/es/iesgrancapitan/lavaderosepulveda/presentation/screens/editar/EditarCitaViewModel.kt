package es.iesgrancapitan.lavaderosepulveda.presentation.screens.editar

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
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import javax.inject.Inject

@HiltViewModel
class EditarCitaViewModel @Inject constructor(
    private val repository: CitaRepository,
    private val reminderScheduler: es.iesgrancapitan.lavaderosepulveda.util.ReminderScheduler
) : ViewModel() {

    private val _uiState = MutableStateFlow(EditarCitaUiState())
    val uiState: StateFlow<EditarCitaUiState> = _uiState.asStateFlow()

    fun cargarCita(citaId: Long) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            
            when (val result = repository.obtenerCitaPorId(citaId)) {
                is Resource.Success -> {
                    val cita = result.data!!
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            citaOriginal = cita,
                            // Datos del cliente (solo lectura)
                            clienteTelefono = cita.clienteTelefono,
                            clienteNombre = cita.clienteNombre,
                            clienteEmail = cita.clienteEmail,
                            // Vehículo (solo lectura)
                            vehiculoMatricula = cita.vehiculoMatricula,
                            vehiculoMarca = cita.vehiculoMarca,
                            vehiculoModelo = cita.vehiculoModelo,
                            // Campos editables
                            fechaSeleccionada = cita.fechaHora.toLocalDate(),
                            horaSeleccionada = cita.fechaHora.format(java.time.format.DateTimeFormatter.ofPattern("HH:mm")),
                            tipoLavadoSeleccionado = cita.tipoLavadoId,
                            tipoLavadoNombre = cita.tipoLavado,
                            observaciones = cita.observaciones ?: ""
                        )
                    }
                    cargarTiposLavado()
                    cargarHorariosDisponibles(cita.fechaHora.toLocalDate())
                }
                is Resource.Error -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            error = result.message ?: "Error al cargar la cita"
                        )
                    }
                }
                is Resource.Loading -> {
                    // Ya está en loading
                }
            }
        }
    }

    private fun cargarTiposLavado() {
        viewModelScope.launch {
            when (val result = repository.obtenerTiposLavado()) {
                is Resource.Success -> {
                    _uiState.update { it.copy(tiposLavado = result.data ?: emptyList()) }
                }
                is Resource.Error -> {
                    _uiState.update { it.copy(error = "Error al cargar tipos de lavado") }
                }
                is Resource.Loading -> {
                    // No hacer nada
                }
            }
        }
    }

    fun seleccionarFecha(fecha: LocalDate) {
        _uiState.update {
            it.copy(
                fechaSeleccionada = fecha,
                horaSeleccionada = null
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
                    
                    _uiState.update { it.copy(horariosDisponibles = horariosFiltrados) }
                }
                is Resource.Error -> {
                    _uiState.update { it.copy(horariosDisponibles = emptyList()) }
                }
                is Resource.Loading -> {
                    // No hacer nada
                }
            }
        }
    }

    fun seleccionarHora(hora: String) {
        _uiState.update { it.copy(horaSeleccionada = hora, error = null) }
    }

    fun seleccionarTipoLavado(tipoLavadoId: String) {
        val tipo = _uiState.value.tiposLavado.find { it.id == tipoLavadoId }
        _uiState.update {
            it.copy(
                tipoLavadoSeleccionado = tipoLavadoId,
                tipoLavadoNombre = tipo?.descripcion ?: tipo?.nombre ?: "",
                error = null
            )
        }
    }

    fun actualizarObservaciones(observaciones: String) {
        _uiState.update { it.copy(observaciones = observaciones) }
    }

    fun guardarCambios() {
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

        // Validación de tapicerías
        if (state.tipoLavadoSeleccionado.contains("TAPICERIA", ignoreCase = true)) {
            val diaSemana = state.fechaSeleccionada.dayOfWeek
            val hora = LocalTime.parse(state.horaSeleccionada)
            
            if (diaSemana !in listOf(DayOfWeek.MONDAY, DayOfWeek.TUESDAY, DayOfWeek.WEDNESDAY, DayOfWeek.THURSDAY) ||
                hora != LocalTime.of(8, 0)) {
                _uiState.update { 
                    it.copy(error = "Las limpiezas de tapicería solo se realizan de lunes a jueves a las 8:00")
                }
                return
            }
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            val citaOriginal = state.citaOriginal!!
            val tipo = state.tiposLavado.find { it.id == state.tipoLavadoSeleccionado }
            
            val fechaHora = LocalDateTime.of(
                state.fechaSeleccionada,
                LocalTime.parse(state.horaSeleccionada)
            )

            val citaActualizada = citaOriginal.copy(
                fechaHora = fechaHora,
                tipoLavadoId = state.tipoLavadoSeleccionado!!,
                tipoLavado = tipo?.descripcion ?: tipo?.nombre ?: "",
                precioEstimado = tipo?.precio ?: citaOriginal.precioEstimado,
                duracionEstimadaMinutos = tipo?.duracionMinutos ?: citaOriginal.duracionEstimadaMinutos,
                observaciones = state.observaciones.ifBlank { null }
            )

            when (val result = repository.actualizarCita(citaActualizada)) {
                is Resource.Success -> {
                    // Reprogramar recordatorios con nueva fecha/hora
                    result.data?.let { citaActualizada ->
                        reminderScheduler.scheduleReminders(citaActualizada)
                    }
                    
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            citaGuardada = true
                        )
                    }
                }
                is Resource.Error -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            error = result.message ?: "Error al actualizar la cita"
                        )
                    }
                }
                is Resource.Loading -> {
                    // Ya está en loading
                }
            }
        }
    }

    fun resetearEstadoGuardado() {
        _uiState.update { it.copy(citaGuardada = false) }
    }
}

data class EditarCitaUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val citaGuardada: Boolean = false,
    
    // Cita original
    val citaOriginal: Cita? = null,
    
    // Datos del cliente (solo lectura)
    val clienteTelefono: String = "",
    val clienteNombre: String = "",
    val clienteEmail: String? = null,
    
    // Vehículo (solo lectura)
    val vehiculoMatricula: String = "",
    val vehiculoMarca: String? = null,
    val vehiculoModelo: String? = null,
    
    // Campos editables
    val fechaSeleccionada: LocalDate? = null,
    val horaSeleccionada: String? = null,
    val horariosDisponibles: List<String> = emptyList(),
    
    val tipoLavadoSeleccionado: String? = null,
    val tipoLavadoNombre: String = "",
    val tiposLavado: List<TipoLavado> = emptyList(),
    
    val observaciones: String = ""
)
