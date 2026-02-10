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

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b5\b\u0086\b\u0018\u00002\u00020\u0001B\u00ff\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u001a\u0012\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001d0\u001c\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0015\u00a2\u0006\u0002\u0010\u001fJ\t\u00108\u001a\u00020\u0003H\u00c6\u0003J\t\u00109\u001a\u00020\u0003H\u00c6\u0003J\t\u0010:\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u00c6\u0003J\t\u0010=\u001a\u00020\u0003H\u00c6\u0003J\t\u0010>\u001a\u00020\u0015H\u00c6\u0003J\t\u0010?\u001a\u00020\u0015H\u00c6\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010A\u001a\u00020\u0015H\u00c6\u0003J\t\u0010B\u001a\u00020\u001aH\u00c6\u0003J\t\u0010C\u001a\u00020\u0003H\u00c6\u0003J\u0015\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001d0\u001cH\u00c6\u0003J\t\u0010E\u001a\u00020\u0015H\u00c6\u0003J\t\u0010F\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010G\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010I\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\fH\u00c6\u0003J\u000f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u00c6\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0083\u0002\u0010M\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00152\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001d0\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u0015H\u00c6\u0001J\u0013\u0010N\u001a\u00020\u00152\b\u0010O\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010P\u001a\u00020\u001dH\u00d6\u0001J\t\u0010Q\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0018\u001a\u00020\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u001d\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001d0\u001c\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\'\u0010!R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010!R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0014\u001a\u00020\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010#R\u0011\u0010\u001e\u001a\u00020\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010#R\u0011\u0010\u0016\u001a\u00020\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010#R\u0011\u0010\u0010\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010!R\u0011\u0010\u0019\u001a\u00020\u001a\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u000f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u0010!R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010!R\u0011\u0010\u0013\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u0010!R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u0010,R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u0010!R\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u0010!R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u0010!R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u0010,\u00a8\u0006R"}, d2 = {"Les/iesgrancapitan/lavaderosepulveda/presentation/screens/crear/CrearCitaUiState;", "", "telefono", "", "clienteNombre", "nombreCliente", "tiposLavado", "", "Les/iesgrancapitan/lavaderosepulveda/domain/model/TipoLavado;", "tipoLavadoSeleccionado", "tipoLavadoNombre", "fechaSeleccionada", "Ljava/time/LocalDate;", "horariosDisponibles", "horaSeleccionada", "modeloVehiculo", "matriculaVehiculo", "categoriaVehiculo", "serviciosDisponibles", "observaciones", "isLoading", "", "isLoadingHorarios", "error", "citaCreada", "mesActual", "Ljava/time/YearMonth;", "disponibilidadPorFecha", "", "", "isLoadingDisponibilidad", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ZZLjava/lang/String;ZLjava/time/YearMonth;Ljava/util/Map;Z)V", "getCategoriaVehiculo", "()Ljava/lang/String;", "getCitaCreada", "()Z", "getClienteNombre", "getDisponibilidadPorFecha", "()Ljava/util/Map;", "getError", "getFechaSeleccionada", "()Ljava/time/LocalDate;", "getHoraSeleccionada", "getHorariosDisponibles", "()Ljava/util/List;", "getMatriculaVehiculo", "getMesActual", "()Ljava/time/YearMonth;", "getModeloVehiculo", "getNombreCliente", "getObservaciones", "getServiciosDisponibles", "getTelefono", "getTipoLavadoNombre", "getTipoLavadoSeleccionado", "getTiposLavado", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_debug"})
public final class CrearCitaUiState {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String telefono = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String clienteNombre = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String nombreCliente = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<es.iesgrancapitan.lavaderosepulveda.domain.model.TipoLavado> tiposLavado = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String tipoLavadoSeleccionado = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String tipoLavadoNombre = null;
    @org.jetbrains.annotations.Nullable()
    private final java.time.LocalDate fechaSeleccionada = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.String> horariosDisponibles = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String horaSeleccionada = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String modeloVehiculo = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String matriculaVehiculo = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String categoriaVehiculo = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.String> serviciosDisponibles = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String observaciones = null;
    private final boolean isLoading = false;
    private final boolean isLoadingHorarios = false;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String error = null;
    private final boolean citaCreada = false;
    @org.jetbrains.annotations.NotNull()
    private final java.time.YearMonth mesActual = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.Map<java.time.LocalDate, java.lang.Integer> disponibilidadPorFecha = null;
    private final boolean isLoadingDisponibilidad = false;
    
