package es.iesgrancapitan.lavaderosepulveda.presentation.screens.editar;

import androidx.lifecycle.ViewModel;
import dagger.hilt.android.lifecycle.HiltViewModel;
import es.iesgrancapitan.lavaderosepulveda.domain.model.Cita;
import es.iesgrancapitan.lavaderosepulveda.domain.model.TipoLavado;
import es.iesgrancapitan.lavaderosepulveda.domain.repository.CitaRepository;
import es.iesgrancapitan.lavaderosepulveda.util.Resource;
import kotlinx.coroutines.flow.StateFlow;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u00cb\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0013\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0019J\t\u0010/\u001a\u00020\u0003H\u00c6\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0010H\u00c6\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00050\u0013H\u00c6\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u00105\u001a\u00020\u0005H\u00c6\u0003J\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00170\u0013H\u00c6\u0003J\t\u00107\u001a\u00020\u0005H\u00c6\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u00109\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\t\u0010;\u001a\u00020\u0005H\u00c6\u0003J\t\u0010<\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010>\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u00cf\u0001\u0010@\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00052\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00132\b\b\u0002\u0010\u0018\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010A\u001a\u00020\u00032\b\u0010B\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010C\u001a\u00020DH\u00d6\u0001J\t\u0010E\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\n\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\t\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001fR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\'R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u001bR\u0011\u0010\u0018\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001fR\u0011\u0010\u0015\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001fR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001fR\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010\'R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001fR\u0011\u0010\f\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001fR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001f\u00a8\u0006F"}, d2 = {"Les/iesgrancapitan/lavaderosepulveda/presentation/screens/editar/EditarCitaUiState;", "", "isLoading", "", "error", "", "citaGuardada", "citaOriginal", "Les/iesgrancapitan/lavaderosepulveda/domain/model/Cita;", "clienteTelefono", "clienteNombre", "clienteEmail", "vehiculoMatricula", "vehiculoMarca", "vehiculoModelo", "fechaSeleccionada", "Ljava/time/LocalDate;", "horaSeleccionada", "horariosDisponibles", "", "tipoLavadoSeleccionado", "tipoLavadoNombre", "tiposLavado", "Les/iesgrancapitan/lavaderosepulveda/domain/model/TipoLavado;", "observaciones", "(ZLjava/lang/String;ZLes/iesgrancapitan/lavaderosepulveda/domain/model/Cita;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getCitaGuardada", "()Z", "getCitaOriginal", "()Les/iesgrancapitan/lavaderosepulveda/domain/model/Cita;", "getClienteEmail", "()Ljava/lang/String;", "getClienteNombre", "getClienteTelefono", "getError", "getFechaSeleccionada", "()Ljava/time/LocalDate;", "getHoraSeleccionada", "getHorariosDisponibles", "()Ljava/util/List;", "getObservaciones", "getTipoLavadoNombre", "getTipoLavadoSeleccionado", "getTiposLavado", "getVehiculoMarca", "getVehiculoMatricula", "getVehiculoModelo", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"})
public final class EditarCitaUiState {
    private final boolean isLoading = false;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String error = null;
    private final boolean citaGuardada = false;
    @org.jetbrains.annotations.Nullable()
    private final es.iesgrancapitan.lavaderosepulveda.domain.model.Cita citaOriginal = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String clienteTelefono = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String clienteNombre = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String clienteEmail = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String vehiculoMatricula = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String vehiculoMarca = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String vehiculoModelo = null;
    @org.jetbrains.annotations.Nullable()
    private final java.time.LocalDate fechaSeleccionada = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String horaSeleccionada = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.String> horariosDisponibles = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String tipoLavadoSeleccionado = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String tipoLavadoNombre = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<es.iesgrancapitan.lavaderosepulveda.domain.model.TipoLavado> tiposLavado = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String observaciones = null;
    
