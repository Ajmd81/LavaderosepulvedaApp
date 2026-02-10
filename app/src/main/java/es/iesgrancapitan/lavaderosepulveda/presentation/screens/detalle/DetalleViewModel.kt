package es.iesgrancapitan.lavaderosepulveda.presentation.screens.detalle

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import es.iesgrancapitan.lavaderosepulveda.domain.model.Cita
import es.iesgrancapitan.lavaderosepulveda.domain.repository.CitaRepository
import es.iesgrancapitan.lavaderosepulveda.util.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel para la pantalla de detalle de cita
 */
@HiltViewModel
class DetalleViewModel @Inject constructor(
    private val repository: CitaRepository,
    private val reminderScheduler: es.iesgrancapitan.lavaderosepulveda.util.ReminderScheduler
) : ViewModel() {

    private val _citaState = MutableStateFlow<DetalleState>(DetalleState.Loading)
    val citaState: StateFlow<DetalleState> = _citaState.asStateFlow()

    /**
     * Cargar detalle de una cita
     */
    fun cargarCita(citaId: Long) {
        viewModelScope.launch {
            _citaState.value = DetalleState.Loading
            
            when (val result = repository.obtenerCitaPorId(citaId)) {
                is Resource.Success -> {
                    _citaState.value = DetalleState.Success(result.data!!)
                }
                is Resource.Error -> {
                    _citaState.value = DetalleState.Error(result.message ?: "Error desconocido")
                }
                else -> {}
            }
        }
    }

    /**
     * Cancelar cita
     */
    fun cancelarCita(citaId: Long, onSuccess: () -> Unit) {
        viewModelScope.launch {
            when (repository.cancelarCita(citaId)) {
                is Resource.Success -> {
                    // Cancelar recordatorios programados
                    reminderScheduler.cancelReminders(citaId)
                    onSuccess()
                }
                is Resource.Error -> {
                    _citaState.value = DetalleState.Error("Error al cancelar la cita")
                }
                else -> {}
            }
        }
    }
}

/**
 * Estados del detalle de cita
 */
sealed class DetalleState {
    object Loading : DetalleState()
    data class Success(val cita: Cita) : DetalleState()
    data class Error(val message: String) : DetalleState()
}
