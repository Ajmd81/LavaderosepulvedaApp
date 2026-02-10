package es.iesgrancapitan.lavaderosepulveda.data.worker;

import android.content.Context;
import androidx.hilt.work.HiltWorker;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import dagger.assisted.Assisted;
import dagger.assisted.AssistedInject;
import es.iesgrancapitan.lavaderosepulveda.domain.repository.CitaRepository;
import es.iesgrancapitan.lavaderosepulveda.util.NotificationHelper;
import es.iesgrancapitan.lavaderosepulveda.util.Resource;
import es.iesgrancapitan.lavaderosepulveda.util.TipoRecordatorio;
import java.time.format.DateTimeFormatter;

/**
 * Worker que ejecuta recordatorios de citas programadas
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB#\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000bR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2 = {"Les/iesgrancapitan/lavaderosepulveda/data/worker/CitaReminderWorker;", "Landroidx/work/CoroutineWorker;", "context", "Landroid/content/Context;", "params", "Landroidx/work/WorkerParameters;", "repository", "Les/iesgrancapitan/lavaderosepulveda/domain/repository/CitaRepository;", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Les/iesgrancapitan/lavaderosepulveda/domain/repository/CitaRepository;)V", "doWork", "Landroidx/work/ListenableWorker$Result;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_debug"})
@androidx.hilt.work.HiltWorker()
public final class CitaReminderWorker extends androidx.work.CoroutineWorker {
    @org.jetbrains.annotations.NotNull()
    private final es.iesgrancapitan.lavaderosepulveda.domain.repository.CitaRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String KEY_CITA_ID = "cita_id";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String KEY_TIPO_RECORDATORIO = "tipo_recordatorio";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String WORK_NAME_PREFIX = "cita_reminder_";
    @org.jetbrains.annotations.NotNull()
    public static final es.iesgrancapitan.lavaderosepulveda.data.worker.CitaReminderWorker.Companion Companion = null;
    
    @dagger.assisted.AssistedInject()
    public CitaReminderWorker(@dagger.assisted.Assisted()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context, @dagger.assisted.Assisted()
    @org.jetbrains.annotations.NotNull()
    androidx.work.WorkerParameters params, @org.jetbrains.annotations.NotNull()
    es.iesgrancapitan.lavaderosepulveda.domain.repository.CitaRepository repository) {
        super(null, null);
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object doWork(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super androidx.work.ListenableWorker.Result> $completion) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2 = {"Les/iesgrancapitan/lavaderosepulveda/data/worker/CitaReminderWorker$Companion;", "", "()V", "KEY_CITA_ID", "", "KEY_TIPO_RECORDATORIO", "WORK_NAME_PREFIX", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}