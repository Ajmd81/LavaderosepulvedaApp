package es.iesgrancapitan.lavaderosepulveda.presentation.screens.citas;

import androidx.lifecycle.ViewModel;
import dagger.hilt.android.lifecycle.HiltViewModel;
import es.iesgrancapitan.lavaderosepulveda.domain.model.Cita;
import es.iesgrancapitan.lavaderosepulveda.domain.repository.CitaRepository;
import es.iesgrancapitan.lavaderosepulveda.util.Resource;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

/**
 * ViewModel para la pantalla de lista de citas
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\tJ\u0006\u0010\u0016\u001a\u00020\u0011R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r\u00a8\u0006\u0017"}, d2 = {"Les/iesgrancapitan/lavaderosepulveda/presentation/screens/citas/CitasViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Les/iesgrancapitan/lavaderosepulveda/domain/repository/CitaRepository;", "(Les/iesgrancapitan/lavaderosepulveda/domain/repository/CitaRepository;)V", "_citasState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Les/iesgrancapitan/lavaderosepulveda/presentation/screens/citas/CitasState;", "_telefonoCliente", "", "citasState", "Lkotlinx/coroutines/flow/StateFlow;", "getCitasState", "()Lkotlinx/coroutines/flow/StateFlow;", "telefonoCliente", "getTelefonoCliente", "cancelarCita", "", "citaId", "", "cargarCitas", "telefono", "sincronizarCitas", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class CitasViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final es.iesgrancapitan.lavaderosepulveda.domain.repository.CitaRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<es.iesgrancapitan.lavaderosepulveda.presentation.screens.citas.CitasState> _citasState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<es.iesgrancapitan.lavaderosepulveda.presentation.screens.citas.CitasState> citasState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> _telefonoCliente = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.lang.String> telefonoCliente = null;
    
    @javax.inject.Inject()
    public CitasViewModel(@org.jetbrains.annotations.NotNull()
    es.iesgrancapitan.lavaderosepulveda.domain.repository.CitaRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<es.iesgrancapitan.lavaderosepulveda.presentation.screens.citas.CitasState> getCitasState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getTelefonoCliente() {
        return null;
    }
    
    /**
     * Cargar citas del cliente por teléfono
     */
    public final void cargarCitas(@org.jetbrains.annotations.NotNull()
    java.lang.String telefono) {
    }
    
    /**
     * Cancelar una cita
     */
    public final void cancelarCita(long citaId) {
    }
    
    /**
     * Sincronizar citas con el servidor
     */
    public final void sincronizarCitas() {
    }
}