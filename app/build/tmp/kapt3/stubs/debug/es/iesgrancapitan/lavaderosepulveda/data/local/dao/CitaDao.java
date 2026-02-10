package es.iesgrancapitan.lavaderosepulveda.data.local.dao;

import androidx.room.*;
import es.iesgrancapitan.lavaderosepulveda.data.local.entity.CitaEntity;
import kotlinx.coroutines.flow.Flow;

/**
 * DAO para operaciones de base de datos de Citas
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\r\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u000eJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\u0011\u001a\u00020\u00032\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0013H\u00a7@\u00a2\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0010H\u00a7@\u00a2\u0006\u0002\u0010\u0017J\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\u0010H\u00a7@\u00a2\u0006\u0002\u0010\u0017J\u001c\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00130\u001a2\u0006\u0010\u001b\u001a\u00020\nH\'J\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u0013H\u00a7@\u00a2\u0006\u0002\u0010\u000eJ\u001c\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00130\u001a2\u0006\u0010\t\u001a\u00020\nH\'J\u001c\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00130\u001a2\u0006\u0010\u001f\u001a\u00020\nH\'J\u001c\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00130\u001a2\u0006\u0010\u001b\u001a\u00020\nH\'J\u0014\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00130\u001aH\'\u00a8\u0006\""}, d2 = {"Les/iesgrancapitan/lavaderosepulveda/data/local/dao/CitaDao;", "", "actualizarCita", "", "cita", "Les/iesgrancapitan/lavaderosepulveda/data/local/entity/CitaEntity;", "(Les/iesgrancapitan/lavaderosepulveda/data/local/entity/CitaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "contarCitasPorEstado", "", "estado", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eliminarCita", "eliminarTodasLasCitas", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertarCita", "", "insertarCitas", "citas", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "marcarComoSincronizada", "id", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "obtenerCitaPorId", "obtenerCitasFuturas", "Lkotlinx/coroutines/flow/Flow;", "fechaActual", "obtenerCitasNoSincronizadas", "obtenerCitasPorEstado", "obtenerCitasPorTelefono", "telefono", "obtenerHistorialCitas", "obtenerTodasLasCitas", "app_debug"})
@androidx.room.Dao()
public abstract interface CitaDao {
    
    /**
     * Obtener todas las citas ordenadas por fecha
     */
    @androidx.room.Query(value = "SELECT * FROM citas ORDER BY fechaHora DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<es.iesgrancapitan.lavaderosepulveda.data.local.entity.CitaEntity>> obtenerTodasLasCitas();
    
    /**
     * Obtener citas por teléfono del cliente
     */
    @androidx.room.Query(value = "SELECT * FROM citas WHERE clienteTelefono = :telefono ORDER BY fechaHora DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<es.iesgrancapitan.lavaderosepulveda.data.local.entity.CitaEntity>> obtenerCitasPorTelefono(@org.jetbrains.annotations.NotNull()
    java.lang.String telefono);
    
    /**
     * Obtener una cita por ID
     */
    @androidx.room.Query(value = "SELECT * FROM citas WHERE id = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object obtenerCitaPorId(long id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super es.iesgrancapitan.lavaderosepulveda.data.local.entity.CitaEntity> $completion);
    
    /**
     * Obtener citas futuras
     */
    @androidx.room.Query(value = "SELECT * FROM citas WHERE fechaHora >= :fechaActual ORDER BY fechaHora ASC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<es.iesgrancapitan.lavaderosepulveda.data.local.entity.CitaEntity>> obtenerCitasFuturas(@org.jetbrains.annotations.NotNull()
    java.lang.String fechaActual);
    
    /**
     * Obtener citas pasadas (historial)
     */
    @androidx.room.Query(value = "SELECT * FROM citas WHERE fechaHora < :fechaActual ORDER BY fechaHora DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<es.iesgrancapitan.lavaderosepulveda.data.local.entity.CitaEntity>> obtenerHistorialCitas(@org.jetbrains.annotations.NotNull()
    java.lang.String fechaActual);
    
    /**
     * Obtener citas por estado
     */
    @androidx.room.Query(value = "SELECT * FROM citas WHERE estado = :estado ORDER BY fechaHora DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<es.iesgrancapitan.lavaderosepulveda.data.local.entity.CitaEntity>> obtenerCitasPorEstado(@org.jetbrains.annotations.NotNull()
    java.lang.String estado);
    
    /**
     * Insertar una cita
     */
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertarCita(@org.jetbrains.annotations.NotNull()
    es.iesgrancapitan.lavaderosepulveda.data.local.entity.CitaEntity cita, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    /**
     * Insertar múltiples citas
     */
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertarCitas(@org.jetbrains.annotations.NotNull()
    java.util.List<es.iesgrancapitan.lavaderosepulveda.data.local.entity.CitaEntity> citas, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    /**
     * Actualizar una cita
     */
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object actualizarCita(@org.jetbrains.annotations.NotNull()
    es.iesgrancapitan.lavaderosepulveda.data.local.entity.CitaEntity cita, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    /**
     * Eliminar una cita
     */
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object eliminarCita(@org.jetbrains.annotations.NotNull()
    es.iesgrancapitan.lavaderosepulveda.data.local.entity.CitaEntity cita, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    /**
     * Eliminar todas las citas
     */
    @androidx.room.Query(value = "DELETE FROM citas")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object eliminarTodasLasCitas(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    /**
     * Contar citas por estado
     */
    @androidx.room.Query(value = "SELECT COUNT(*) FROM citas WHERE estado = :estado")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object contarCitasPorEstado(@org.jetbrains.annotations.NotNull()
    java.lang.String estado, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    /**
     * Obtener citas no sincronizadas
     */
    @androidx.room.Query(value = "SELECT * FROM citas WHERE syncedWithServer = 0")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object obtenerCitasNoSincronizadas(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<es.iesgrancapitan.lavaderosepulveda.data.local.entity.CitaEntity>> $completion);
    
    /**
     * Marcar cita como sincronizada
     */
    @androidx.room.Query(value = "UPDATE citas SET syncedWithServer = 1 WHERE id = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object marcarComoSincronizada(long id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}