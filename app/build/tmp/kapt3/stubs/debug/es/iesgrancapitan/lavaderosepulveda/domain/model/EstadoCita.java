package es.iesgrancapitan.lavaderosepulveda.domain.model;

import java.time.LocalDateTime;

/**
 * Estados posibles de una cita
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e\u00a8\u0006\u0010"}, d2 = {"Les/iesgrancapitan/lavaderosepulveda/domain/model/EstadoCita;", "", "displayName", "", "color", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getColor", "()Ljava/lang/String;", "getDisplayName", "PENDIENTE", "CONFIRMADA", "EN_PROCESO", "COMPLETADA", "CANCELADA", "NO_ASISTIO", "Companion", "app_debug"})
public enum EstadoCita {
    /*public static final*/ PENDIENTE /* = new PENDIENTE(null, null) */,
    /*public static final*/ CONFIRMADA /* = new CONFIRMADA(null, null) */,
    /*public static final*/ EN_PROCESO /* = new EN_PROCESO(null, null) */,
    /*public static final*/ COMPLETADA /* = new COMPLETADA(null, null) */,
    /*public static final*/ CANCELADA /* = new CANCELADA(null, null) */,
    /*public static final*/ NO_ASISTIO /* = new NO_ASISTIO(null, null) */;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String displayName = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String color = null;
    @org.jetbrains.annotations.NotNull()
    public static final es.iesgrancapitan.lavaderosepulveda.domain.model.EstadoCita.Companion Companion = null;
    
    EstadoCita(java.lang.String displayName, java.lang.String color) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getDisplayName() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getColor() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public static kotlin.enums.EnumEntries<es.iesgrancapitan.lavaderosepulveda.domain.model.EstadoCita> getEntries() {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2 = {"Les/iesgrancapitan/lavaderosepulveda/domain/model/EstadoCita$Companion;", "", "()V", "fromString", "Les/iesgrancapitan/lavaderosepulveda/domain/model/EstadoCita;", "value", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final es.iesgrancapitan.lavaderosepulveda.domain.model.EstadoCita fromString(@org.jetbrains.annotations.NotNull()
        java.lang.String value) {
            return null;
        }
    }
}