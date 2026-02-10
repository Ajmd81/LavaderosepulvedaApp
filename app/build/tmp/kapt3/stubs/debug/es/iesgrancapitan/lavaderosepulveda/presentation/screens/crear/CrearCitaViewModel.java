package es.iesgrancapitan.lavaderosepulveda.presentation.screens.crear;

import androidx.lifecycle.ViewModel;
import dagger.hilt.android.lifecycle.HiltViewModel;
import es.iesgrancapitan.lavaderosepulveda.domain.model.Cita;
import es.iesgrancapitan.lavaderosepulveda.domain.model.TipoLavado;
import es.iesgrancapitan.lavaderosepulveda.domain.repository.CitaRepository;
import es.iesgrancapitan.lavaderosepulveda.util.Resource;
import kotlinx.coroutines.flow.StateFlow;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0011J\u000e\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0011J\u000e\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0011J\u000e\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u0011J\b\u0010\u001d\u001a\u00020\u000fH\u0002J\u0010\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010!\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0011H\u0002J\u0006\u0010\"\u001a\u00020\u000fJ\u0006\u0010#\u001a\u00020\u000fJ\u0006\u0010$\u001a\u00020\u000fJ\u000e\u0010%\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020 J\u000e\u0010&\u001a\u00020\u000f2\u0006\u0010\'\u001a\u00020\u0011J\u000e\u0010(\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\u0011R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006*"}, d2 = {"Les/iesgrancapitan/lavaderosepulveda/presentation/screens/crear/CrearCitaViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Les/iesgrancapitan/lavaderosepulveda/domain/repository/CitaRepository;", "reminderScheduler", "Les/iesgrancapitan/lavaderosepulveda/util/ReminderScheduler;", "(Les/iesgrancapitan/lavaderosepulveda/domain/repository/CitaRepository;Les/iesgrancapitan/lavaderosepulveda/util/ReminderScheduler;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Les/iesgrancapitan/lavaderosepulveda/presentation/screens/crear/CrearCitaUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "actualizarMatriculaVehiculo", "", "matricula", "", "actualizarModeloVehiculo", "modelo", "actualizarNombreCliente", "nombre", "actualizarObservaciones", "observaciones", "cambiarMes", "nuevoMes", "Ljava/time/YearMonth;", "cargarDatosIniciales", "telefono", "cargarDisponibilidadMensual", "cargarHorariosDisponibles", "fecha", "Ljava/time/LocalDate;", "clasificarVehiculo", "crearCita", "mesAnterior", "mesSiguiente", "seleccionarFecha", "seleccionarHora", "hora", "seleccionarTipoLavado", "tipoLavadoId", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class CrearCitaViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final es.iesgrancapitan.lavaderosepulveda.domain.repository.CitaRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final es.iesgrancapitan.lavaderosepulveda.util.ReminderScheduler reminderScheduler = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<es.iesgrancapitan.lavaderosepulveda.presentation.screens.crear.CrearCitaUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<es.iesgrancapitan.lavaderosepulveda.presentation.screens.crear.CrearCitaUiState> uiState = null;
    
    @javax.inject.Inject()
    public CrearCitaViewModel(@org.jetbrains.annotations.NotNull()
    es.iesgrancapitan.lavaderosepulveda.domain.repository.CitaRepository repository, @org.jetbrains.annotations.NotNull()
    es.iesgrancapitan.lavaderosepulveda.util.ReminderScheduler reminderScheduler) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<es.iesgrancapitan.lavaderosepulveda.presentation.screens.crear.CrearCitaUiState> getUiState() {
        return null;
    }
    
    public final void cargarDatosIniciales(@org.jetbrains.annotations.NotNull()
    java.lang.String telefono) {
    }
    
    public final void seleccionarTipoLavado(@org.jetbrains.annotations.NotNull()
    java.lang.String tipoLavadoId) {
    }
    
    public final void seleccionarFecha(@org.jetbrains.annotations.NotNull()
    java.time.LocalDate fecha) {
    }
    
    private final void cargarHorariosDisponibles(java.time.LocalDate fecha) {
    }
    
    public final void seleccionarHora(@org.jetbrains.annotations.NotNull()
    java.lang.String hora) {
    }
    
    public final void actualizarObservaciones(@org.jetbrains.annotations.NotNull()
    java.lang.String observaciones) {
    }
    
    public final void cambiarMes(@org.jetbrains.annotations.NotNull()
    java.time.YearMonth nuevoMes) {
    }
    
    public final void mesAnterior() {
    }
    
    public final void mesSiguiente() {
    }
    
    private final void cargarDisponibilidadMensual() {
    }
    
    public final void actualizarNombreCliente(@org.jetbrains.annotations.NotNull()
    java.lang.String nombre) {
    }
    
    public final void actualizarMatriculaVehiculo(@org.jetbrains.annotations.NotNull()
    java.lang.String matricula) {
    }
    
    public final void actualizarModeloVehiculo(@org.jetbrains.annotations.NotNull()
    java.lang.String modelo) {
    }
    
    private final void clasificarVehiculo(java.lang.String modelo) {
    }
    
    public final void crearCita() {
    }
}