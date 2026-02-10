package es.iesgrancapitan.lavaderosepulveda.util;

import android.content.Context;
import androidx.work.*;
import es.iesgrancapitan.lavaderosepulveda.data.worker.CitaReminderWorker;
import es.iesgrancapitan.lavaderosepulveda.domain.model.Cita;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import javax.inject.Singleton;

/**
 * Gestor de programación de recordatorios de citas
 */
@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0018\u0010\u000f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0002J \u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000eH\u0002J\u000e\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2 = {"Les/iesgrancapitan/lavaderosepulveda/util/ReminderScheduler;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "workManager", "Landroidx/work/WorkManager;", "cancelReminders", "", "citaId", "", "getWorkName", "", "tipo", "Les/iesgrancapitan/lavaderosepulveda/util/TipoRecordatorio;", "getWorkTag", "scheduleReminder", "triggerTime", "Ljava/time/LocalDateTime;", "tipoRecordatorio", "scheduleReminders", "cita", "Les/iesgrancapitan/lavaderosepulveda/domain/model/Cita;", "app_debug"})
public final class ReminderScheduler {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.work.WorkManager workManager = null;
    
    @javax.inject.Inject()
    public ReminderScheduler(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    /**
     * Programar recordatorios para una cita
     */
    public final void scheduleReminders(@org.jetbrains.annotations.NotNull()
    es.iesgrancapitan.lavaderosepulveda.domain.model.Cita cita) {
    }
    
    /**
     * Programar un recordatorio individual
     */
    private final void scheduleReminder(long citaId, java.time.LocalDateTime triggerTime, es.iesgrancapitan.lavaderosepulveda.util.TipoRecordatorio tipoRecordatorio) {
    }
    
    /**
     * Cancelar recordatorios de una cita
     */
    public final void cancelReminders(long citaId) {
    }
    
    /**
     * Generar nombre único para el trabajo
     */
    private final java.lang.String getWorkName(long citaId, es.iesgrancapitan.lavaderosepulveda.util.TipoRecordatorio tipo) {
        return null;
    }
    
    /**
     * Generar tag para el trabajo
     */
    private final java.lang.String getWorkTag(long citaId, es.iesgrancapitan.lavaderosepulveda.util.TipoRecordatorio tipo) {
        return null;
    }
}