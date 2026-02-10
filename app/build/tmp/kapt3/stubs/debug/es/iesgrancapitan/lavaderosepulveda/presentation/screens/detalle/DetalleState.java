package es.iesgrancapitan.lavaderosepulveda.presentation.screens.detalle;

import androidx.lifecycle.ViewModel;
import dagger.hilt.android.lifecycle.HiltViewModel;
import es.iesgrancapitan.lavaderosepulveda.domain.model.Cita;
import es.iesgrancapitan.lavaderosepulveda.domain.repository.CitaRepository;
import es.iesgrancapitan.lavaderosepulveda.util.Resource;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

/**
 * Estados del detalle de cita
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b\u00a8\u0006\t"}, d2 = {"Les/iesgrancapitan/lavaderosepulveda/presentation/screens/detalle/DetalleState;", "", "()V", "Error", "Loading", "Success", "Les/iesgrancapitan/lavaderosepulveda/presentation/screens/detalle/DetalleState$Error;", "Les/iesgrancapitan/lavaderosepulveda/presentation/screens/detalle/DetalleState$Loading;", "Les/iesgrancapitan/lavaderosepulveda/presentation/screens/detalle/DetalleState$Success;", "app_debug"})
public abstract class DetalleState {
    
    private DetalleState() {
        super();
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010"}, d2 = {"Les/iesgrancapitan/lavaderosepulveda/presentation/screens/detalle/DetalleState$Error;", "Les/iesgrancapitan/lavaderosepulveda/presentation/screens/detalle/DetalleState;", "message", "", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_debug"})
    public static final class Error extends es.iesgrancapitan.lavaderosepulveda.presentation.screens.detalle.DetalleState {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String message = null;
        
        public Error(@org.jetbrains.annotations.NotNull()
        java.lang.String message) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getMessage() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final es.iesgrancapitan.lavaderosepulveda.presentation.screens.detalle.DetalleState.Error copy(@org.jetbrains.annotations.NotNull()
        java.lang.String message) {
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
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Les/iesgrancapitan/lavaderosepulveda/presentation/screens/detalle/DetalleState$Loading;", "Les/iesgrancapitan/lavaderosepulveda/presentation/screens/detalle/DetalleState;", "()V", "app_debug"})
    public static final class Loading extends es.iesgrancapitan.lavaderosepulveda.presentation.screens.detalle.DetalleState {
        @org.jetbrains.annotations.NotNull()
        public static final es.iesgrancapitan.lavaderosepulveda.presentation.screens.detalle.DetalleState.Loading INSTANCE = null;
        
        private Loading() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011"}, d2 = {"Les/iesgrancapitan/lavaderosepulveda/presentation/screens/detalle/DetalleState$Success;", "Les/iesgrancapitan/lavaderosepulveda/presentation/screens/detalle/DetalleState;", "cita", "Les/iesgrancapitan/lavaderosepulveda/domain/model/Cita;", "(Les/iesgrancapitan/lavaderosepulveda/domain/model/Cita;)V", "getCita", "()Les/iesgrancapitan/lavaderosepulveda/domain/model/Cita;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
    public static final class Success extends es.iesgrancapitan.lavaderosepulveda.presentation.screens.detalle.DetalleState {
        @org.jetbrains.annotations.NotNull()
        private final es.iesgrancapitan.lavaderosepulveda.domain.model.Cita cita = null;
        
        public Success(@org.jetbrains.annotations.NotNull()
        es.iesgrancapitan.lavaderosepulveda.domain.model.Cita cita) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final es.iesgrancapitan.lavaderosepulveda.domain.model.Cita getCita() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final es.iesgrancapitan.lavaderosepulveda.domain.model.Cita component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final es.iesgrancapitan.lavaderosepulveda.presentation.screens.detalle.DetalleState.Success copy(@org.jetbrains.annotations.NotNull()
        es.iesgrancapitan.lavaderosepulveda.domain.model.Cita cita) {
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
}