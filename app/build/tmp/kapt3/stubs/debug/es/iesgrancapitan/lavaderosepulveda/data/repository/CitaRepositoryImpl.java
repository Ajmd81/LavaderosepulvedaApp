package es.iesgrancapitan.lavaderosepulveda.data.repository;

import es.iesgrancapitan.lavaderosepulveda.data.local.dao.CitaDao;
import es.iesgrancapitan.lavaderosepulveda.data.remote.api.LavaderoApiService;
import es.iesgrancapitan.lavaderosepulveda.domain.model.Cita;
import es.iesgrancapitan.lavaderosepulveda.domain.model.TipoLavado;
import es.iesgrancapitan.lavaderosepulveda.domain.repository.CitaRepository;
import es.iesgrancapitan.lavaderosepulveda.util.Resource;
import kotlinx.coroutines.flow.Flow;
import retrofit2.HttpException;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Implementación del repositorio de citas
 * Maneja la sincronización entre la API remota y la base de datos local
 */
@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\tH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@\u00a2\u0006\u0002\u0010\u0010J.\u0010\u0011\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00140\u00120\b2\u0006\u0010\u0015\u001a\u00020\u0013H\u0096@\u00a2\u0006\u0002\u0010\u0016J\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\tH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@\u00a2\u0006\u0002\u0010\u0010J\u001c\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00140\u001a2\u0006\u0010\u001b\u001a\u00020\u0013H\u0016J\"\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00140\b0\u001a2\u0006\u0010\u001b\u001a\u00020\u0013H\u0016J0\u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001e0\b2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u001fH\u0096@\u00a2\u0006\u0002\u0010#J\u001c\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00140\u001a2\u0006\u0010\u001b\u001a\u00020\u0013H\u0016J\"\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00140\b2\u0006\u0010&\u001a\u00020\u001fH\u0096@\u00a2\u0006\u0002\u0010\'J\u001a\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0\u00140\bH\u0096@\u00a2\u0006\u0002\u0010*J\u000e\u0010+\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010*R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006,"}, d2 = {"Les/iesgrancapitan/lavaderosepulveda/data/repository/CitaRepositoryImpl;", "Les/iesgrancapitan/lavaderosepulveda/domain/repository/CitaRepository;", "api", "Les/iesgrancapitan/lavaderosepulveda/data/remote/api/LavaderoApiService;", "citaDao", "Les/iesgrancapitan/lavaderosepulveda/data/local/dao/CitaDao;", "(Les/iesgrancapitan/lavaderosepulveda/data/remote/api/LavaderoApiService;Les/iesgrancapitan/lavaderosepulveda/data/local/dao/CitaDao;)V", "actualizarCita", "Les/iesgrancapitan/lavaderosepulveda/util/Resource;", "Les/iesgrancapitan/lavaderosepulveda/domain/model/Cita;", "cita", "(Les/iesgrancapitan/lavaderosepulveda/domain/model/Cita;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelarCita", "", "id", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clasificarVehiculo", "Lkotlin/Pair;", "", "", "modeloVehiculo", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "crearCita", "obtenerCitaPorId", "obtenerCitasFuturas", "Lkotlinx/coroutines/flow/Flow;", "telefono", "obtenerCitasPorTelefono", "obtenerDisponibilidadMensual", "", "Ljava/time/LocalDate;", "", "fechaInicio", "fechaFin", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "obtenerHistorialCitas", "obtenerHorariosDisponibles", "fecha", "(Ljava/time/LocalDate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "obtenerTiposLavado", "Les/iesgrancapitan/lavaderosepulveda/domain/model/TipoLavado;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sincronizarCitas", "app_debug"})
public final class CitaRepositoryImpl implements es.iesgrancapitan.lavaderosepulveda.domain.repository.CitaRepository {
    @org.jetbrains.annotations.NotNull()
    private final es.iesgrancapitan.lavaderosepulveda.data.remote.api.LavaderoApiService api = null;
    @org.jetbrains.annotations.NotNull()
    private final es.iesgrancapitan.lavaderosepulveda.data.local.dao.CitaDao citaDao = null;
    
