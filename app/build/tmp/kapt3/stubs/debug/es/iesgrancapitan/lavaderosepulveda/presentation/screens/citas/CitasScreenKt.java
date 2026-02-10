package es.iesgrancapitan.lavaderosepulveda.presentation.screens.citas;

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

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000F\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u001a.\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003\u001aJ\u0010\u0007\u001a\u00020\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0003\u001a`\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u0016H\u0007\u001a\u0012\u0010\u0017\u001a\u00020\u00012\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0003\u001ab\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00122\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0003\u001a\u0010\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u001dH\u0003\u00a8\u0006\u001e"}, d2 = {"CitaCard", "", "cita", "Les/iesgrancapitan/lavaderosepulveda/domain/model/Cita;", "onClick", "Lkotlin/Function0;", "onEditClick", "CitasList", "citas", "", "onCitaClick", "Lkotlin/Function1;", "", "onEditCita", "modifier", "Landroidx/compose/ui/Modifier;", "CitasScreen", "telefono", "", "onCrearCita", "onLogout", "viewModel", "Les/iesgrancapitan/lavaderosepulveda/presentation/screens/citas/CitasViewModel;", "EmptyState", "ErrorState", "message", "onRetry", "EstadoChip", "estado", "Les/iesgrancapitan/lavaderosepulveda/domain/model/EstadoCita;", "app_debug"})
public final class CitasScreenKt {
    
    /**
     * Pantalla principal de lista de citas
     */
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void CitasScreen(@org.jetbrains.annotations.NotNull()
    java.lang.String telefono, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> onCitaClick, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onCrearCita, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onLogout, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> onEditCita, @org.jetbrains.annotations.NotNull()
    es.iesgrancapitan.lavaderosepulveda.presentation.screens.citas.CitasViewModel viewModel) {
    }
    
    /**
     * Lista de citas
     */
    @androidx.compose.runtime.Composable()
    private static final void CitasList(java.util.List<es.iesgrancapitan.lavaderosepulveda.domain.model.Cita> citas, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> onCitaClick, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> onEditCita, androidx.compose.ui.Modifier modifier) {
    }
    
    /**
     * Tarjeta individual de cita
     */
    @androidx.compose.runtime.Composable()
    private static final void CitaCard(es.iesgrancapitan.lavaderosepulveda.domain.model.Cita cita, kotlin.jvm.functions.Function0<kotlin.Unit> onClick, kotlin.jvm.functions.Function0<kotlin.Unit> onEditClick) {
    }
    
    /**
     * Chip de estado de cita
     */
    @androidx.compose.runtime.Composable()
    private static final void EstadoChip(es.iesgrancapitan.lavaderosepulveda.domain.model.EstadoCita estado) {
    }
    
    /**
     * Estado vacío (sin citas)
     */
    @androidx.compose.runtime.Composable()
    private static final void EmptyState(androidx.compose.ui.Modifier modifier) {
    }
    
    /**
     * Estado de error
     */
    @androidx.compose.runtime.Composable()
    private static final void ErrorState(java.lang.String message, java.util.List<es.iesgrancapitan.lavaderosepulveda.domain.model.Cita> citas, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> onCitaClick, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> onEditCita, kotlin.jvm.functions.Function0<kotlin.Unit> onRetry, androidx.compose.ui.Modifier modifier) {
    }
}