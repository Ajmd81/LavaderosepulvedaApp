package es.iesgrancapitan.lavaderosepulveda.util;

import java.time.LocalDate;
import java.time.DayOfWeek;

/**
 * Calendario laboral de Córdoba 2026
 * Incluye festivos nacionales, autonómicos y locales
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005J\u0010\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\u0005J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\u0005R\u001c\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2 = {"Les/iesgrancapitan/lavaderosepulveda/util/CalendarioLaboral;", "", "()V", "festivosCordoBa2026", "", "Ljava/time/LocalDate;", "kotlin.jvm.PlatformType", "esDomingo", "", "fecha", "esFestivo", "estaCerrado", "obtenerMensajeCierre", "", "obtenerNombreFestivo", "app_debug"})
public final class CalendarioLaboral {
    
    /**
     * Festivos de Córdoba para 2026
     */
    @org.jetbrains.annotations.NotNull()
    private static final java.util.Set<java.time.LocalDate> festivosCordoBa2026 = null;
    @org.jetbrains.annotations.NotNull()
    public static final es.iesgrancapitan.lavaderosepulveda.util.CalendarioLaboral INSTANCE = null;
    
    private CalendarioLaboral() {
        super();
    }
    
    /**
     * Verifica si una fecha es festivo en Córdoba
     */
    public final boolean esFestivo(@org.jetbrains.annotations.NotNull()
    java.time.LocalDate fecha) {
        return false;
    }
    
    /**
     * Verifica si una fecha es domingo
     */
    public final boolean esDomingo(@org.jetbrains.annotations.NotNull()
    java.time.LocalDate fecha) {
        return false;
    }
    
    /**
     * Verifica si el lavadero está cerrado (domingo o festivo)
     */
    public final boolean estaCerrado(@org.jetbrains.annotations.NotNull()
    java.time.LocalDate fecha) {
        return false;
    }
    
    /**
     * Obtiene el nombre del festivo si aplica
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String obtenerNombreFestivo(@org.jetbrains.annotations.NotNull()
    java.time.LocalDate fecha) {
        return null;
    }
    
    /**
     * Obtiene un mensaje descriptivo si está cerrado
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String obtenerMensajeCierre(@org.jetbrains.annotations.NotNull()
    java.time.LocalDate fecha) {
        return null;
    }
}