package es.iesgrancapitan.lavaderosepulveda.data.remote.dto

import es.iesgrancapitan.lavaderosepulveda.domain.model.Cita
import es.iesgrancapitan.lavaderosepulveda.domain.model.EstadoCita
import es.iesgrancapitan.lavaderosepulveda.domain.model.TipoLavado
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

/**
 * Extensiones para mapear DTOs a modelos de dominio
 */

/**
 * Mapeo de IDs de TipoLavado (enums) a descripciones legibles
 * Esto se usa cuando el backend envía el ID enum en lugar de la descripción
 */
private fun mapTipoLavadoIdToDescripcion(id: String): String {
    return when (id.uppercase()) {
        // Turismos
        "LAVADO_COMPLETO_TURISMO" -> "Lavado Completo Turismo"
        "LAVADO_EXTERIOR_TURISMO" -> "Lavado Exterior Turismo"
        "LAVADO_INTERIOR_TURISMO" -> "Lavado Interior Turismo"
        
        // Rancheras
        "LAVADO_COMPLETO_RANCHERA" -> "Lavado Completo Turismo Ranchera"
        "LAVADO_EXTERIOR_RANCHERA" -> "Lavado Exterior Turismo Ranchera"
        "LAVADO_INTERIOR_RANCHERA" -> "Lavado Interior Turismo Ranchera"
        
        // Monovolumen
        "LAVADO_COMPLETO_MONOVOLUMEN" -> "Lavado Completo Monovolumen/Todoterreno Pequeño"
        "LAVADO_EXTERIOR_MONOVOLUMEN" -> "Lavado Exterior Monovolumen/Todoterreno Pequeño"
        "LAVADO_INTERIOR_MONOVOLUMEN" -> "Lavado Interior Monovolumen/Todoterreno Pequeño"
        
        // Todoterreno Grande
        "LAVADO_COMPLETO_TODOTERRENO" -> "Lavado Completo Todoterreno Grande"
        "LAVADO_EXTERIOR_TODOTERRENO" -> "Lavado Exterior Todoterreno Grande"
        "LAVADO_INTERIOR_TODOTERRENO" -> "Lavado Interior Todoterreno Grande"
        
        // Furgonetas
        "LAVADO_COMPLETO_FURGONETA" -> "Lavado Completo Furgoneta"
        "LAVADO_EXTERIOR_FURGONETA" -> "Lavado Exterior Furgoneta"
        "LAVADO_INTERIOR_FURGONETA" -> "Lavado Interior Furgoneta"
        "LAVADO_COMPLETO_FURGONETA_PEQUEÑA", "LAVADO_COMPLETO_FURGONETA_PEQUEÃ'A" -> "Lavado Completo Furgoneta Pequeña"
        "LAVADO_EXTERIOR_FURGONETA_PEQUEÑA", "LAVADO_EXTERIOR_FURGONETA_PEQUEÃ'A" -> "Lavado Exterior Furgoneta Pequeña"
        "LAVADO_INTERIOR_FURGONETA_PEQUEÑA", "LAVADO_INTERIOR_FURGONETA_PEQUEÃ'A" -> "Lavado Interior Furgoneta Pequeña"
        "LAVADO_COMPLETO_FURGONETA_GRANDE" -> "Lavado Completo Furgoneta Grande"
        "LAVADO_EXTERIOR_FURGONETA_GRANDE" -> "Lavado Exterior Furgoneta Grande"
        "LAVADO_INTERIOR_FURGONETA_GRANDE" -> "Lavado Interior Furgoneta Grande"
        
        // Motos
        "LAVADO_COMPLETO_MOTO" -> "Lavado Completo Moto"
        "LAVADO_EXTERIOR_MOTO" -> "Lavado Exterior Moto"
        
        // Servicios especiales
        "TAPICERIA_SIN_DESMONTAR" -> "Limpieza de tapicería sin desmontar asientos"
        "TAPICERIA_DESMONTANDO" -> "Limpieza de tapicería desmontando asientos"
        "TRATAMIENTO_OZONO" -> "Tratamiento de Ozono"
        "ENCERADO" -> "Encerado de Vehículo a Mano"
        
        else -> id.replace("_", " ").lowercase().replaceFirstChar { it.uppercase() }
    }
}


fun CitaDto.toDomain(): Cita {
    return Cita(
        id = id,
        clienteNombre = clienteNombre,
        clienteTelefono = clienteTelefono,
        clienteEmail = clienteEmail,
        vehiculoMatricula = vehiculoMatricula,
        vehiculoMarca = vehiculoMarca,
        vehiculoModelo = vehiculoModelo,
        tipoLavadoId = tipoLavado, // Guardar el ID original
        tipoLavado = mapTipoLavadoIdToDescripcion(tipoLavado), // Y también la descripción
        precioEstimado = precioEstimado ?: 0.0,
        // Combinar fecha y hora del backend
        fechaHora = parseFechaHora(fecha, hora),
        estado = EstadoCita.fromString(estado),
        observaciones = observaciones,
        duracionEstimadaMinutos = getDuracionEstimada(),
        fechaCreacion = fechaCreacion?.let { parseDateTime(it) } ?: LocalDateTime.now()
    )
}

fun Cita.toCrearCitaRequest(): CrearCitaRequest {
    return CrearCitaRequest(
        nombre = clienteNombre,
        telefono = clienteTelefono,
        email = clienteEmail,
        matricula = vehiculoMatricula.ifBlank { null },
        modeloVehiculo = vehiculoModelo,
        tipoLavado = tipoLavadoId, // Usar el ID, no la descripción
        // Separar fecha y hora para el backend
        fecha = fechaHora.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")),
        hora = fechaHora.format(DateTimeFormatter.ofPattern("HH:mm")),
        observaciones = observaciones
    )
}

fun TipoLavadoDto.toDomain(): TipoLavado {
    return TipoLavado(
        id = id,
        nombre = nombre,
        descripcion = descripcion,
        precio = precio,
        duracionMinutos = getDuracionEstimada()
    )
}

/**
 * Combina fecha y hora separadas del backend en un LocalDateTime
 * Formato backend: fecha="2026-02-09", hora="08:00"
 */
private fun parseFechaHora(fecha: String, hora: String): LocalDateTime {
    return try {
        val fechaHoraString = "${fecha}T${hora}:00"
        LocalDateTime.parse(fechaHoraString, DateTimeFormatter.ISO_LOCAL_DATE_TIME)
    } catch (e: Exception) {
        // Si falla, devolver fecha actual
        LocalDateTime.now()
    }
}

/**
 * Parsea una fecha en formato ISO 8601 o variantes comunes
 */
private fun parseDateTime(dateTimeString: String): LocalDateTime {
    return try {
        // Intentar ISO_LOCAL_DATE_TIME primero
        LocalDateTime.parse(dateTimeString, DateTimeFormatter.ISO_LOCAL_DATE_TIME)
    } catch (e: Exception) {
        try {
            // Intentar ISO_DATE_TIME (con zona horaria)
            LocalDateTime.parse(dateTimeString, DateTimeFormatter.ISO_DATE_TIME)
        } catch (e: Exception) {
            // Formato por defecto de tu backend
            LocalDateTime.parse(dateTimeString)
        }
    }
}
