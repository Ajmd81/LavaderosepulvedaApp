package es.iesgrancapitan.lavaderosepulveda

import android.app.Application
import androidx.hilt.work.HiltWorkerFactory
import androidx.work.Configuration
import dagger.hilt.android.HiltAndroidApp
import es.iesgrancapitan.lavaderosepulveda.util.NotificationHelper
import javax.inject.Inject

/**
 * Clase de aplicación principal
 * Anotada con @HiltAndroidApp para habilitar Hilt
 */
@HiltAndroidApp
class LavaderoApplication : Application(), Configuration.Provider {
    
    @Inject
    lateinit var workerFactory: HiltWorkerFactory
    
    override fun onCreate() {
        super.onCreate()
        
        // Crear canal de notificaciones
        NotificationHelper.createNotificationChannel(this)
    }
    
    override val workManagerConfiguration: Configuration
        get() = Configuration.Builder()
            .setWorkerFactory(workerFactory)
            .build()
}