    @javax.inject.Inject()
    public CitaRepositoryImpl(@org.jetbrains.annotations.NotNull()
    es.iesgrancapitan.lavaderosepulveda.data.remote.api.LavaderoApiService api, @org.jetbrains.annotations.NotNull()
    es.iesgrancapitan.lavaderosepulveda.data.local.dao.CitaDao citaDao) {
        super();
    }
    
    /**
     * Obtener citas por teléfono del cliente con sincronización
     */
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<es.iesgrancapitan.lavaderosepulveda.util.Resource<java.util.List<es.iesgrancapitan.lavaderosepulveda.domain.model.Cita>>> obtenerCitasPorTelefono(@org.jetbrains.annotations.NotNull()
    java.lang.String telefono) {
        return null;
    }
    
    /**
     * Obtener historial de citas (pasadas)
     */
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<es.iesgrancapitan.lavaderosepulveda.domain.model.Cita>> obtenerHistorialCitas(@org.jetbrains.annotations.NotNull()
    java.lang.String telefono) {
        return null;
    }
    
    /**
     * Obtener citas futuras
     */
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<es.iesgrancapitan.lavaderosepulveda.domain.model.Cita>> obtenerCitasFuturas(@org.jetbrains.annotations.NotNull()
    java.lang.String telefono) {
        return null;
    }
    
    /**
     * Obtener una cita por ID
     */
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object obtenerCitaPorId(long id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super es.iesgrancapitan.lavaderosepulveda.util.Resource<es.iesgrancapitan.lavaderosepulveda.domain.model.Cita>> $completion) {
        return null;
    }
    
    /**
     * Crear una nueva cita
     */
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object crearCita(@org.jetbrains.annotations.NotNull()
    es.iesgrancapitan.lavaderosepulveda.domain.model.Cita cita, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super es.iesgrancapitan.lavaderosepulveda.util.Resource<es.iesgrancapitan.lavaderosepulveda.domain.model.Cita>> $completion) {
        return null;
    }
    
    /**
     * Actualizar una cita existente
     */
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object actualizarCita(@org.jetbrains.annotations.NotNull()
    es.iesgrancapitan.lavaderosepulveda.domain.model.Cita cita, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super es.iesgrancapitan.lavaderosepulveda.util.Resource<es.iesgrancapitan.lavaderosepulveda.domain.model.Cita>> $completion) {
        return null;
    }
    
    /**
     * Cancelar una cita
     */
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object cancelarCita(long id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super es.iesgrancapitan.lavaderosepulveda.util.Resource<kotlin.Unit>> $completion) {
        return null;
    }
    
    /**
     * Obtener tipos de lavado disponibles
     */
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object obtenerTiposLavado(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super es.iesgrancapitan.lavaderosepulveda.util.Resource<java.util.List<es.iesgrancapitan.lavaderosepulveda.domain.model.TipoLavado>>> $completion) {
        return null;
    }
    
    /**
     * Obtener horarios disponibles para una fecha
     */
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object obtenerHorariosDisponibles(@org.jetbrains.annotations.NotNull()
    java.time.LocalDate fecha, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super es.iesgrancapitan.lavaderosepulveda.util.Resource<java.util.List<java.lang.String>>> $completion) {
        return null;
    }
    
    /**
     * Obtener disponibilidad de citas por día para un rango de fechas
     */
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object obtenerDisponibilidadMensual(@org.jetbrains.annotations.NotNull()
    java.time.LocalDate fechaInicio, @org.jetbrains.annotations.NotNull()
    java.time.LocalDate fechaFin, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super es.iesgrancapitan.lavaderosepulveda.util.Resource<java.util.Map<java.time.LocalDate, java.lang.Integer>>> $completion) {
        return null;
    }
    
    /**
     * Clasificar vehículo y obtener servicios disponibles
     */
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object clasificarVehiculo(@org.jetbrains.annotations.NotNull()
    java.lang.String modeloVehiculo, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super es.iesgrancapitan.lavaderosepulveda.util.Resource<kotlin.Pair<java.lang.String, java.util.List<java.lang.String>>>> $completion) {
        return null;
    }
    
    /**
     * Sincronizar citas locales con el servidor
     */
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object sincronizarCitas(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}