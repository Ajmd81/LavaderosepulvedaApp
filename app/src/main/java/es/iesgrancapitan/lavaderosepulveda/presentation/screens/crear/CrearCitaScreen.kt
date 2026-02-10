package es.iesgrancapitan.lavaderosepulveda.presentation.screens.crear

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import es.iesgrancapitan.lavaderosepulveda.domain.model.TipoLavado
import java.time.LocalDate
import java.time.format.DateTimeFormatter

/**
 * Pantalla para crear una nueva cita
 * Flujo: Fecha/Hora → Modelo Vehículo → Tipo Lavado → Observaciones
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CrearCitaScreen(
    telefono: String,
    onNavigateBack: () -> Unit,
    viewModel: CrearCitaViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    
    LaunchedEffect(telefono) {
        viewModel.cargarDatosIniciales(telefono)
    }
    
    // Diálogo de éxito
    if (uiState.citaCreada) {
        AlertDialog(
            onDismissRequest = onNavigateBack,
            icon = {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
            },
            title = { Text("¡Cita Creada!") },
            text = { Text("Tu cita ha sido reservada correctamente.") },
            confirmButton = {
                Button(onClick = onNavigateBack) {
                    Text("Volver a Mis Citas")
                }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Nueva Cita",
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // PASO 1: FECHA
            SectionHeader(
                number = "1",
                title = "Selecciona la Fecha",
                enabled = true
            )
            
            if (uiState.isLoadingDisponibilidad) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            } else {
                es.iesgrancapitan.lavaderosepulveda.presentation.screens.crear.components.CalendarioMensual(
                    mesActual = uiState.mesActual,
                    fechaSeleccionada = uiState.fechaSeleccionada,
                    disponibilidadPorFecha = uiState.disponibilidadPorFecha,
                    onFechaSeleccionada = { viewModel.seleccionarFecha(it) },
                    onMesAnterior = { viewModel.mesAnterior() },
                    onMesSiguiente = { viewModel.mesSiguiente() }
                )
            }

            // PASO 2: HORA (solo si hay fecha)
            if (uiState.fechaSeleccionada != null) {
                SectionHeader(
                    number = "2",
                    title = "Selecciona la Hora",
                    enabled = true
                )
                
                if (uiState.isLoadingHorarios) {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
                } else if (uiState.horariosDisponibles.isEmpty()) {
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
                                imageVector = Icons.Default.Info,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onErrorContainer
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = "No hay horarios disponibles para esta fecha",
                                color = MaterialTheme.colorScheme.onErrorContainer
                            )
                        }
                    }
                } else {
                    HorariosSelectorGrid(
                        horarios = uiState.horariosDisponibles,
                        horaSeleccionada = uiState.horaSeleccionada,
                        onHoraSeleccionada = { viewModel.seleccionarHora(it) }
                    )
                }
            }

            // PASO 3: MODELO VEHÍCULO (solo si hay hora)
            if (uiState.horaSeleccionada != null) {
                SectionHeader(
                    number = "3",
                    title = "Datos del Cliente",
                    enabled = true
                )
                
                OutlinedTextField(
                    value = uiState.nombreCliente,
                    onValueChange = { viewModel.actualizarNombreCliente(it) },
                    label = { Text("Nombre Completo") },
                    placeholder = { Text("Ej: Juan Pérez García") },
                    leadingIcon = {
                        Icon(imageVector = Icons.Default.Person, contentDescription = null)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(
                        capitalization = KeyboardCapitalization.Words
                    ),
                    singleLine = true
                )
            }
            
            // PASO 4: DATOS DEL VEHÍCULO (solo si hay nombre)
            if (uiState.nombreCliente.isNotBlank()) {
                SectionHeader(
                    number = "4",
                    title = "Datos del Vehículo",
                    enabled = true
                )
                
                OutlinedTextField(
                    value = uiState.modeloVehiculo,
                    onValueChange = { viewModel.actualizarModeloVehiculo(it) },
                    label = { Text("Modelo del Vehículo") },
                    placeholder = { Text("Ej: Toyota Corolla, Ford Focus...") },
                    leadingIcon = {
                        Icon(imageVector = Icons.Default.DirectionsCar, contentDescription = null)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(
                        capitalization = KeyboardCapitalization.Words
                    ),
                    singleLine = true
                )
                
                Spacer(modifier = Modifier.height(12.dp))
                
                OutlinedTextField(
                    value = uiState.matriculaVehiculo,
                    onValueChange = { viewModel.actualizarMatriculaVehiculo(it.uppercase()) },
                    label = { Text("Matrícula (Opcional)") },
                    placeholder = { Text("Ej: 1234ABC") },
                    leadingIcon = {
                        Icon(imageVector = Icons.Default.CreditCard, contentDescription = null)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(
                        capitalization = KeyboardCapitalization.Characters
                    ),
                    singleLine = true
                )
                
                // Mostrar categoría detectada
                if (uiState.categoriaVehiculo != null) {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer
                        ),
                        modifier = Modifier.padding(top = 8.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Tipo detectado: ${uiState.categoriaVehiculo}",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                    }
                }
            }

            // PASO 5: TIPO DE LAVADO (solo si hay modelo)
            if (uiState.modeloVehiculo.isNotBlank() && uiState.tiposLavado.isNotEmpty()) {
                SectionHeader(
                    number = "5",
                    title = "Tipo de Lavado",
                    enabled = true
                )
                
                // Filtrar tipos de lavado según servicios disponibles
                val tiposFiltrados = if (uiState.serviciosDisponibles.isNotEmpty()) {
                    uiState.tiposLavado.filter { it.id in uiState.serviciosDisponibles }
                } else {
                    uiState.tiposLavado
                }
                
                if (tiposFiltrados.isEmpty()) {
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
                                imageVector = Icons.Default.Info,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onErrorContainer
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = "No se encontraron servicios para este vehículo",
                                color = MaterialTheme.colorScheme.onErrorContainer
                            )
                        }
                    }
                } else {
                    // Dropdown con tipos de lavado
                    var expanded by remember { mutableStateOf(false) }
                    
                    ExposedDropdownMenuBox(
                        expanded = expanded,
                        onExpandedChange = { expanded = it }
                    ) {
                        OutlinedTextField(
                            value = uiState.tipoLavadoNombre,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Selecciona el servicio") },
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
                            tiposFiltrados.forEach { tipo ->
                                DropdownMenuItem(
                                    text = {
                                        Column {
                                            Text(
                                                text = tipo.descripcion ?: tipo.nombre,
                                                style = MaterialTheme.typography.bodyLarge,
                                                fontWeight = FontWeight.SemiBold
                                            )
                                            tipo.descripcion?.let {
                                                Text(
                                                    text = it,
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                                )
                                            }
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
                                            
                                            // Advertencia en el dropdown solo para tapicerías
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
                                        viewModel.seleccionarTipoLavado(tipo.id)
                                        expanded = false
                                    }
                                )
                            }
                        }
                    }

                    // Mostrar detalles del tipo seleccionado
                    if (uiState.tipoLavadoSeleccionado != null) {
                        // Buscar en la lista filtrada (la que se muestra al usuario)
                        val tiposFiltrados = if (uiState.serviciosDisponibles.isNotEmpty()) {
                            uiState.tiposLavado.filter { it.id in uiState.serviciosDisponibles }
                        } else {
                            uiState.tiposLavado
                        }
                        
                        val tipoSeleccionado = tiposFiltrados.find { it.id == uiState.tipoLavadoSeleccionado }
                        tipoSeleccionado?.let { tipo ->
                            Card(
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.primaryContainer
                                )
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = tipo.descripcion ?: tipo.nombre,
                                                style = MaterialTheme.typography.titleMedium,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Text(
                                                text = "Duración: ${tipo.duracionMinutos} minutos",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
                                            )
                                        }
                                        Text(
                                            text = "${tipo.precio}€",
                                            style = MaterialTheme.typography.headlineMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // PASO 6: OBSERVACIONES (opcional)
            if (uiState.tipoLavadoSeleccionado != null) {
                SectionHeader(
                    number = "6",
                    title = "Observaciones (Opcional)",
                    enabled = true
                )
                
                OutlinedTextField(
                    value = uiState.observaciones,
                    onValueChange = { viewModel.actualizarObservaciones(it) },
                    label = { Text("Observaciones") },
                    placeholder = { Text("Ej: Coche muy sucio, tapicería manchada...") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp),
                    maxLines = 4
                )
            }

            // Error
            if (uiState.error != null) {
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

            // Botón Crear Cita
            Button(
                onClick = { viewModel.crearCita() },
                modifier = Modifier.fillMaxWidth(),
                enabled = uiState.tipoLavadoSeleccionado != null && !uiState.isLoading
            ) {
                if (uiState.isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                } else {
                    Icon(imageVector = Icons.Default.Check, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Confirmar Cita")
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
private fun SectionHeader(
    number: String,
    title: String,
    enabled: Boolean
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
    ) {
        Surface(
            shape = MaterialTheme.shapes.small,
            color = if (enabled) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
            modifier = Modifier.size(32.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = number,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (enabled) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = if (enabled) MaterialTheme.colorScheme.onBackground else MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun FechaSelectorGrid(
    fechaSeleccionada: LocalDate?,
    onFechaSeleccionada: (LocalDate) -> Unit
) {
    val fechas = remember {
        (0..29).map { LocalDate.now().plusDays(it.toLong()) }
    }
    
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        fechas.chunked(7).forEach { semana ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                semana.forEach { fecha ->
                    FechaChip(
                        fecha = fecha,
                        isSelected = fechaSeleccionada == fecha,
                        onClick = { onFechaSeleccionada(fecha) },
                        modifier = Modifier.weight(1f)
                    )
                }
                // Rellenar espacios vacíos
                repeat(7 - semana.size) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun FechaChip(
    fecha: LocalDate,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val esHoy = fecha == LocalDate.now()
    val esDomingo = es.iesgrancapitan.lavaderosepulveda.util.CalendarioLaboral.esDomingo(fecha)
    val esFestivo = es.iesgrancapitan.lavaderosepulveda.util.CalendarioLaboral.esFestivo(fecha)
    val estaCerrado = esDomingo || esFestivo
    
    FilterChip(
        selected = isSelected,
        onClick = onClick,
        label = {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = if (esHoy) "HOY" else fecha.format(DateTimeFormatter.ofPattern("dd")),
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = if (isSelected || esHoy) FontWeight.Bold else FontWeight.Normal,
                    color = if (estaCerrado) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface
                )
                if (!esHoy) {
                    Text(
                        text = fecha.format(DateTimeFormatter.ofPattern("MMM")),
                        style = MaterialTheme.typography.labelSmall,
                        color = if (estaCerrado) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface
                    )
                }
                // Indicador de festivo/domingo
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
        },
        modifier = modifier
    )
}

@Composable
private fun HorariosSelectorGrid(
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
                // Rellenar espacios vacíos
                repeat(3 - fila.size) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}
