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
 * Tipos de recordatorio con offset para IDs únicos
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t"}, d2 = {"Les/iesgrancapitan/lavaderosepulveda/util/TipoRecordatorio;", "", "offset", "", "(Ljava/lang/String;II)V", "getOffset", "()I", "UN_DIA_ANTES", "UNA_HORA_ANTES", "app_debug"})
public enum TipoRecordatorio {
    /*public static final*/ UN_DIA_ANTES /* = new UN_DIA_ANTES(0) */,
    /*public static final*/ UNA_HORA_ANTES /* = new UNA_HORA_ANTES(0) */;
    private final int offset = 0;
    
    TipoRecordatorio(int offset) {
    }
    
    public final int getOffset() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public static kotlin.enums.EnumEntries<es.iesgrancapitan.lavaderosepulveda.util.TipoRecordatorio> getEntries() {
        return null;
    }
}