    public EditarCitaUiState(boolean isLoading, @org.jetbrains.annotations.Nullable()
    java.lang.String error, boolean citaGuardada, @org.jetbrains.annotations.Nullable()
    es.iesgrancapitan.lavaderosepulveda.domain.model.Cita citaOriginal, @org.jetbrains.annotations.NotNull()
    java.lang.String clienteTelefono, @org.jetbrains.annotations.NotNull()
    java.lang.String clienteNombre, @org.jetbrains.annotations.Nullable()
    java.lang.String clienteEmail, @org.jetbrains.annotations.NotNull()
    java.lang.String vehiculoMatricula, @org.jetbrains.annotations.Nullable()
    java.lang.String vehiculoMarca, @org.jetbrains.annotations.Nullable()
    java.lang.String vehiculoModelo, @org.jetbrains.annotations.Nullable()
    java.time.LocalDate fechaSeleccionada, @org.jetbrains.annotations.Nullable()
    java.lang.String horaSeleccionada, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> horariosDisponibles, @org.jetbrains.annotations.Nullable()
    java.lang.String tipoLavadoSeleccionado, @org.jetbrains.annotations.NotNull()
    java.lang.String tipoLavadoNombre, @org.jetbrains.annotations.NotNull()
    java.util.List<es.iesgrancapitan.lavaderosepulveda.domain.model.TipoLavado> tiposLavado, @org.jetbrains.annotations.NotNull()
    java.lang.String observaciones) {
        super();
    }
    
    public final boolean isLoading() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getError() {
        return null;
    }
    
    public final boolean getCitaGuardada() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final es.iesgrancapitan.lavaderosepulveda.domain.model.Cita getCitaOriginal() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getClienteTelefono() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getClienteNombre() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getClienteEmail() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getVehiculoMatricula() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getVehiculoMarca() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getVehiculoModelo() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.LocalDate getFechaSeleccionada() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getHoraSeleccionada() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getHorariosDisponibles() {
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
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<es.iesgrancapitan.lavaderosepulveda.domain.model.TipoLavado> getTiposLavado() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getObservaciones() {
        return null;
    }
    
    public EditarCitaUiState() {
        super();
    }
    
    public final boolean component1() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component10() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.time.LocalDate component11() {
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
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component14() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component15() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<es.iesgrancapitan.lavaderosepulveda.domain.model.TipoLavado> component16() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component17() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component2() {
        return null;
    }
    
    public final boolean component3() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final es.iesgrancapitan.lavaderosepulveda.domain.model.Cita component4() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component6() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component7() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component8() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final es.iesgrancapitan.lavaderosepulveda.presentation.screens.editar.EditarCitaUiState copy(boolean isLoading, @org.jetbrains.annotations.Nullable()
    java.lang.String error, boolean citaGuardada, @org.jetbrains.annotations.Nullable()
    es.iesgrancapitan.lavaderosepulveda.domain.model.Cita citaOriginal, @org.jetbrains.annotations.NotNull()
    java.lang.String clienteTelefono, @org.jetbrains.annotations.NotNull()
    java.lang.String clienteNombre, @org.jetbrains.annotations.Nullable()
    java.lang.String clienteEmail, @org.jetbrains.annotations.NotNull()
    java.lang.String vehiculoMatricula, @org.jetbrains.annotations.Nullable()
    java.lang.String vehiculoMarca, @org.jetbrains.annotations.Nullable()
    java.lang.String vehiculoModelo, @org.jetbrains.annotations.Nullable()
    java.time.LocalDate fechaSeleccionada, @org.jetbrains.annotations.Nullable()
    java.lang.String horaSeleccionada, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> horariosDisponibles, @org.jetbrains.annotations.Nullable()
    java.lang.String tipoLavadoSeleccionado, @org.jetbrains.annotations.NotNull()
    java.lang.String tipoLavadoNombre, @org.jetbrains.annotations.NotNull()
    java.util.List<es.iesgrancapitan.lavaderosepulveda.domain.model.TipoLavado> tiposLavado, @org.jetbrains.annotations.NotNull()
    java.lang.String observaciones) {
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