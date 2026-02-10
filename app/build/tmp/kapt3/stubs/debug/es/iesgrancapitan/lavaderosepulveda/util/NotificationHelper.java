package es.iesgrancapitan.lavaderosepulveda.util;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import es.iesgrancapitan.lavaderosepulveda.MainActivity;
import es.iesgrancapitan.lavaderosepulveda.R;

/**
 * Helper para gestionar notificaciones de citas
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ.\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2 = {"Les/iesgrancapitan/lavaderosepulveda/util/NotificationHelper;", "", "()V", "CHANNEL_DESCRIPTION", "", "CHANNEL_ID", "CHANNEL_NAME", "cancelAppointmentNotifications", "", "context", "Landroid/content/Context;", "citaId", "", "createNotificationChannel", "showAppointmentReminder", "titulo", "mensaje", "tipoRecordatorio", "Les/iesgrancapitan/lavaderosepulveda/util/TipoRecordatorio;", "app_debug"})
public final class NotificationHelper {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String CHANNEL_ID = "citas_channel";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String CHANNEL_NAME = "Recordatorios de Citas";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String CHANNEL_DESCRIPTION = "Notificaciones de recordatorios de citas pr\u00f3ximas";
    @org.jetbrains.annotations.NotNull()
    public static final es.iesgrancapitan.lavaderosepulveda.util.NotificationHelper INSTANCE = null;
    
    private NotificationHelper() {
        super();
    }
    
    /**
     * Crear canal de notificaciones (necesario para Android 8.0+)
     */
    public final void createNotificationChannel(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    /**
     * Mostrar notificación de recordatorio de cita
     */
    public final void showAppointmentReminder(@org.jetbrains.annotations.NotNull()
    android.content.Context context, long citaId, @org.jetbrains.annotations.NotNull()
    java.lang.String titulo, @org.jetbrains.annotations.NotNull()
    java.lang.String mensaje, @org.jetbrains.annotations.NotNull()
    es.iesgrancapitan.lavaderosepulveda.util.TipoRecordatorio tipoRecordatorio) {
    }
    
    /**
     * Cancelar notificaciones de una cita
     */
    public final void cancelAppointmentNotifications(@org.jetbrains.annotations.NotNull()
    android.content.Context context, long citaId) {
    }
}