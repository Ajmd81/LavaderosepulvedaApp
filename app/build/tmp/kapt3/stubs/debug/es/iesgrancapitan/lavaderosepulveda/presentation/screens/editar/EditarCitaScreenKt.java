package es.iesgrancapitan.lavaderosepulveda.presentation.screens.editar;

import androidx.compose.foundation.layout.*;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.*;
import androidx.compose.material3.*;
import androidx.compose.runtime.*;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.font.FontWeight;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000V\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a&\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0005H\u0003\u001a(\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007\u001a4\u0010\r\u001a\u00020\u00012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u0005H\u0003\u001a&\u0010\u0013\u001a\u00020\u00012\u001c\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00010\u0005\u00a2\u0006\u0002\b\u0016\u00a2\u0006\u0002\b\u0017H\u0003\u001a\u0018\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0010H\u0003\u001a\u0018\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0010H\u0003\u001a4\u0010\u001f\u001a\u00020\u00012\f\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u000f2\b\u0010\"\u001a\u0004\u0018\u00010\u00102\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u0005H\u0003\u00a8\u0006$"}, d2 = {"DateSelector", "", "selectedDate", "Ljava/time/LocalDate;", "onDateSelected", "Lkotlin/Function1;", "EditarCitaScreen", "citaId", "", "onNavigateBack", "Lkotlin/Function0;", "viewModel", "Les/iesgrancapitan/lavaderosepulveda/presentation/screens/editar/EditarCitaViewModel;", "HorarioSelector", "horarios", "", "", "horaSeleccionada", "onHoraSeleccionada", "InfoCard", "content", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "InfoRow", "label", "value", "SectionHeader", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "title", "TipoLavadoSelector", "tipos", "Les/iesgrancapitan/lavaderosepulveda/domain/model/TipoLavado;", "tipoSeleccionado", "onTipoSeleccionado", "app_debug"})
public final class EditarCitaScreenKt {
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void EditarCitaScreen(long citaId, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onNavigateBack, @org.jetbrains.annotations.NotNull()
    es.iesgrancapitan.lavaderosepulveda.presentation.screens.editar.EditarCitaViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void SectionHeader(androidx.compose.ui.graphics.vector.ImageVector icon, java.lang.String title) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void InfoCard(kotlin.jvm.functions.Function1<? super androidx.compose.foundation.layout.ColumnScope, kotlin.Unit> content) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void InfoRow(java.lang.String label, java.lang.String value) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void DateSelector(java.time.LocalDate selectedDate, kotlin.jvm.functions.Function1<? super java.time.LocalDate, kotlin.Unit> onDateSelected) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void HorarioSelector(java.util.List<java.lang.String> horarios, java.lang.String horaSeleccionada, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onHoraSeleccionada) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    private static final void TipoLavadoSelector(java.util.List<es.iesgrancapitan.lavaderosepulveda.domain.model.TipoLavado> tipos, java.lang.String tipoSeleccionado, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onTipoSeleccionado) {
    }
}