package es.iesgrancapitan.lavaderosepulveda.presentation.screens.detalle;

import androidx.compose.foundation.layout.*;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.*;
import androidx.compose.material3.*;
import androidx.compose.runtime.*;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.font.FontWeight;
import es.iesgrancapitan.lavaderosepulveda.domain.model.Cita;
import es.iesgrancapitan.lavaderosepulveda.domain.model.EstadoCita;
import es.iesgrancapitan.lavaderosepulveda.presentation.theme.*;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000V\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a6\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0003\u001a\u0018\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0003\u001a>\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0007\u001a\u0010\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0016H\u0003\u001a6\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001a2\u001c\u0010\u001b\u001a\u0018\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00010\u0011\u00a2\u0006\u0002\b\u001d\u00a2\u0006\u0002\b\u001eH\u0003\u00a8\u0006\u001f"}, d2 = {"CitaDetalleContent", "", "cita", "Les/iesgrancapitan/lavaderosepulveda/domain/model/Cita;", "onCancelarClick", "Lkotlin/Function0;", "onEditClick", "modifier", "Landroidx/compose/ui/Modifier;", "DetailRow", "label", "", "value", "DetalleScreen", "citaId", "", "onBackClick", "Lkotlin/Function1;", "viewModel", "Les/iesgrancapitan/lavaderosepulveda/presentation/screens/detalle/DetalleViewModel;", "EstadoCard", "estado", "Les/iesgrancapitan/lavaderosepulveda/domain/model/EstadoCita;", "InfoCard", "title", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "content", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "app_debug"})
public final class DetalleScreenKt {
    
    /**
     * Pantalla de detalle de una cita
     */
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void DetalleScreen(long citaId, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onBackClick, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> onEditClick, @org.jetbrains.annotations.NotNull()
    es.iesgrancapitan.lavaderosepulveda.presentation.screens.detalle.DetalleViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void CitaDetalleContent(es.iesgrancapitan.lavaderosepulveda.domain.model.Cita cita, kotlin.jvm.functions.Function0<kotlin.Unit> onCancelarClick, kotlin.jvm.functions.Function0<kotlin.Unit> onEditClick, androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void EstadoCard(es.iesgrancapitan.lavaderosepulveda.domain.model.EstadoCita estado) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void InfoCard(java.lang.String title, androidx.compose.ui.graphics.vector.ImageVector icon, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.layout.ColumnScope, kotlin.Unit> content) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void DetailRow(java.lang.String label, java.lang.String value) {
    }
}