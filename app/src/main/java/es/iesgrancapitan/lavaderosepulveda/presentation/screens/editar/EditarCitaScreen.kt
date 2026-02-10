package es.iesgrancapitan.lavaderosepulveda.presentation.screens.editar

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditarCitaScreen(
    citaId: Long,
    onNavigateBack: () -> Unit,
    viewModel: EditarCitaViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(citaId) {
        viewModel.cargarCita(citaId)
    }

    LaunchedEffect(uiState.citaGuardada) {
        if (uiState.citaGuardada) {
            onNavigateBack()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Editar Cita",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        if (uiState.isLoading && uiState.citaOriginal == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // DATOS DEL CLIENTE (Solo lectura)
                item {
                    SectionHeader(
                        icon = Icons.Default.Person,
                        title = "Datos del Cliente"
                    )
                    InfoCard {
                        InfoRow(label = "Nombre", value = uiState.clienteNombre)
                        InfoRow(label = "Teléfono", value = uiState.clienteTelefono)
                        uiState.clienteEmail?.let {
                            InfoRow(label = "Email", value = it)
                        }
                    }
                }

                // VEHÍCULO (Solo lectura)
                item {
                    SectionHeader(
                        icon = Icons.Default.DirectionsCar,
                        title = "Vehículo"
                    )
                    InfoCard {
                        InfoRow(label = "Matrícula", value = uiState.vehiculoMatricula)
                        uiState.vehiculoModelo?.let { modelo ->
                            val vehiculo = if (uiState.vehiculoMarca != null) {
                                "${uiState.vehiculoMarca} $modelo"
                            } else {
                                modelo
                            }
                            InfoRow(label = "Modelo", value = vehiculo)
                        }
                    }
                    
                    Text(
                        text = "💡 Si necesitas cambiar de vehículo, indícalo en Observaciones",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 8.dp, start = 4.dp)
                    )
                }

                // FECHA
                item {
                    SectionHeader(
                        icon = Icons.Default.CalendarToday,
                        title = "Fecha"
                    )
                    DateSelector(
                        selectedDate = uiState.fechaSeleccionada,
                        onDateSelected = { viewModel.seleccionarFecha(it) }
                    )
                }

                // HORA
                if (uiState.fechaSeleccionada != null) {
                    item {
                        SectionHeader(
                            icon = Icons.Default.Schedule,
                            title = "Hora"
                        )
                        HorarioSelector(
                            horarios = uiState.horariosDisponibles,
                            horaSeleccionada = uiState.horaSeleccionada,
                            onHoraSeleccionada = { viewModel.seleccionarHora(it) }
                        )
                    }
                }

                // TIPO DE LAVADO
                if (uiState.horaSeleccionada != null) {
                    item {
                        SectionHeader(
                            icon = Icons.Default.LocalCarWash,
                            title = "Tipo de Lavado"
                        )
                        TipoLavadoSelector(
                            tipos = uiState.tiposLavado,
                            tipoSeleccionado = uiState.tipoLavadoSeleccionado,
                            onTipoSeleccionado = { viewModel.seleccionarTipoLavado(it) }
                        )
                    }
                }

                // OBSERVACIONES
                if (uiState.tipoLavadoSeleccionado != null) {
                    item {
                        SectionHeader(
                            icon = Icons.Default.Notes,
                            title = "Observaciones"
                        )
                        OutlinedTextField(
                            value = uiState.observaciones,
                            onValueChange = { viewModel.actualizarObservaciones(it) },
                            label = { Text("Observaciones") },
                            placeholder = { Text("Cambio de vehículo, detalles especiales...") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(120.dp),
                            maxLines = 4
                        )
                    }
                }

                // ERROR
                if (uiState.error != null) {
                    item {
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.errorContainer
                            )
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Error,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onErrorContainer
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(
                                    text = uiState.error!!,
                                    color = MaterialTheme.colorScheme.onErrorContainer
                                )
                            }
                        }
                    }
                }

                // BOTÓN GUARDAR
                item {
                    Button(
                        onClick = { viewModel.guardarCambios() },
                        modifier = Modifier.fillMaxWidth(),
                        enabled = !uiState.isLoading
                    ) {
                        if (uiState.isLoading) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(24.dp),
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                        } else {
                            Icon(imageVector = Icons.Default.Save, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Guardar Cambios")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SectionHeader(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(vertical = 8.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun InfoCard(content: @Composable ColumnScope.() -> Unit) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            content = content
        )
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
private fun DateSelector(
    selectedDate: LocalDate?,
    onDateSelected: (LocalDate) -> Unit
) {
    val dates = remember { (0..13).map { LocalDate.now().plusDays(it.toLong()) } }
    
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        dates.forEach { date ->
            val isSelected = selectedDate == date
            val isToday = date == LocalDate.now()
            val esDomingo = es.iesgrancapitan.lavaderosepulveda.util.CalendarioLaboral.esDomingo(date)
            val esFestivo = es.iesgrancapitan.lavaderosepulveda.util.CalendarioLaboral.esFestivo(date)
            val estaCerrado = esDomingo || esFestivo
            
            FilterChip(
                selected = isSelected,
                onClick = { onDateSelected(date) },
                label = {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = if (isToday) "HOY" else date.format(DateTimeFormatter.ofPattern("dd")),
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = if (isSelected || isToday) FontWeight.Bold else FontWeight.Normal,
                            color = if (estaCerrado) MaterialTheme.colorScheme.error else LocalContentColor.current
                        )
                        if (!isToday) {
                            Text(
                                text = date.format(DateTimeFormatter.ofPattern("MMM")),
                                style = MaterialTheme.typography.labelSmall,
                                color = if (estaCerrado) MaterialTheme.colorScheme.error else LocalContentColor.current
                            )
                        }
                        if (estaCerrado) {
                            Text(
                                text = if (esFestivo) "🎉" else "🔒",
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                    }
                },
                colors = if (estaCerrado) {
                    FilterChipDefaults.filterChipColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.3f)
                    )
                } else {
                    FilterChipDefaults.filterChipColors()
                }
            )
        }
    }
}

