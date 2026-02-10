package es.iesgrancapitan.lavaderosepulveda.presentation.screens.detalle;

import androidx.lifecycle.ViewModel;
import dagger.hilt.android.lifecycle.HiltViewModel;
import es.iesgrancapitan.lavaderosepulveda.domain.model.Cita;
import es.iesgrancapitan.lavaderosepulveda.domain.repository.CitaRepository;
import es.iesgrancapitan.lavaderosepulveda.util.Resource;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

/**
 * ViewModel para la pantalla de detalle de cita
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013J\u000e\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2 = {"Les/iesgrancapitan/lavaderosepulveda/presentation/screens/detalle/DetalleViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Les/iesgrancapitan/lavaderosepulveda/domain/repository/CitaRepository;", "reminderScheduler", "Les/iesgrancapitan/lavaderosepulveda/util/ReminderScheduler;", "(Les/iesgrancapitan/lavaderosepulveda/domain/repository/CitaRepository;Les/iesgrancapitan/lavaderosepulveda/util/ReminderScheduler;)V", "_citaState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Les/iesgrancapitan/lavaderosepulveda/presentation/screens/detalle/DetalleState;", "citaState", "Lkotlinx/coroutines/flow/StateFlow;", "getCitaState", "()Lkotlinx/coroutines/flow/StateFlow;", "cancelarCita", "", "citaId", "", "onSuccess", "Lkotlin/Function0;", "cargarCita", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class DetalleViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final es.iesgrancapitan.lavaderosepulveda.domain.repository.CitaRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final es.iesgrancapitan.lavaderosepulveda.util.ReminderScheduler reminderScheduler = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<es.iesgrancapitan.lavaderosepulveda.presentation.screens.detalle.DetalleState> _citaState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<es.iesgrancapitan.lavaderosepulveda.presentation.screens.detalle.DetalleState> citaState = null;
    
    @javax.inject.Inject()
    public DetalleViewModel(@org.jetbrains.annotations.NotNull()
    es.iesgrancapitan.lavaderosepulveda.domain.repository.CitaRepository repository, @org.jetbrains.annotations.NotNull()
    es.iesgrancapitan.lavaderosepulveda.util.ReminderScheduler reminderScheduler) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<es.iesgrancapitan.lavaderosepulveda.presentation.screens.detalle.DetalleState> getCitaState() {
        return null;
    }
    
    /**
     * Cargar detalle de una cita
     */
    public final void cargarCita(long citaId) {
    }
    
    /**
     * Cancelar cita
     */
    public final void cancelarCita(long citaId, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onSuccess) {
    }
}