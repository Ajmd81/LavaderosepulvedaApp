package es.iesgrancapitan.lavaderosepulveda.presentation.screens.citas

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import es.iesgrancapitan.lavaderosepulveda.domain.model.Cita
import es.iesgrancapitan.lavaderosepulveda.domain.repository.CitaRepository
import es.iesgrancapitan.lavaderosepulveda.util.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel para la pantalla de lista de citas
 */
@HiltViewModel
class CitasViewModel @Inject constructor(
    private val repository: CitaRepository
) : ViewModel() {

    private val _citasState = MutableStateFlow<CitasState>(CitasState.Loading)
    val citasState: StateFlow<CitasState> = _citasState.asStateFlow()

    private val _telefonoCliente = MutableStateFlow("")
    val telefonoCliente: StateFlow<String> = _telefonoCliente.asStateFlow()

    /**
     * Cargar citas del cliente por teléfono
     */
    fun cargarCitas(telefono: String) {
        if (telefono.isBlank()) {
            _citasState.value = CitasState.Error("Por favor ingresa tu número de teléfono")
            return
        }

        _telefonoCliente.value = telefono
        
        viewModelScope.launch {
            repository.obtenerCitasPorTelefono(telefono).collectLatest { resource ->
                _citasState.value = when (resource) {
                    is Resource.Loading -> {
                        resource.data?.let { CitasState.Success(it) } ?: CitasState.Loading
                    }
                    is Resource.Success -> {
                        CitasState.Success(resource.data ?: emptyList())
                    }
                    is Resource.Error -> {
                        CitasState.Error(
                            message = resource.message ?: "Error desconocido",
                            data = resource.data
                        )
                    }
                }
            }
        }
    }

    /**
     * Cancelar una cita
     */
    fun cancelarCita(citaId: Long) {
        viewModelScope.launch {
            when (val result = repository.cancelarCita(citaId)) {
                is Resource.Success -> {
                    // Recargar citas
                    cargarCitas(_telefonoCliente.value)
                }
                is Resource.Error -> {
                    _citasState.value = CitasState.Error(
                        message = result.message ?: "Error al cancelar la cita"
                    )
                }
                else -> {}
            }
        }
    }

    /**
     * Sincronizar citas con el servidor
     */
    fun sincronizarCitas() {
        viewModelScope.launch {
            repository.sincronizarCitas()
            if (_telefonoCliente.value.isNotBlank()) {
                cargarCitas(_telefonoCliente.value)
            }
        }
    }
}

/**
 * Estados de la pantalla de citas
 */
sealed class CitasState {
    object Loading : CitasState()
    data class Success(val citas: List<Cita>) : CitasState()
    data class Error(val message: String, val data: List<Cita>? = null) : CitasState()
}
