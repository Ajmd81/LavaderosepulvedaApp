package es.iesgrancapitan.lavaderosepulveda.presentation.screens.citas

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import es.iesgrancapitan.lavaderosepulveda.domain.model.Cita
import es.iesgrancapitan.lavaderosepulveda.domain.model.EstadoCita
import es.iesgrancapitan.lavaderosepulveda.presentation.theme.*
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle

/**
 * Pantalla principal de lista de citas
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CitasScreen(
    telefono: String,
    onCitaClick: (Long) -> Unit,
    onCrearCita: () -> Unit,
    onLogout: () -> Unit,
    onEditCita: (Long) -> Unit = {},
    viewModel: CitasViewModel = hiltViewModel()
) {
    val citasState by viewModel.citasState.collectAsState()
    
    LaunchedEffect(telefono) {
        viewModel.cargarCitas(telefono)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Mis Citas",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )
                },
                actions = {
                    IconButton(onClick = { viewModel.sincronizarCitas() }) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = "Sincronizar"
                        )
                    }
                    IconButton(onClick = onLogout) {
                        Icon(
                            imageVector = Icons.Default.ExitToApp,
                            contentDescription = "Cerrar sesión"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    actionIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onCrearCita,
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Nueva cita"
                )
            }
        }
    ) { paddingValues ->
        when (val state = citasState) {
            is CitasState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        CircularProgressIndicator(
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Cargando citas...",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            is CitasState.Success -> {
                if (state.citas.isEmpty()) {
                    EmptyState(modifier = Modifier.padding(paddingValues))
                } else {
                    CitasList(
                        citas = state.citas,
                        onCitaClick = onCitaClick,
                        onEditCita = onEditCita,
                        modifier = Modifier.padding(paddingValues)
                    )
                }
            }

            is CitasState.Error -> {
                ErrorState(
                    message = state.message,
                    citas = state.data,
                    onCitaClick = onCitaClick,
                    onEditCita = onEditCita,
                    onRetry = { viewModel.cargarCitas(telefono) },
                    modifier = Modifier.padding(paddingValues)
                )
            }
        }
    }
}

/**
 * Lista de citas
 */
@Composable
private fun CitasList(
    citas: List<Cita>,
    onCitaClick: (Long) -> Unit,
    onEditCita: (Long) -> Unit = {},
    modifier: Modifier = Modifier
) {
    // Separar citas futuras y pasadas
    val citasFuturas = citas.filter { it.fechaHora.isAfter(java.time.LocalDateTime.now()) }
    val citasPasadas = citas.filter { it.fechaHora.isBefore(java.time.LocalDateTime.now()) }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (citasFuturas.isNotEmpty()) {
            item {
                Text(
                    text = "Próximas Citas",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            items(citasFuturas) { cita ->
                CitaCard(
                    cita = cita,
                    onClick = { onCitaClick(cita.id) },
                    onEditClick = { onEditCita(cita.id) }
                )
            }
        }

        if (citasPasadas.isNotEmpty()) {
            item {
                Text(
                    text = "Historial",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(top = 24.dp, bottom = 8.dp)
                )
            }

            items(citasPasadas) { cita ->
                CitaCard(
                    cita = cita,
                    onClick = { onCitaClick(cita.id) },
                    onEditClick = { onEditCita(cita.id) }
                )
            }
        }
    }
}

/**
 * Tarjeta individual de cita
 */
@Composable
private fun CitaCard(
    cita: Cita,
    onClick: () -> Unit,
    onEditClick: () -> Unit = {}
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Encabezado: Estado y Fecha
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                EstadoChip(estado = cita.estado)
                
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = cita.fechaHora.format(
                                DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM)
                            ),
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = cita.fechaHora.format(
                                DateTimeFormatter.ofPattern("HH:mm")
                            ),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    
                    // Botón editar (solo si está pendiente o confirmada)
                    if (cita.estado == EstadoCita.PENDIENTE || cita.estado == EstadoCita.CONFIRMADA) {
                        IconButton(
                            onClick = onEditClick,
                            modifier = Modifier.size(40.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Edit,
                                contentDescription = "Editar cita",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Tipo de lavado
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.LocalCarWash,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = cita.tipoLavado,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Vehículo
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.DirectionsCar,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "${cita.vehiculoMarca ?: ""} ${cita.vehiculoModelo ?: ""} - ${cita.vehiculoMatricula}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Precio
            Text(
                text = "${cita.precioEstimado}€",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

/**
 * Chip de estado de cita
 */
@Composable
private fun EstadoChip(estado: EstadoCita) {
    val backgroundColor = when (estado) {
        EstadoCita.PENDIENTE -> EstadoPendiente
        EstadoCita.CONFIRMADA -> EstadoConfirmada
        EstadoCita.EN_PROCESO -> EstadoEnProceso
        EstadoCita.COMPLETADA -> EstadoCompletada
        EstadoCita.CANCELADA -> EstadoCancelada
        EstadoCita.NO_ASISTIO -> EstadoNoAsistio
    }

    Surface(
        modifier = Modifier.clip(RoundedCornerShape(8.dp)),
        color = backgroundColor.copy(alpha = 0.2f)
    ) {
        Text(
            text = estado.displayName,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.SemiBold,
            color = backgroundColor,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
        )
    }
}

/**
 * Estado vacío (sin citas)
 */
@Composable
private fun EmptyState(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(32.dp)
        ) {
            Icon(
                imageVector = Icons.Default.EventBusy,
                contentDescription = null,
                modifier = Modifier.size(120.dp),
                tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
            )
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "No tienes citas",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Pulsa el botón + para crear una nueva cita",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
            )
        }
    }
}

/**
 * Estado de error
 */
@Composable
private fun ErrorState(
    message: String,
    citas: List<Cita>?,
    onCitaClick: (Long) -> Unit,
    onEditCita: (Long) -> Unit = {},
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (citas.isNullOrEmpty()) {
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(32.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.CloudOff,
                    contentDescription = null,
                    modifier = Modifier.size(120.dp),
                    tint = MaterialTheme.colorScheme.error
                )
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = "Error de conexión",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = message,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(24.dp))
                Button(onClick = onRetry) {
                    Icon(imageVector = Icons.Default.Refresh, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Reintentar")
                }
            }
        }
    } else {
        Column(modifier = modifier) {
            // Mostrar mensaje de error pero también los datos en caché
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer
                )
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onErrorContainer
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = message,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onErrorContainer
                    )
                }
            }
            CitasList(
                citas = citas,
                onCitaClick = onCitaClick,
                onEditCita = onEditCita
            )
        }
    }
}