    public CrearCitaUiState(@org.jetbrains.annotations.NotNull()
    java.lang.String telefono, @org.jetbrains.annotations.NotNull()
    java.lang.String clienteNombre, @org.jetbrains.annotations.NotNull()
    java.lang.String nombreCliente, @org.jetbrains.annotations.NotNull()
    java.util.List<es.iesgrancapitan.lavaderosepulveda.domain.model.TipoLavado> tiposLavado, @org.jetbrains.annotations.Nullable()
    java.lang.String tipoLavadoSeleccionado, @org.jetbrains.annotations.NotNull()
    java.lang.String tipoLavadoNombre, @org.jetbrains.annotations.Nullable()
    java.time.LocalDate fechaSeleccionada, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> horariosDisponibles, @org.jetbrains.annotations.Nullable()
    java.lang.String horaSeleccionada, @org.jetbrains.annotations.NotNull()
    java.lang.String modeloVehiculo, @org.jetbrains.annotations.NotNull()
    java.lang.String matriculaVehiculo, @org.jetbrains.annotations.Nullable()
    java.lang.String categoriaVehiculo, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> serviciosDisponibles, @org.jetbrains.annotations.NotNull()
    java.lang.String observaciones, boolean isLoading, boolean isLoadingHorarios, @org.jetbrains.annotations.Nullable()
    java.lang.String error, boolean citaCreada, @org.jetbrains.annotations.NotNull()
    java.time.YearMonth mesActual, @org.jetbrains.annotations.NotNull()
    java.util.Map<java.time.LocalDate, java.lang.Integer> disponibilidadPorFecha, boolean isLoadingDisponibilidad) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getTelefono() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getClienteNombre() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getNombreCliente() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<es.iesgrancapitan.lavaderosepulveda.domain.model.TipoLavado> getTiposLavado() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getTipoLavadoSeleccionado() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getTipoLavadoNombre() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.LocalDate getFechaSeleccionada() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getHorariosDisponibles() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getHoraSeleccionada() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getModeloVehiculo() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getMatriculaVehiculo() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getCategoriaVehiculo() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getServiciosDisponibles() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getObservaciones() {
        return null;
    }
    
    public final boolean isLoading() {
        return false;
    }
    
    public final boolean isLoadingHorarios() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getError() {
        return null;
    }
    
    public final boolean getCitaCreada() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.time.YearMonth getMesActual() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.Map<java.time.LocalDate, java.lang.Integer> getDisponibilidadPorFecha() {
        return null;
    }
    
    public final boolean isLoadingDisponibilidad() {
        return false;
    }
    
    public CrearCitaUiState() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component10() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component11() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component12() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> component13() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component14() {
        return null;
    }
    
    public final boolean component15() {
        return false;
    }
    
    public final boolean component16() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component17() {
        return null;
    }
    
    public final boolean component18() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.time.YearMonth component19() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.Map<java.time.LocalDate, java.lang.Integer> component20() {
        return null;
    }
    
    public final boolean component21() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<es.iesgrancapitan.lavaderosepulveda.domain.model.TipoLavado> component4() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component6() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.LocalDate component7() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> component8() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final es.iesgrancapitan.lavaderosepulveda.presentation.screens.crear.CrearCitaUiState copy(@org.jetbrains.annotations.NotNull()
    java.lang.String telefono, @org.jetbrains.annotations.NotNull()
    java.lang.String clienteNombre, @org.jetbrains.annotations.NotNull()
    java.lang.String nombreCliente, @org.jetbrains.annotations.NotNull()
    java.util.List<es.iesgrancapitan.lavaderosepulveda.domain.model.TipoLavado> tiposLavado, @org.jetbrains.annotations.Nullable()
    java.lang.String tipoLavadoSeleccionado, @org.jetbrains.annotations.NotNull()
    java.lang.String tipoLavadoNombre, @org.jetbrains.annotations.Nullable()
    java.time.LocalDate fechaSeleccionada, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> horariosDisponibles, @org.jetbrains.annotations.Nullable()
    java.lang.String horaSeleccionada, @org.jetbrains.annotations.NotNull()
    java.lang.String modeloVehiculo, @org.jetbrains.annotations.NotNull()
    java.lang.String matriculaVehiculo, @org.jetbrains.annotations.Nullable()
    java.lang.String categoriaVehiculo, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> serviciosDisponibles, @org.jetbrains.annotations.NotNull()
    java.lang.String observaciones, boolean isLoading, boolean isLoadingHorarios, @org.jetbrains.annotations.Nullable()
    java.lang.String error, boolean citaCreada, @org.jetbrains.annotations.NotNull()
    java.time.YearMonth mesActual, @org.jetbrains.annotations.NotNull()
    java.util.Map<java.time.LocalDate, java.lang.Integer> disponibilidadPorFecha, boolean isLoadingDisponibilidad) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}