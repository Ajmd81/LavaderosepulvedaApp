package es.iesgrancapitan.lavaderosepulveda.presentation.screens.crear.components;

import androidx.compose.foundation.layout.*;
import androidx.compose.material3.*;
import androidx.compose.runtime.*;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.*;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001ah\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007\u001a8\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0003\u00a8\u0006\u0016"}, d2 = {"CalendarioMensual", "", "mesActual", "Ljava/time/YearMonth;", "fechaSeleccionada", "Ljava/time/LocalDate;", "disponibilidadPorFecha", "", "", "onFechaSeleccionada", "Lkotlin/Function1;", "onMesAnterior", "Lkotlin/Function0;", "onMesSiguiente", "modifier", "Landroidx/compose/ui/Modifier;", "DiaCalendario", "fecha", "isSelected", "", "citasDisponibles", "onClick", "app_debug"})
public final class CalendarioMensualKt {
    
    /**
     * Calendario mensual que muestra la disponibilidad de citas por día
     */
    @androidx.compose.runtime.Composable()
    public static final void CalendarioMensual(@org.jetbrains.annotations.NotNull()
    java.time.YearMonth mesActual, @org.jetbrains.annotations.Nullable()
    java.time.LocalDate fechaSeleccionada, @org.jetbrains.annotations.NotNull()
    java.util.Map<java.time.LocalDate, java.lang.Integer> disponibilidadPorFecha, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.time.LocalDate, kotlin.Unit> onFechaSeleccionada, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onMesAnterior, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onMesSiguiente, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void DiaCalendario(java.time.LocalDate fecha, boolean isSelected, int citasDisponibles, kotlin.jvm.functions.Function0<kotlin.Unit> onClick, androidx.compose.ui.Modifier modifier) {
    }
}