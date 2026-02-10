package es.iesgrancapitan.lavaderosepulveda.data.local.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverter;
import es.iesgrancapitan.lavaderosepulveda.domain.model.Cita;
import es.iesgrancapitan.lavaderosepulveda.domain.model.EstadoCita;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * TypeConverters para Room
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007J\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0007\u00a8\u0006\t"}, d2 = {"Les/iesgrancapitan/lavaderosepulveda/data/local/entity/Converters;", "", "()V", "dateToTimestamp", "", "date", "Ljava/time/LocalDateTime;", "fromTimestamp", "value", "app_debug"})
public final class Converters {
    
    public Converters() {
        super();
    }
    
    @androidx.room.TypeConverter()
    @org.jetbrains.annotations.Nullable()
    public final java.time.LocalDateTime fromTimestamp(@org.jetbrains.annotations.Nullable()
    java.lang.String value) {
        return null;
    }
    
    @androidx.room.TypeConverter()
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String dateToTimestamp(@org.jetbrains.annotations.Nullable()
    java.time.LocalDateTime date) {
        return null;
    }
}