package com.sena.adso.edusynmobile.tareas.data.model

import java.util.Date

/**
 * Modelo de datos que representa una tarea o asignación.
 */
data class Tarea(
    val id: String,
    val titulo: String,
    val descripcion: String,
    val fechaEntrega: Date,
    val estado: String // Ej: "Pendiente", "Entregada", "Calificada"
)
