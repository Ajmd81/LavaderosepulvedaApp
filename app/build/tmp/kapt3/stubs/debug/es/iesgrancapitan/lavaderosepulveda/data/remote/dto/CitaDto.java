package es.iesgrancapitan.lavaderosepulveda.data.remote.dto;

import com.google.gson.annotations.SerializedName;

/**
 * DTO para recibir citas desde el backend
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b6\b\u0086\b\u0018\u00002\u00020\u0001B\u00ab\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0017J\t\u00104\u001a\u00020\u0003H\u00c6\u0003J\t\u00105\u001a\u00020\u0005H\u00c6\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\u0010H\u00c6\u0003\u00a2\u0006\u0002\u0010(J\u000b\u00107\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0010\u0010:\u001a\u0004\u0018\u00010\u0015H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001dJ\u000b\u0010;\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010<\u001a\u00020\u0005H\u00c6\u0003J\t\u0010=\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010@\u001a\u00020\u0005H\u00c6\u0003J\u0010\u0010A\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003\u00a2\u0006\u0002\u0010+J\t\u0010B\u001a\u00020\u0005H\u00c6\u0003J\t\u0010C\u001a\u00020\u0005H\u00c6\u0003J\u00c0\u0001\u0010D\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010EJ\u0013\u0010F\u001a\u00020\u00102\b\u0010G\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\u0006\u0010H\u001a\u00020\u0015J\t\u0010I\u001a\u00020\u0015H\u00d6\u0001J\t\u0010J\u001a\u00020\u0005H\u00d6\u0001R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u000e\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0016\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0016\u0010\r\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010)\u001a\u0004\b\'\u0010(R\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010,\u001a\u0004\b*\u0010+R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0019R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010\u0019R\u0013\u0010/\u001a\u0004\u0018\u00010\u00058F\u00a2\u0006\u0006\u001a\u0004\b0\u0010\u0019R\u0011\u00101\u001a\u00020\u00058F\u00a2\u0006\u0006\u001a\u0004\b2\u0010\u0019R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0019\u00a8\u0006K"}, d2 = {"Les/iesgrancapitan/lavaderosepulveda/data/remote/dto/CitaDto;", "", "id", "", "clienteNombre", "", "clienteTelefono", "clienteEmail", "vehiculoModelo", "tipoLavado", "precioEstimado", "", "fecha", "hora", "estado", "pagoAdelantado", "", "referenciaPago", "numeroBizum", "observaciones", "duracionEstimadaMinutos", "", "fechaCreacion", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getClienteEmail", "()Ljava/lang/String;", "getClienteNombre", "getClienteTelefono", "getDuracionEstimadaMinutos", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEstado", "getFecha", "getFechaCreacion", "getHora", "getId", "()J", "getNumeroBizum", "getObservaciones", "getPagoAdelantado", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPrecioEstimado", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getReferenciaPago", "getTipoLavado", "vehiculoMarca", "getVehiculoMarca", "vehiculoMatricula", "getVehiculoMatricula", "getVehiculoModelo", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Les/iesgrancapitan/lavaderosepulveda/data/remote/dto/CitaDto;", "equals", "other", "getDuracionEstimada", "hashCode", "toString", "app_debug"})
public final class CitaDto {
    @com.google.gson.annotations.SerializedName(value = "id")
    private final long id = 0L;
    @com.google.gson.annotations.SerializedName(value = "nombre")
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String clienteNombre = null;
    @com.google.gson.annotations.SerializedName(value = "telefono")
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String clienteTelefono = null;
    @com.google.gson.annotations.SerializedName(value = "email")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String clienteEmail = null;
    @com.google.gson.annotations.SerializedName(value = "modeloVehiculo")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String vehiculoModelo = null;
    @com.google.gson.annotations.SerializedName(value = "tipoLavado")
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String tipoLavado = null;
    @com.google.gson.annotations.SerializedName(value = "precioEstimado")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Double precioEstimado = null;
    @com.google.gson.annotations.SerializedName(value = "fecha")
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String fecha = null;
    @com.google.gson.annotations.SerializedName(value = "hora")
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String hora = null;
    @com.google.gson.annotations.SerializedName(value = "estado")
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String estado = null;
    @com.google.gson.annotations.SerializedName(value = "pagoAdelantado")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Boolean pagoAdelantado = null;
    @com.google.gson.annotations.SerializedName(value = "referenciaPago")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String referenciaPago = null;
    @com.google.gson.annotations.SerializedName(value = "numeroBizum")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String numeroBizum = null;
    @com.google.gson.annotations.SerializedName(value = "observaciones")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String observaciones = null;
    @com.google.gson.annotations.SerializedName(value = "duracionEstimadaMinutos")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Integer duracionEstimadaMinutos = null;
    @com.google.gson.annotations.SerializedName(value = "fechaCreacion")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String fechaCreacion = null;
    
    public CitaDto(long id, @org.jetbrains.annotations.NotNull()
    java.lang.String clienteNombre, @org.jetbrains.annotations.NotNull()
    java.lang.String clienteTelefono, @org.jetbrains.annotations.Nullable()
    java.lang.String clienteEmail, @org.jetbrains.annotations.Nullable()
    java.lang.String vehiculoModelo, @org.jetbrains.annotations.NotNull()
    java.lang.String tipoLavado, @org.jetbrains.annotations.Nullable()
    java.lang.Double precioEstimado, @org.jetbrains.annotations.NotNull()
    java.lang.String fecha, @org.jetbrains.annotations.NotNull()
    java.lang.String hora, @org.jetbrains.annotations.NotNull()
    java.lang.String estado, @org.jetbrains.annotations.Nullable()
    java.lang.Boolean pagoAdelantado, @org.jetbrains.annotations.Nullable()
    java.lang.String referenciaPago, @org.jetbrains.annotations.Nullable()
    java.lang.String numeroBizum, @org.jetbrains.annotations.Nullable()
    java.lang.String observaciones, @org.jetbrains.annotations.Nullable()
    java.lang.Integer duracionEstimadaMinutos, @org.jetbrains.annotations.Nullable()
    java.lang.String fechaCreacion) {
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
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getVehiculoModelo() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getTipoLavado() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double getPrecioEstimado() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getFecha() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getHora() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getEstado() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Boolean getPagoAdelantado() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getReferenciaPago() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getNumeroBizum() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getObservaciones() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getDuracionEstimadaMinutos() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getFechaCreacion() {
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
    
    /**
     * Calcula la duración estimada basada en el tipo de lavado
     * cuando el backend no la envía
     */
    public final int getDuracionEstimada() {
        return 0;
    }
    
    public final long component1() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component10() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Boolean component11() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component12() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component13() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component14() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer component15() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component16() {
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
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component6() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Double component7() {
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
    public final es.iesgrancapitan.lavaderosepulveda.data.remote.dto.CitaDto copy(long id, @org.jetbrains.annotations.NotNull()
    java.lang.String clienteNombre, @org.jetbrains.annotations.NotNull()
    java.lang.String clienteTelefono, @org.jetbrains.annotations.Nullable()
    java.lang.String clienteEmail, @org.jetbrains.annotations.Nullable()
    java.lang.String vehiculoModelo, @org.jetbrains.annotations.NotNull()
    java.lang.String tipoLavado, @org.jetbrains.annotations.Nullable()
    java.lang.Double precioEstimado, @org.jetbrains.annotations.NotNull()
    java.lang.String fecha, @org.jetbrains.annotations.NotNull()
    java.lang.String hora, @org.jetbrains.annotations.NotNull()
    java.lang.String estado, @org.jetbrains.annotations.Nullable()
    java.lang.Boolean pagoAdelantado, @org.jetbrains.annotations.Nullable()
    java.lang.String referenciaPago, @org.jetbrains.annotations.Nullable()
    java.lang.String numeroBizum, @org.jetbrains.annotations.Nullable()
    java.lang.String observaciones, @org.jetbrains.annotations.Nullable()
    java.lang.Integer duracionEstimadaMinutos, @org.jetbrains.annotations.Nullable()
    java.lang.String fechaCreacion) {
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