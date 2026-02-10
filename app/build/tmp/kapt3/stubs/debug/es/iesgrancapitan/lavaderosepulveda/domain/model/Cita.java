package es.iesgrancapitan.lavaderosepulveda.domain.model;

import java.time.LocalDateTime;

/**
 * Modelo de dominio para una Cita
 * Representa una cita en el sistema del lavadero
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b(\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0010\u00a2\u0006\u0002\u0010\u0017J\t\u0010-\u001a\u00020\u0003H\u00c6\u0003J\t\u0010.\u001a\u00020\u000eH\u00c6\u0003J\t\u0010/\u001a\u00020\u0010H\u00c6\u0003J\t\u00100\u001a\u00020\u0012H\u00c6\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u00102\u001a\u00020\u0015H\u00c6\u0003J\t\u00103\u001a\u00020\u0010H\u00c6\u0003J\t\u00104\u001a\u00020\u0005H\u00c6\u0003J\t\u00105\u001a\u00020\u0005H\u00c6\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u00107\u001a\u00020\u0005H\u00c6\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010:\u001a\u00020\u0005H\u00c6\u0003J\t\u0010;\u001a\u00020\u0005H\u00c6\u0003J\u00a7\u0001\u0010<\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0010H\u00c6\u0001J\u0013\u0010=\u001a\u00020>2\b\u0010?\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010@\u001a\u00020\u0015H\u00d6\u0001J\t\u0010A\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u0014\u001a\u00020\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0016\u001a\u00020\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\'R\u0011\u0010\f\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0019R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0019\u00a8\u0006B"}, d2 = {"Les/iesgrancapitan/lavaderosepulveda/domain/model/Cita;", "", "id", "", "clienteNombre", "", "clienteTelefono", "clienteEmail", "vehiculoMatricula", "vehiculoMarca", "vehiculoModelo", "tipoLavadoId", "tipoLavado", "precioEstimado", "", "fechaHora", "Ljava/time/LocalDateTime;", "estado", "Les/iesgrancapitan/lavaderosepulveda/domain/model/EstadoCita;", "observaciones", "duracionEstimadaMinutos", "", "fechaCreacion", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/time/LocalDateTime;Les/iesgrancapitan/lavaderosepulveda/domain/model/EstadoCita;Ljava/lang/String;ILjava/time/LocalDateTime;)V", "getClienteEmail", "()Ljava/lang/String;", "getClienteNombre", "getClienteTelefono", "getDuracionEstimadaMinutos", "()I", "getEstado", "()Les/iesgrancapitan/lavaderosepulveda/domain/model/EstadoCita;", "getFechaCreacion", "()Ljava/time/LocalDateTime;", "getFechaHora", "getId", "()J", "getObservaciones", "getPrecioEstimado", "()D", "getTipoLavado", "getTipoLavadoId", "getVehiculoMarca", "getVehiculoMatricula", "getVehiculoModelo", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"})
public final class Cita {
    private final long id = 0L;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String clienteNombre = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String clienteTelefono = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String clienteEmail = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String vehiculoMatricula = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String vehiculoMarca = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String vehiculoModelo = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String tipoLavadoId = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String tipoLavado = null;
    private final double precioEstimado = 0.0;
    @org.jetbrains.annotations.NotNull()
    private final java.time.LocalDateTime fechaHora = null;
    @org.jetbrains.annotations.NotNull()
    private final es.iesgrancapitan.lavaderosepulveda.domain.model.EstadoCita estado = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String observaciones = null;
    private final int duracionEstimadaMinutos = 0;
    @org.jetbrains.annotations.NotNull()
    private final java.time.LocalDateTime fechaCreacion = null;
    
    public Cita(long id, @org.jetbrains.annotations.NotNull()
    java.lang.String clienteNombre, @org.jetbrains.annotations.NotNull()
    java.lang.String clienteTelefono, @org.jetbrains.annotations.Nullable()
    java.lang.String clienteEmail, @org.jetbrains.annotations.NotNull()
    java.lang.String vehiculoMatricula, @org.jetbrains.annotations.Nullable()
    java.lang.String vehiculoMarca, @org.jetbrains.annotations.Nullable()
    java.lang.String vehiculoModelo, @org.jetbrains.annotations.NotNull()
    java.lang.String tipoLavadoId, @org.jetbrains.annotations.NotNull()
    java.lang.String tipoLavado, double precioEstimado, @org.jetbrains.annotations.NotNull()
    java.time.LocalDateTime fechaHora, @org.jetbrains.annotations.NotNull()
    es.iesgrancapitan.lavaderosepulveda.domain.model.EstadoCita estado, @org.jetbrains.annotations.Nullable()
    java.lang.String observaciones, int duracionEstimadaMinutos, @org.jetbrains.annotations.NotNull()
    java.time.LocalDateTime fechaCreacion) {
        super();
    }
    
    public final long getId() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getClienteNombre() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getClienteTelefono() {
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
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getTipoLavadoId() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getTipoLavado() {
        return null;
    }
    
    public final double getPrecioEstimado() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.time.LocalDateTime getFechaHora() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final es.iesgrancapitan.lavaderosepulveda.domain.model.EstadoCita getEstado() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getObservaciones() {
        return null;
    }
    
    public final int getDuracionEstimadaMinutos() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.time.LocalDateTime getFechaCreacion() {
        return null;
    }
    
    public final long component1() {
        return 0L;
    }
    
    public final double component10() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.time.LocalDateTime component11() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final es.iesgrancapitan.lavaderosepulveda.domain.model.EstadoCita component12() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component13() {
        return null;
    }
    
    public final int component14() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.time.LocalDateTime component15() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component3() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component4() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component5() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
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
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final es.iesgrancapitan.lavaderosepulveda.domain.model.Cita copy(long id, @org.jetbrains.annotations.NotNull()
    java.lang.String clienteNombre, @org.jetbrains.annotations.NotNull()
    java.lang.String clienteTelefono, @org.jetbrains.annotations.Nullable()
    java.lang.String clienteEmail, @org.jetbrains.annotations.NotNull()
    java.lang.String vehiculoMatricula, @org.jetbrains.annotations.Nullable()
    java.lang.String vehiculoMarca, @org.jetbrains.annotations.Nullable()
    java.lang.String vehiculoModelo, @org.jetbrains.annotations.NotNull()
    java.lang.String tipoLavadoId, @org.jetbrains.annotations.NotNull()
    java.lang.String tipoLavado, double precioEstimado, @org.jetbrains.annotations.NotNull()
    java.time.LocalDateTime fechaHora, @org.jetbrains.annotations.NotNull()
    es.iesgrancapitan.lavaderosepulveda.domain.model.EstadoCita estado, @org.jetbrains.annotations.Nullable()
    java.lang.String observaciones, int duracionEstimadaMinutos, @org.jetbrains.annotations.NotNull()
    java.time.LocalDateTime fechaCreacion) {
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