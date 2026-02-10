package es.iesgrancapitan.lavaderosepulveda.presentation.screens.citas;

import androidx.lifecycle.ViewModel;
import dagger.hilt.android.lifecycle.HiltViewModel;
import es.iesgrancapitan.lavaderosepulveda.domain.model.Cita;
import es.iesgrancapitan.lavaderosepulveda.domain.repository.CitaRepository;
import es.iesgrancapitan.lavaderosepulveda.util.Resource;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

/**
 * Estados de la pantalla de citas
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b\u00a8\u0006\t"}, d2 = {"Les/iesgrancapitan/lavaderosepulveda/presentation/screens/citas/CitasState;", "", "()V", "Error", "Loading", "Success", "Les/iesgrancapitan/lavaderosepulveda/presentation/screens/citas/CitasState$Error;", "Les/iesgrancapitan/lavaderosepulveda/presentation/screens/citas/CitasState$Loading;", "Les/iesgrancapitan/lavaderosepulveda/presentation/screens/citas/CitasState$Success;", "app_debug"})
public abstract class CitasState {
    
    private CitasState() {
        super();
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u00c6\u0003J%\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0003H\u00d6\u0001R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0016"}, d2 = {"Les/iesgrancapitan/lavaderosepulveda/presentation/screens/citas/CitasState$Error;", "Les/iesgrancapitan/lavaderosepulveda/presentation/screens/citas/CitasState;", "message", "", "data", "", "Les/iesgrancapitan/lavaderosepulveda/domain/model/Cita;", "(Ljava/lang/String;Ljava/util/List;)V", "getData", "()Ljava/util/List;", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_debug"})
    public static final class Error extends es.iesgrancapitan.lavaderosepulveda.presentation.screens.citas.CitasState {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String message = null;
        @org.jetbrains.annotations.Nullable()
        private final java.util.List<es.iesgrancapitan.lavaderosepulveda.domain.model.Cita> data = null;
        
        public Error(@org.jetbrains.annotations.NotNull()
        java.lang.String message, @org.jetbrains.annotations.Nullable()
        java.util.List<es.iesgrancapitan.lavaderosepulveda.domain.model.Cita> data) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getMessage() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.util.List<es.iesgrancapitan.lavaderosepulveda.domain.model.Cita> getData() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.util.List<es.iesgrancapitan.lavaderosepulveda.domain.model.Cita> component2() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final es.iesgrancapitan.lavaderosepulveda.presentation.screens.citas.CitasState.Error copy(@org.jetbrains.annotations.NotNull()
        java.lang.String message, @org.jetbrains.annotations.Nullable()
        java.util.List<es.iesgrancapitan.lavaderosepulveda.domain.model.Cita> data) {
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
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Les/iesgrancapitan/lavaderosepulveda/presentation/screens/citas/CitasState$Loading;", "Les/iesgrancapitan/lavaderosepulveda/presentation/screens/citas/CitasState;", "()V", "app_debug"})
    public static final class Loading extends es.iesgrancapitan.lavaderosepulveda.presentation.screens.citas.CitasState {
        @org.jetbrains.annotations.NotNull()
        public static final es.iesgrancapitan.lavaderosepulveda.presentation.screens.citas.CitasState.Loading INSTANCE = null;
        
        private Loading() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0003J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0012"}, d2 = {"Les/iesgrancapitan/lavaderosepulveda/presentation/screens/citas/CitasState$Success;", "Les/iesgrancapitan/lavaderosepulveda/presentation/screens/citas/CitasState;", "citas", "", "Les/iesgrancapitan/lavaderosepulveda/domain/model/Cita;", "(Ljava/util/List;)V", "getCitas", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
    public static final class Success extends es.iesgrancapitan.lavaderosepulveda.presentation.screens.citas.CitasState {
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<es.iesgrancapitan.lavaderosepulveda.domain.model.Cita> citas = null;
        
        public Success(@org.jetbrains.annotations.NotNull()
        java.util.List<es.iesgrancapitan.lavaderosepulveda.domain.model.Cita> citas) {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<es.iesgrancapitan.lavaderosepulveda.domain.model.Cita> getCitas() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<es.iesgrancapitan.lavaderosepulveda.domain.model.Cita> component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final es.iesgrancapitan.lavaderosepulveda.presentation.screens.citas.CitasState.Success copy(@org.jetbrains.annotations.NotNull()
        java.util.List<es.iesgrancapitan.lavaderosepulveda.domain.model.Cita> citas) {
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