package es.iesgrancapitan.lavaderosepulveda.data.local;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import es.iesgrancapitan.lavaderosepulveda.data.local.dao.CitaDao;
import es.iesgrancapitan.lavaderosepulveda.data.local.entity.CitaEntity;
import es.iesgrancapitan.lavaderosepulveda.data.local.entity.Converters;

/**
 * Base de datos Room para Lavadero Sepúlveda
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\'\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&\u00a8\u0006\u0006"}, d2 = {"Les/iesgrancapitan/lavaderosepulveda/data/local/LavaderoDatabase;", "Landroidx/room/RoomDatabase;", "()V", "citaDao", "Les/iesgrancapitan/lavaderosepulveda/data/local/dao/CitaDao;", "Companion", "app_debug"})
@androidx.room.Database(entities = {es.iesgrancapitan.lavaderosepulveda.data.local.entity.CitaEntity.class}, version = 2, exportSchema = false)
@androidx.room.TypeConverters(value = {es.iesgrancapitan.lavaderosepulveda.data.local.entity.Converters.class})
public abstract class LavaderoDatabase extends androidx.room.RoomDatabase {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String DATABASE_NAME = "lavadero_sepulveda_db";
    @org.jetbrains.annotations.NotNull()
    public static final es.iesgrancapitan.lavaderosepulveda.data.local.LavaderoDatabase.Companion Companion = null;
    
    public LavaderoDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract es.iesgrancapitan.lavaderosepulveda.data.local.dao.CitaDao citaDao();
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Les/iesgrancapitan/lavaderosepulveda/data/local/LavaderoDatabase$Companion;", "", "()V", "DATABASE_NAME", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}