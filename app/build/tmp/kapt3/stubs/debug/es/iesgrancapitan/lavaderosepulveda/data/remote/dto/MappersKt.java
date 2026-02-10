package es.iesgrancapitan.lavaderosepulveda.data.remote.dto;

import es.iesgrancapitan.lavaderosepulveda.domain.model.Cita;
import es.iesgrancapitan.lavaderosepulveda.domain.model.EstadoCita;
import es.iesgrancapitan.lavaderosepulveda.domain.model.TipoLavado;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000*\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0002\u001a\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001H\u0002\u001a\u0018\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0001H\u0002\u001a\n\u0010\t\u001a\u00020\n*\u00020\u000b\u001a\n\u0010\f\u001a\u00020\u000b*\u00020\r\u001a\n\u0010\f\u001a\u00020\u000e*\u00020\u000f\u00a8\u0006\u0010"}, d2 = {"mapTipoLavadoIdToDescripcion", "", "id", "parseDateTime", "Ljava/time/LocalDateTime;", "dateTimeString", "parseFechaHora", "fecha", "hora", "toCrearCitaRequest", "Les/iesgrancapitan/lavaderosepulveda/data/remote/dto/CrearCitaRequest;", "Les/iesgrancapitan/lavaderosepulveda/domain/model/Cita;", "toDomain", "Les/iesgrancapitan/lavaderosepulveda/data/remote/dto/CitaDto;", "Les/iesgrancapitan/lavaderosepulveda/domain/model/TipoLavado;", "Les/iesgrancapitan/lavaderosepulveda/data/remote/dto/TipoLavadoDto;", "app_debug"})
public final class MappersKt {
    
    /**
     * Mapeo de IDs de TipoLavado (enums) a descripciones legibles
     * Esto se usa cuando el backend envía el ID enum en lugar de la descripción
     */
    private static final java.lang.String mapTipoLavadoIdToDescripcion(java.lang.String id) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public static final es.iesgrancapitan.lavaderosepulveda.domain.model.Cita toDomain(@org.jetbrains.annotations.NotNull()
    es.iesgrancapitan.lavaderosepulveda.data.remote.dto.CitaDto $this$toDomain) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public static final es.iesgrancapitan.lavaderosepulveda.data.remote.dto.CrearCitaRequest toCrearCitaRequest(@org.jetbrains.annotations.NotNull()
    es.iesgrancapitan.lavaderosepulveda.domain.model.Cita $this$toCrearCitaRequest) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public static final es.iesgrancapitan.lavaderosepulveda.domain.model.TipoLavado toDomain(@org.jetbrains.annotations.NotNull()
    es.iesgrancapitan.lavaderosepulveda.data.remote.dto.TipoLavadoDto $this$toDomain) {
        return null;
    }
    
    /**
     * Combina fecha y hora separadas del backend en un LocalDateTime
     * Formato backend: fecha="2026-02-09", hora="08:00"
     */
    private static final java.time.LocalDateTime parseFechaHora(java.lang.String fecha, java.lang.String hora) {
        return null;
    }
    
    /**
     * Parsea una fecha en formato ISO 8601 o variantes comunes
     */
    private static final java.time.LocalDateTime parseDateTime(java.lang.String dateTimeString) {
        return null;
    }
}