package es.iesgrancapitan.lavaderosepulveda.presentation.screens.crear;

import androidx.compose.foundation.layout.*;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.*;
import androidx.compose.material3.*;
import androidx.compose.runtime.*;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardCapitalization;
import es.iesgrancapitan.lavaderosepulveda.domain.model.TipoLavado;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000B\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\u001a(\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007\u001a0\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0003\u001a&\u0010\u0010\u001a\u00020\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\n2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\u0013H\u0003\u001a4\u0010\u0014\u001a\u00020\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00032\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0013H\u0003\u001a \u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\fH\u0003\u00a8\u0006\u001d"}, d2 = {"CrearCitaScreen", "", "telefono", "", "onNavigateBack", "Lkotlin/Function0;", "viewModel", "Les/iesgrancapitan/lavaderosepulveda/presentation/screens/crear/CrearCitaViewModel;", "FechaChip", "fecha", "Ljava/time/LocalDate;", "isSelected", "", "onClick", "modifier", "Landroidx/compose/ui/Modifier;", "FechaSelectorGrid", "fechaSeleccionada", "onFechaSeleccionada", "Lkotlin/Function1;", "HorariosSelectorGrid", "horarios", "", "horaSeleccionada", "onHoraSeleccionada", "SectionHeader", "number", "title", "enabled", "app_debug"})
public final class CrearCitaScreenKt {
    
    /**
     * Pantalla para crear una nueva cita
     * Flujo: Fecha/Hora → Modelo Vehículo → Tipo Lavado → Observaciones
     */
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void CrearCitaScreen(@org.jetbrains.annotations.NotNull()
    java.lang.String telefono, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onNavigateBack, @org.jetbrains.annotations.NotNull()
    es.iesgrancapitan.lavaderosepulveda.presentation.screens.crear.CrearCitaViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void SectionHeader(java.lang.String number, java.lang.String title, boolean enabled) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void FechaSelectorGrid(java.time.LocalDate fechaSeleccionada, kotlin.jvm.functions.Function1<? super java.time.LocalDate, kotlin.Unit> onFechaSeleccionada) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void FechaChip(java.time.LocalDate fecha, boolean isSelected, kotlin.jvm.functions.Function0<kotlin.Unit> onClick, androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void HorariosSelectorGrid(java.util.List<java.lang.String> horarios, java.lang.String horaSeleccionada, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onHoraSeleccionada) {
    }
}