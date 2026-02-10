package es.iesgrancapitan.lavaderosepulveda.presentation.screens.crear.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.*

/**
 * Calendario mensual que muestra la disponibilidad de citas por día
 */
@Composable
fun CalendarioMensual(
    mesActual: YearMonth,
    fechaSeleccionada: LocalDate?,
    disponibilidadPorFecha: Map<LocalDate, Int>,
    onFechaSeleccionada: (LocalDate) -> Unit,
    onMesAnterior: () -> Unit,
    onMesSiguiente: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        // Header con navegación de mes
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onMesAnterior) {
                Text("◀", style = MaterialTheme.typography.titleLarge)
            }
            
            Text(
                text = mesActual.format(DateTimeFormatter.ofPattern("MMMM yyyy", Locale("es", "ES")))
                    .replaceFirstChar { it.uppercase() },
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            
            IconButton(onClick = onMesSiguiente) {
                Text("▶", style = MaterialTheme.typography.titleLarge)
            }
        }
        
        Spacer(modifier = Modifier.height(8.dp))
        
        // Días de la semana
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            listOf("L", "M", "X", "J", "V", "S", "D").forEach { dia ->
                Text(
                    text = dia,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
        
        Spacer(modifier = Modifier.height(8.dp))
        
        // Grid de días del mes
        val primerDiaDelMes = mesActual.atDay(1)
        val ultimoDiaDelMes = mesActual.atEndOfMonth()
        val primerDiaSemana = primerDiaDelMes.dayOfWeek.value // 1 = Lunes, 7 = Domingo
        
        // Calcular días a mostrar
        val diasAMostrar = mutableListOf<LocalDate?>()
        
        // Espacios vacíos antes del primer día
        repeat(primerDiaSemana - 1) {
            diasAMostrar.add(null)
        }
        
        // Días del mes
        var diaActual = primerDiaDelMes
        while (!diaActual.isAfter(ultimoDiaDelMes)) {
            diasAMostrar.add(diaActual)
            diaActual = diaActual.plusDays(1)
        }
        
        // Organizar en semanas
        diasAMostrar.chunked(7).forEach { semana ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                semana.forEach { fecha ->
                    if (fecha != null) {
                        DiaCalendario(
                            fecha = fecha,
                            isSelected = fechaSeleccionada == fecha,
                            citasDisponibles = disponibilidadPorFecha[fecha] ?: 0,
                            onClick = { onFechaSeleccionada(fecha) },
                            modifier = Modifier.weight(1f)
                        )
                    } else {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
                // Rellenar espacios vacíos al final
                repeat(7 - semana.size) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun DiaCalendario(
    fecha: LocalDate,
    isSelected: Boolean,
    citasDisponibles: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val esHoy = fecha == LocalDate.now()
    val esPasado = fecha.isBefore(LocalDate.now())
    val esDomingo = es.iesgrancapitan.lavaderosepulveda.util.CalendarioLaboral.esDomingo(fecha)
    val esFestivo = es.iesgrancapitan.lavaderosepulveda.util.CalendarioLaboral.esFestivo(fecha)
    val estaCerrado = esDomingo || esFestivo
    
    val backgroundColor = when {
        isSelected -> MaterialTheme.colorScheme.primary
        esHoy -> MaterialTheme.colorScheme.primaryContainer
        estaCerrado -> MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.3f)
        esPasado -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
        citasDisponibles > 0 -> MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.3f)
        else -> Color.Transparent
    }
    
    val textColor = when {
        isSelected -> MaterialTheme.colorScheme.onPrimary
        estaCerrado -> MaterialTheme.colorScheme.error
        esPasado -> MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
        else -> MaterialTheme.colorScheme.onSurface
    }
    
    Column(
        modifier = modifier
            .aspectRatio(1f)
            .padding(2.dp)
            .clip(CircleShape)
            .background(backgroundColor)
            .clickable(enabled = !esPasado && !estaCerrado) { onClick() }
            .padding(4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = fecha.dayOfMonth.toString(),
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = if (isSelected || esHoy) FontWeight.Bold else FontWeight.Normal,
            color = textColor
        )
        
        when {
            estaCerrado -> {
                Text(
                    text = if (esFestivo) "🎉" else "🔒",
                    style = MaterialTheme.typography.labelSmall
                )
            }
            citasDisponibles > 0 && !esPasado -> {
                Text(
                    text = citasDisponibles.toString(),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary,
                    fontWeight = FontWeight.Bold
                )
            }
            citasDisponibles == 0 && !esPasado && !estaCerrado -> {
                Text(
                    text = "⚠️",
                    style = MaterialTheme.typography.labelSmall
                )
            }
        }
    }
}
