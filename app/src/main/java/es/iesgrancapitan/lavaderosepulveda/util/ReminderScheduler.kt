package es.iesgrancapitan.lavaderosepulveda.util

import android.content.Context
import androidx.work.*
import es.iesgrancapitan.lavaderosepulveda.data.worker.CitaReminderWorker
import es.iesgrancapitan.lavaderosepulveda.domain.model.Cita
import java.time.Duration
import java.time.LocalDateTime
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Gestor de programación de recordatorios de citas
 */
@Singleton
class ReminderScheduler @Inject constructor(
    private val context: Context
) {
    
    private val workManager = WorkManager.getInstance(context)
    
    /**
     * Programar recordatorios para una cita
     */
    fun scheduleReminders(cita: Cita) {
        val now = LocalDateTime.now()
        
        // Cancelar recordatorios anteriores si existen
        cancelReminders(cita.id ?: return)
        
        // Recordatorio 24 horas antes
        val oneDayBefore = cita.fechaHora.minusHours(24)
        if (oneDayBefore.isAfter(now)) {
            scheduleReminder(
                citaId = cita.id,
                triggerTime = oneDayBefore,
                tipoRecordatorio = TipoRecordatorio.UN_DIA_ANTES
            )
        }
        
        // Recordatorio 1 hora antes
        val oneHourBefore = cita.fechaHora.minusHours(1)
        if (oneHourBefore.isAfter(now)) {
            scheduleReminder(
                citaId = cita.id,
                triggerTime = oneHourBefore,
                tipoRecordatorio = TipoRecordatorio.UNA_HORA_ANTES
            )
        }
    }
    
    /**
     * Programar un recordatorio individual
     */
    private fun scheduleReminder(
        citaId: Long,
        triggerTime: LocalDateTime,
        tipoRecordatorio: TipoRecordatorio
    ) {
        val now = LocalDateTime.now()
        val delay = Duration.between(now, triggerTime).toMillis()
        
        if (delay <= 0) return // No programar si ya pasó
        
        // Datos para el Worker
        val inputData = Data.Builder()
            .putLong(CitaReminderWorker.KEY_CITA_ID, citaId)
            .putString(CitaReminderWorker.KEY_TIPO_RECORDATORIO, tipoRecordatorio.name)
            .build()
        
        // Crear WorkRequest
        val workRequest = OneTimeWorkRequestBuilder<CitaReminderWorker>()
            .setInitialDelay(delay, TimeUnit.MILLISECONDS)
            .setInputData(inputData)
            .addTag(getWorkTag(citaId, tipoRecordatorio))
            .setConstraints(
                Constraints.Builder()
                    .setRequiredNetworkType(NetworkType.NOT_REQUIRED)
                    .build()
            )
            .build()
        
        // Programar trabajo
        workManager.enqueueUniqueWork(
            getWorkName(citaId, tipoRecordatorio),
            ExistingWorkPolicy.REPLACE,
            workRequest
        )
    }
    
    /**
     * Cancelar recordatorios de una cita
     */
    fun cancelReminders(citaId: Long) {
        TipoRecordatorio.values().forEach { tipo ->
            workManager.cancelUniqueWork(getWorkName(citaId, tipo))
        }
        
        // También cancelar las notificaciones ya mostradas
        NotificationHelper.cancelAppointmentNotifications(context, citaId)
    }
    
    /**
     * Generar nombre único para el trabajo
     */
    private fun getWorkName(citaId: Long, tipo: TipoRecordatorio): String {
        return "${CitaReminderWorker.WORK_NAME_PREFIX}${citaId}_${tipo.name}"
    }
    
    /**
     * Generar tag para el trabajo
     */
    private fun getWorkTag(citaId: Long, tipo: TipoRecordatorio): String {
        return "cita_$citaId"
    }
}
