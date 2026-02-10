package es.iesgrancapitan.lavaderosepulveda.data.remote.api;

import es.iesgrancapitan.lavaderosepulveda.data.remote.dto.ApiResponse;
import es.iesgrancapitan.lavaderosepulveda.data.remote.dto.CitaDto;
import es.iesgrancapitan.lavaderosepulveda.data.remote.dto.CrearCitaRequest;
import es.iesgrancapitan.lavaderosepulveda.data.remote.dto.TipoLavadoDto;
import es.iesgrancapitan.lavaderosepulveda.data.remote.dto.VehicleClassificationResponse;
import retrofit2.Response;
import retrofit2.http.*;

/**
 * Servicio API para comunicarse con el backend de Lavadero Sepúlveda
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\tJ$\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\rJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\b\b\u0001\u0010\u0010\u001a\u00020\u0011H\u00a7@\u00a2\u0006\u0002\u0010\u0012J\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0007\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\u0014J\u001e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\rJ\u001a\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00170\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0018J$\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00170\u00032\b\b\u0001\u0010\u001a\u001a\u00020\u0011H\u00a7@\u00a2\u0006\u0002\u0010\u0012J$\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00170\u00032\b\b\u0001\u0010\u001c\u001a\u00020\u0011H\u00a7@\u00a2\u0006\u0002\u0010\u0012J\u001a\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u00170\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0018\u00a8\u0006\u001f"}, d2 = {"Les/iesgrancapitan/lavaderosepulveda/data/remote/api/LavaderoApiService;", "", "actualizarCita", "Lretrofit2/Response;", "Les/iesgrancapitan/lavaderosepulveda/data/remote/dto/CitaDto;", "id", "", "cita", "Les/iesgrancapitan/lavaderosepulveda/data/remote/dto/CrearCitaRequest;", "(JLes/iesgrancapitan/lavaderosepulveda/data/remote/dto/CrearCitaRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelarCita", "Les/iesgrancapitan/lavaderosepulveda/data/remote/dto/ApiResponse;", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clasificarVehiculo", "Les/iesgrancapitan/lavaderosepulveda/data/remote/dto/VehicleClassificationResponse;", "modelo", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "crearCita", "(Les/iesgrancapitan/lavaderosepulveda/data/remote/dto/CrearCitaRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "obtenerCitaPorId", "obtenerCitas", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "obtenerCitasPorTelefono", "telefono", "obtenerHorariosDisponibles", "fecha", "obtenerTiposLavado", "Les/iesgrancapitan/lavaderosepulveda/data/remote/dto/TipoLavadoDto;", "app_debug"})
public abstract interface LavaderoApiService {
    
    /**
     * Obtener todas las citas
     */
    @retrofit2.http.GET(value = "api/citas")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object obtenerCitas(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.List<es.iesgrancapitan.lavaderosepulveda.data.remote.dto.CitaDto>>> $completion);
    
    /**
     * Obtener citas por teléfono del cliente
     */
    @retrofit2.http.GET(value = "api/citas/cliente/{telefono}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object obtenerCitasPorTelefono(@retrofit2.http.Path(value = "telefono")
    @org.jetbrains.annotations.NotNull()
    java.lang.String telefono, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.List<es.iesgrancapitan.lavaderosepulveda.data.remote.dto.CitaDto>>> $completion);
    
    /**
     * Obtener una cita específica
     */
    @retrofit2.http.GET(value = "api/citas/{id}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object obtenerCitaPorId(@retrofit2.http.Path(value = "id")
    long id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<es.iesgrancapitan.lavaderosepulveda.data.remote.dto.CitaDto>> $completion);
    
    /**
     * Crear una nueva cita
     */
    @retrofit2.http.POST(value = "api/citas")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object crearCita(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    es.iesgrancapitan.lavaderosepulveda.data.remote.dto.CrearCitaRequest cita, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<es.iesgrancapitan.lavaderosepulveda.data.remote.dto.CitaDto>> $completion);
    
    /**
     * Actualizar una cita existente
     */
    @retrofit2.http.PUT(value = "api/citas/{id}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object actualizarCita(@retrofit2.http.Path(value = "id")
    long id, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    es.iesgrancapitan.lavaderosepulveda.data.remote.dto.CrearCitaRequest cita, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<es.iesgrancapitan.lavaderosepulveda.data.remote.dto.CitaDto>> $completion);
    
    /**
     * Cancelar una cita
     */
    @retrofit2.http.DELETE(value = "api/citas/{id}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object cancelarCita(@retrofit2.http.Path(value = "id")
    long id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<es.iesgrancapitan.lavaderosepulveda.data.remote.dto.ApiResponse<kotlin.Unit>>> $completion);
    
    /**
     * Obtener tipos de lavado disponibles
     */
    @retrofit2.http.GET(value = "api/tipos-lavado")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object obtenerTiposLavado(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.List<es.iesgrancapitan.lavaderosepulveda.data.remote.dto.TipoLavadoDto>>> $completion);
    
    /**
     * Obtener horarios disponibles para una fecha
     */
    @retrofit2.http.GET(value = "api/citas/horarios-disponibles")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object obtenerHorariosDisponibles(@retrofit2.http.Query(value = "fecha")
    @org.jetbrains.annotations.NotNull()
    java.lang.String fecha, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.List<java.lang.String>>> $completion);
    
    /**
     * Clasificar vehículo y obtener servicios disponibles
     */
    @retrofit2.http.GET(value = "api/vehicle/classify")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object clasificarVehiculo(@retrofit2.http.Query(value = "model")
    @org.jetbrains.annotations.NotNull()
    java.lang.String modelo, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<es.iesgrancapitan.lavaderosepulveda.data.remote.dto.VehicleClassificationResponse>> $completion);
}