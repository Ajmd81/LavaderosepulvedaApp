package es.iesgrancapitan.lavaderosepulveda.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import es.iesgrancapitan.lavaderosepulveda.data.local.dao.CitaDao
import es.iesgrancapitan.lavaderosepulveda.data.local.entity.CitaEntity
import es.iesgrancapitan.lavaderosepulveda.data.local.entity.Converters

/**
 * Base de datos Room para Lavadero Sepúlveda
 */
@Database(
    entities = [CitaEntity::class],
    version = 2,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class LavaderoDatabase : RoomDatabase() {

    abstract fun citaDao(): CitaDao

    companion object {
        const val DATABASE_NAME = "lavadero_sepulveda_db"
    }
}
