package es.iesgrancapitan.lavaderosepulveda.util

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import es.iesgrancapitan.lavaderosepulveda.MainActivity
import es.iesgrancapitan.lavaderosepulveda.R

/**
 * Helper para gestionar notificaciones de citas
 */
object NotificationHelper {
    
    private const val CHANNEL_ID = "citas_channel"
    private const val CHANNEL_NAME = "Recordatorios de Citas"
    private const val CHANNEL_DESCRIPTION = "Notificaciones de recordatorios de citas próximas"
    
    /**
     * Crear canal de notificaciones (necesario para Android 8.0+)
     */
    fun createNotificationChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val importance = NotificationManager.IMPORTANCE_HIGH
            val channel = NotificationChannel(CHANNEL_ID, CHANNEL_NAME, importance).apply {
                description = CHANNEL_DESCRIPTION
                enableVibration(true)
                enableLights(true)
            }
            
            val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }
    
    /**
     * Mostrar notificación de recordatorio de cita
     */
    fun showAppointmentReminder(
        context: Context,
        citaId: Long,
        titulo: String,
        mensaje: String,
        tipoRecordatorio: TipoRecordatorio
    ) {
        // Intent para abrir la app al tocar la notificación
        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            putExtra("cita_id", citaId)
        }
        
        val pendingIntent = PendingIntent.getActivity(
            context,
            citaId.toInt(),
            intent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )
        
        // Construir notificación
        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.mipmap.ic_launcher) // Icono pequeño
            .setContentTitle(titulo)
            .setContentText(mensaje)
            .setStyle(NotificationCompat.BigTextStyle().bigText(mensaje))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)
            .setCategory(NotificationCompat.CATEGORY_REMINDER)
            .setVibrate(longArrayOf(0, 500, 250, 500))
            .build()
        
        // Mostrar notificación
        val notificationManager = NotificationManagerCompat.from(context)
        try {
            notificationManager.notify(
                citaId.toInt() + tipoRecordatorio.offset,
                notification
            )
        } catch (e: SecurityException) {
            // El usuario no ha concedido permiso de notificaciones
            e.printStackTrace()
        }
    }
    
    /**
     * Cancelar notificaciones de una cita
     */
    fun cancelAppointmentNotifications(context: Context, citaId: Long) {
        val notificationManager = NotificationManagerCompat.from(context)
        
        // Cancelar ambos tipos de recordatorios
        TipoRecordatorio.values().forEach { tipo ->
            notificationManager.cancel(citaId.toInt() + tipo.offset)
        }
    }
}

/**
 * Tipos de recordatorio con offset para IDs únicos
 */
enum class TipoRecordatorio(val offset: Int) {
    UN_DIA_ANTES(1000),
    UNA_HORA_ANTES(2000)
}
