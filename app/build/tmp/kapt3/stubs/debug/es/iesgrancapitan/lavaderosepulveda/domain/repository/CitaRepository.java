package es.iesgrancapitan.lavaderosepulveda.domain.repository;

import es.iesgrancapitan.lavaderosepulveda.domain.model.Cita;
import es.iesgrancapitan.lavaderosepulveda.domain.model.TipoLavado;
import es.iesgrancapitan.lavaderosepulveda.util.Resource;
import kotlinx.coroutines.flow.Flow;
import java.time.LocalDateTime;

/**
 * Interfaz del repositorio de citas
 * Define las operaciones disponibles para manejar citas
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0004H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u0006\u0010\t\u001a\u00020\nH\u00a6@\u00a2\u0006\u0002\u0010\u000bJ.\u0010\f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u000f0\r0\u00032\u0006\u0010\u0010\u001a\u00020\u000eH\u00a6@\u00a2\u0006\u0002\u0010\u0011J\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0004H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\t\u001a\u00020\nH\u00a6@\u00a2\u0006\u0002\u0010\u000bJ\u001c\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000f0\u00152\u0006\u0010\u0016\u001a\u00020\u000eH&J\"\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000f0\u00030\u00152\u0006\u0010\u0016\u001a\u00020\u000eH&J0\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00190\u00032\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001aH\u00a6@\u00a2\u0006\u0002\u0010\u001eJ\u001c\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000f0\u00152\u0006\u0010\u0016\u001a\u00020\u000eH&J\"\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u000f0\u00032\u0006\u0010!\u001a\u00020\u001aH\u00a6@\u00a2\u0006\u0002\u0010\"J\u001a\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u000f0\u0003H\u00a6@\u00a2\u0006\u0002\u0010%J\u000e\u0010&\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010%\u00a8\u0006\'"}, d2 = {"Les/iesgrancapitan/lavaderosepulveda/domain/repository/CitaRepository;", "", "actualizarCita", "Les/iesgrancapitan/lavaderosepulveda/util/Resource;", "Les/iesgrancapitan/lavaderosepulveda/domain/model/Cita;", "cita", "(Les/iesgrancapitan/lavaderosepulveda/domain/model/Cita;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelarCita", "", "id", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clasificarVehiculo", "Lkotlin/Pair;", "", "", "modeloVehiculo", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "crearCita", "obtenerCitaPorId", "obtenerCitasFuturas", "Lkotlinx/coroutines/flow/Flow;", "telefono", "obtenerCitasPorTelefono", "obtenerDisponibilidadMensual", "", "Ljava/time/LocalDate;", "", "fechaInicio", "fechaFin", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "obtenerHistorialCitas", "obtenerHorariosDisponibles", "fecha", "(Ljava/time/LocalDate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "obtenerTiposLavado", "Les/iesgrancapitan/lavaderosepulveda/domain/model/TipoLavado;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sincronizarCitas", "app_debug"})
public abstract interface CitaRepository {
    
    /**
     * Obtener citas por teléfono del cliente
     */
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<es.iesgrancapitan.lavaderosepulveda.util.Resource<java.util.List<es.iesgrancapitan.lavaderosepulveda.domain.model.Cita>>> obtenerCitasPorTelefono(@org.jetbrains.annotations.NotNull()
    java.lang.String telefono);
    
    /**
     * Obtener historial de citas (pasadas)
     */
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<es.iesgrancapitan.lavaderosepulveda.domain.model.Cita>> obtenerHistorialCitas(@org.jetbrains.annotations.NotNull()
    java.lang.String telefono);
    
    /**
     * Obtener citas futuras
     */
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<es.iesgrancapitan.lavaderosepulveda.domain.model.Cita>> obtenerCitasFuturas(@org.jetbrains.annotations.NotNull()
    java.lang.String telefono);
    
    /**
     * Obtener una cita específica por ID
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object obtenerCitaPorId(long id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super es.iesgrancapitan.lavaderosepulveda.util.Resource<es.iesgrancapitan.lavaderosepulveda.domain.model.Cita>> $completion);
    
    /**
     * Crear una nueva cita
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object crearCita(@org.jetbrains.annotations.NotNull()
    es.iesgrancapitan.lavaderosepulveda.domain.model.Cita cita, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super es.iesgrancapitan.lavaderosepulveda.util.Resource<es.iesgrancapitan.lavaderosepulveda.domain.model.Cita>> $completion);
    
    /**
     * Actualizar una cita existente
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object actualizarCita(@org.jetbrains.annotations.NotNull()
    es.iesgrancapitan.lavaderosepulveda.domain.model.Cita cita, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super es.iesgrancapitan.lavaderosepulveda.util.Resource<es.iesgrancapitan.lavaderosepulveda.domain.model.Cita>> $completion);
    
    /**
     * Cancelar una cita
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object cancelarCita(long id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super es.iesgrancapitan.lavaderosepulveda.util.Resource<kotlin.Unit>> $completion);
    
    /**
     * Obtener tipos de lavado disponibles
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object obtenerTiposLavado(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super es.iesgrancapitan.lavaderosepulveda.util.Resource<java.util.List<es.iesgrancapitan.lavaderosepulveda.domain.model.TipoLavado>>> $completion);
    
    /**
     * Obtener horarios disponibles para una fecha específica
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object obtenerHorariosDisponibles(@org.jetbrains.annotations.NotNull()
    java.time.LocalDate fecha, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super es.iesgrancapitan.lavaderosepulveda.util.Resource<java.util.List<java.lang.String>>> $completion);
    
    /**
     * Obtener disponibilidad de citas por día para un rango de fechas
     * Retorna un mapa de fecha -> número de horarios disponibles
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object obtenerDisponibilidadMensual(@org.jetbrains.annotations.NotNull()
    java.time.LocalDate fechaInicio, @org.jetbrains.annotations.NotNull()
    java.time.LocalDate fechaFin, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super es.iesgrancapitan.lavaderosepulveda.util.Resource<java.util.Map<java.time.LocalDate, java.lang.Integer>>> $completion);
    
    /**
     * Clasificar vehículo y obtener servicios disponibles
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object clasificarVehiculo(@org.jetbrains.annotations.NotNull()
    java.lang.String modeloVehiculo, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super es.iesgrancapitan.lavaderosepulveda.util.Resource<kotlin.Pair<java.lang.String, java.util.List<java.lang.String>>>> $completion);
    
    /**
     * Sincronizar citas locales con el servidor
     */
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object sincronizarCitas(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}