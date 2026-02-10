package es.iesgrancapitan.lavaderosepulveda.presentation.screens.detalle

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import es.iesgrancapitan.lavaderosepulveda.domain.model.Cita
import es.iesgrancapitan.lavaderosepulveda.domain.model.EstadoCita
import es.iesgrancapitan.lavaderosepulveda.presentation.theme.*
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle

/**
 * Pantalla de detalle de una cita
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalleScreen(
    citaId: Long,
    onBackClick: () -> Unit,
    onEditClick: (Long) -> Unit = {},
    viewModel: DetalleViewModel = hiltViewModel()
) {
    val citaState by viewModel.citaState.collectAsState()
    var showCancelDialog by remember { mutableStateOf(false) }
    var isCancelling by remember { mutableStateOf(false) }

    LaunchedEffect(citaId) {
        viewModel.cargarCita(citaId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalle de Cita") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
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
        when (val state = citaState) {
            is DetalleState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            is DetalleState.Success -> {
                CitaDetalleContent(
                    cita = state.cita,
                    onCancelarClick = { showCancelDialog = true },
                    onEditClick = { onEditClick(citaId) },
                    modifier = Modifier.padding(paddingValues)
                )

                if (showCancelDialog) {
                    AlertDialog(
                        onDismissRequest = { showCancelDialog = false },
                        icon = {
                            Icon(
                                imageVector = Icons.Default.Warning,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.error
                            )
                        },
                        title = { Text("Cancelar Cita") },
                        text = {
                            Column {
                                Text("¿Estás seguro de que deseas cancelar esta cita?")
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "Fecha: ${state.cita.fechaHora.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "Hora: ${state.cita.fechaHora.format(DateTimeFormatter.ofPattern("HH:mm"))}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "Esta acción no se puede deshacer.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                        },
                        confirmButton = {
                            Button(
                                onClick = {
                                    isCancelling = true
                                    viewModel.cancelarCita(citaId) {
                                        isCancelling = false
                                        showCancelDialog = false
                                        onBackClick()
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.error
                                ),
                                enabled = !isCancelling
                            ) {
                                if (isCancelling) {
                                    CircularProgressIndicator(
                                        modifier = Modifier.size(16.dp),
                                        strokeWidth = 2.dp,
                                        color = MaterialTheme.colorScheme.onError
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                }
                                Text(if (isCancelling) "Cancelando..." else "Sí, cancelar cita")
                            }
                        },
                        dismissButton = {
                            TextButton(onClick = { showCancelDialog = false }) {
                                Text("Volver")
                            }
                        }
                    )
                }
            }

            is DetalleState.Error -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Default.Error,
                            contentDescription = null,
                            modifier = Modifier.size(64.dp),
                            tint = MaterialTheme.colorScheme.error
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = state.message,
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CitaDetalleContent(
    cita: Cita,
    onCancelarClick: () -> Unit,
    onEditClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Tarjeta de estado
        EstadoCard(estado = cita.estado)

        Spacer(modifier = Modifier.height(16.dp))

        // Tarjeta de fecha y hora
        InfoCard(
            title = "Fecha y Hora",
            icon = Icons.Default.CalendarToday
        ) {
            Text(
                text = cita.fechaHora.format(
                    DateTimeFormatter.ofLocalizedDate(FormatStyle.FULL)
                ),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Duración: ${cita.duracionEstimadaMinutos} min",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = cita.fechaHora.format(DateTimeFormatter.ofPattern("HH:mm")),
                    style = MaterialTheme.typography.displaySmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Tarjeta de servicio
        InfoCard(
            title = "Servicio",
            icon = Icons.Default.LocalCarWash
        ) {
            Text(
                text = cita.tipoLavado,
                style = MaterialTheme.typography.titleMedium, // Reducido de titleLarge
                fontWeight = FontWeight.Bold,
                maxLines = 2 // Permitir 2 líneas si es necesario
            )
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Precio:",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "${cita.precioEstimado}€",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Tarjeta de vehículo
        InfoCard(
            title = "Vehículo",
            icon = Icons.Default.DirectionsCar
        ) {
            DetailRow(label = "Matrícula", value = cita.vehiculoMatricula)
            cita.vehiculoMarca?.let {
                Spacer(modifier = Modifier.height(8.dp))
                DetailRow(label = "Marca", value = it)
            }
            cita.vehiculoModelo?.let {
                Spacer(modifier = Modifier.height(8.dp))
                DetailRow(label = "Modelo", value = it)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Tarjeta de cliente
        InfoCard(
            title = "Datos del Cliente",
            icon = Icons.Default.Person
        ) {
            DetailRow(label = "Nombre", value = cita.clienteNombre)
            Spacer(modifier = Modifier.height(8.dp))
            DetailRow(label = "Teléfono", value = cita.clienteTelefono)
            cita.clienteEmail?.let {
                Spacer(modifier = Modifier.height(8.dp))
                DetailRow(label = "Email", value = it)
            }
        }

        // Observaciones si existen
        cita.observaciones?.let {
            Spacer(modifier = Modifier.height(16.dp))
            InfoCard(
                title = "Observaciones",
                icon = Icons.Default.Notes
            ) {
                Text(
                    text = it,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Botones de acción (solo si la cita está pendiente o confirmada)
        if (cita.estado == EstadoCita.PENDIENTE || cita.estado == EstadoCita.CONFIRMADA) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Botón Modificar
                OutlinedButton(
                    onClick = onEditClick,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = MaterialTheme.colorScheme.primary
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = null
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Modificar")
                }
                
                // Botón Cancelar
                OutlinedButton(
                    onClick = onCancelarClick,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    ),
                    border = ButtonDefaults.outlinedButtonBorder.copy(
                        brush = androidx.compose.ui.graphics.SolidColor(MaterialTheme.colorScheme.error)
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.Cancel,
                        contentDescription = null
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Cancelar")
                }
            }
        }
    }
}

@Composable
private fun EstadoCard(estado: EstadoCita) {
    val backgroundColor = when (estado) {
        EstadoCita.PENDIENTE -> EstadoPendiente
        EstadoCita.CONFIRMADA -> EstadoConfirmada
        EstadoCita.EN_PROCESO -> EstadoEnProceso
        EstadoCita.COMPLETADA -> EstadoCompletada
        EstadoCita.CANCELADA -> EstadoCancelada
        EstadoCita.NO_ASISTIO -> EstadoNoAsistio
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp)),
        color = backgroundColor.copy(alpha = 0.15f)
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = when (estado) {
                    EstadoCita.PENDIENTE -> Icons.Default.Schedule
                    EstadoCita.CONFIRMADA -> Icons.Default.CheckCircle
                    EstadoCita.EN_PROCESO -> Icons.Default.Autorenew
                    EstadoCita.COMPLETADA -> Icons.Default.Done
                    EstadoCita.CANCELADA -> Icons.Default.Cancel
                    EstadoCita.NO_ASISTIO -> Icons.Default.PersonOff
                },
                contentDescription = null,
                tint = backgroundColor,
                modifier = Modifier.size(32.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = "Estado",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = estado.displayName,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = backgroundColor
                )
            }
        }
    }
}

@Composable
private fun InfoCard(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            content()
        }
    }
}

@Composable
private fun DetailRow(label: String, value: String) {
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
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Medium
        )
    }
}
