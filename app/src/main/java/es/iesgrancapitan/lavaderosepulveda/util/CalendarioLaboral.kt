package es.iesgrancapitan.lavaderosepulveda.util

import java.time.LocalDate
import java.time.DayOfWeek

/**
 * Calendario laboral de Córdoba 2026
 * Incluye festivos nacionales, autonómicos y locales
 */
object CalendarioLaboral {
    
    /**
     * Festivos de Córdoba para 2026
     */
    private val festivosCordoBa2026 = setOf(
        // ENERO
        LocalDate.of(2026, 1, 1),   // Año Nuevo
        LocalDate.of(2026, 1, 6),   // Reyes Magos
        
        // FEBRERO
        LocalDate.of(2026, 2, 28),  // Día de Andalucía
        
        // ABRIL
        LocalDate.of(2026, 4, 2),   // Jueves Santo
        LocalDate.of(2026, 4, 3),   // Viernes Santo
        
        // MAYO
        LocalDate.of(2026, 5, 1),   // Fiesta del Trabajo
        
        // MAYO - Festivo Local Córdoba
        LocalDate.of(2026, 5, 25),  // Nuestra Señora de la Salud (festivo local Córdoba)
        
        // AGOSTO
        LocalDate.of(2026, 8, 15),  // Asunción de la Virgen
        
        // OCTUBRE
        LocalDate.of(2026, 10, 12), // Fiesta Nacional de España
        
        // NOVIEMBRE
        LocalDate.of(2026, 11, 2),  // Todos los Santos (trasladado desde domingo 1)
        
        // DICIEMBRE
        LocalDate.of(2026, 12, 7),  // Día de la Constitución (trasladado desde domingo 6)
        LocalDate.of(2026, 12, 8),  // Inmaculada Concepción
        LocalDate.of(2026, 12, 25)  // Navidad
    )
    
    /**
     * Verifica si una fecha es festivo en Córdoba
     */
    fun esFestivo(fecha: LocalDate): Boolean {
        return festivosCordoBa2026.contains(fecha)
    }
    
    /**
     * Verifica si una fecha es domingo
     */
    fun esDomingo(fecha: LocalDate): Boolean {
        return fecha.dayOfWeek == DayOfWeek.SUNDAY
    }
    
    /**
     * Verifica si el lavadero está cerrado (domingo o festivo)
     */
    fun estaCerrado(fecha: LocalDate): Boolean {
        return esDomingo(fecha) || esFestivo(fecha)
    }
    
    /**
     * Obtiene el nombre del festivo si aplica
     */
    fun obtenerNombreFestivo(fecha: LocalDate): String? {
        return when (fecha) {
            LocalDate.of(2026, 1, 1) -> "Año Nuevo"
            LocalDate.of(2026, 1, 6) -> "Reyes Magos"
            LocalDate.of(2026, 2, 28) -> "Día de Andalucía"
            LocalDate.of(2026, 4, 2) -> "Jueves Santo"
            LocalDate.of(2026, 4, 3) -> "Viernes Santo"
            LocalDate.of(2026, 5, 1) -> "Fiesta del Trabajo"
            LocalDate.of(2026, 5, 25) -> "Nuestra Señora de la Salud"
            LocalDate.of(2026, 8, 15) -> "Asunción de la Virgen"
            LocalDate.of(2026, 10, 12) -> "Fiesta Nacional de España"
            LocalDate.of(2026, 11, 2) -> "Todos los Santos"
            LocalDate.of(2026, 12, 7) -> "Día de la Constitución"
            LocalDate.of(2026, 12, 8) -> "Inmaculada Concepción"
            LocalDate.of(2026, 12, 25) -> "Navidad"
            else -> null
        }
    }
    
    /**
     * Obtiene un mensaje descriptivo si está cerrado
     */
    fun obtenerMensajeCierre(fecha: LocalDate): String? {
        return when {
            esDomingo(fecha) -> "⚠️ El lavadero permanece cerrado los domingos"
            esFestivo(fecha) -> {
                val nombreFestivo = obtenerNombreFestivo(fecha)
                "⚠️ El lavadero permanece cerrado por festivo: $nombreFestivo"
            }
            else -> null
        }
    }
}
