package es.iesgrancapitan.lavaderosepulveda.data.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import es.iesgrancapitan.lavaderosepulveda.domain.repository.CitaRepository
import es.iesgrancapitan.lavaderosepulveda.util.NotificationHelper
import es.iesgrancapitan.lavaderosepulveda.util.Resource
import es.iesgrancapitan.lavaderosepulveda.util.TipoRecordatorio
import java.time.format.DateTimeFormatter

/**
 * Worker que ejecuta recordatorios de citas programadas
 */
@HiltWorker
class CitaReminderWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val repository: CitaRepository
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        val citaId = inputData.getLong(KEY_CITA_ID, -1L)
        val tipoRecordatorio = inputData.getString(KEY_TIPO_RECORDATORIO) ?: return Result.failure()
        
        if (citaId == -1L) return Result.failure()
        
        return try {
            // Obtener la cita
            when (val result = repository.obtenerCitaPorId(citaId)) {
                is Resource.Success -> {
                    val cita = result.data ?: return Result.failure()
                    
                    // Formatear fecha y hora
                    val fechaFormateada = cita.fechaHora.format(
                        DateTimeFormatter.ofPattern("dd/MM/yyyy")
                    )
                    val horaFormateada = cita.fechaHora.format(
                        DateTimeFormatter.ofPattern("HH:mm")
                    )
                    
                    // Crear mensaje según el tipo de recordatorio
                    val (titulo, mensaje) = when (tipoRecordatorio) {
                        TipoRecordatorio.UN_DIA_ANTES.name -> {
                            "Recordatorio: Cita mañana" to
                            "Tu cita de ${cita.tipoLavado} está programada para mañana $horaFormateada"
                        }
                        TipoRecordatorio.UNA_HORA_ANTES.name -> {
                            "¡Tu cita es en 1 hora!" to
                            "Tienes una cita de ${cita.tipoLavado} a las $horaFormateada"
                        }
                        else -> return Result.failure()
                    }
                    
                    // Mostrar notificación
                    NotificationHelper.showAppointmentReminder(
                        context = applicationContext,
                        citaId = citaId,
                        titulo = titulo,
                        mensaje = mensaje,
                        tipoRecordatorio = TipoRecordatorio.valueOf(tipoRecordatorio)
                    )
                    
                    Result.success()
                }
                is Resource.Error -> Result.failure()
                is Resource.Loading -> Result.retry()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            Result.failure()
        }
    }
    
    companion object {
        const val KEY_CITA_ID = "cita_id"
        const val KEY_TIPO_RECORDATORIO = "tipo_recordatorio"
        const val WORK_NAME_PREFIX = "cita_reminder_"
    }
}