@Composable
private fun HorarioSelector(
    horarios: List<String>,
    horaSeleccionada: String?,
    onHoraSeleccionada: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        horarios.chunked(3).forEach { fila ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                fila.forEach { hora ->
                    FilterChip(
                        selected = horaSeleccionada == hora,
                        onClick = { onHoraSeleccionada(hora) },
                        label = {
                            Text(
                                text = hora,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = if (horaSeleccionada == hora) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        modifier = Modifier.weight(1f)
                    )
                }
                repeat(3 - fila.size) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TipoLavadoSelector(
    tipos: List<es.iesgrancapitan.lavaderosepulveda.domain.model.TipoLavado>,
    tipoSeleccionado: String?,
    onTipoSeleccionado: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val tipoNombre = tipos.find { it.id == tipoSeleccionado }?.descripcion ?: "Selecciona el servicio"

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = it }
    ) {
        OutlinedTextField(
            value = tipoNombre,
            onValueChange = {},
            readOnly = true,
            label = { Text("Tipo de Lavado") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(),
            colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors()
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            tipos.forEach { tipo ->
                DropdownMenuItem(
                    text = {
                        Column {
                            Text(
                                text = tipo.descripcion ?: tipo.nombre,
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = FontWeight.SemiBold
                            )
                            Row(
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "${tipo.precio}€",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = "~${tipo.duracionMinutos} min",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                )
                            }
                            
                            if (tipo.id.contains("TAPICERIA", ignoreCase = true)) {
                                Text(
                                    text = "⚠️ Solo L-J 8:00",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.error,
                                    modifier = Modifier.padding(top = 4.dp)
                                )
                            }
                        }
                    },
                    onClick = {
                        onTipoSeleccionado(tipo.id)
                        expanded = false
                    }
                )
            }
        }
    }
}
