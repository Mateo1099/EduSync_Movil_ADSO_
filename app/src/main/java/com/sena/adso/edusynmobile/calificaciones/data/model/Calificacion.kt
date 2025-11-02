package com.sena.adso.edusynmobile.calificaciones.data.model

/**
 * Modelo de datos que representa la calificación de una tarea específica.
 */
data class Calificacion(
    val id: String,
    val nombreTarea: String,
    val nota: Float, // Usamos Float para notas con decimales
    val retroalimentacion: String
)
