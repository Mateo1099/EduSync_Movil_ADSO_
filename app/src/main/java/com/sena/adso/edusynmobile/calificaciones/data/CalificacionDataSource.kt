package com.sena.adso.edusynmobile.calificaciones.data

import com.sena.adso.edusynmobile.calificaciones.data.model.Calificacion

object CalificacionDataSource {

    private val calificacionesAdmin = listOf(
        Calificacion("1", "Evidencia 1", 4.5f, "Buen trabajo, pero faltó profundizar en los requisitos no funcionales."),
        Calificacion("2", "Evidencia 2", 5.0f, "Excelente diseño, muy completo."),
        Calificacion("3", "Evidencia 3", 3.5f, "El prototipo es funcional, pero la interfaz podría mejorar.")
    )

    private val calificacionesDocente = listOf(
        Calificacion("1", "Evidencia 1", 4.8f, "Excelente análisis."),
        Calificacion("2", "Evidencia 2", 4.2f, "Buen diagrama, cumple con lo solicitado.")
    )

    private val calificacionesAlumno = listOf(
        Calificacion("1", "Evidencia de Requisitos", 2.5f, "Incompleto. Debes mejorar la definición de requisitos."),
        Calificacion("2", "Diagrama de Clases", 3.8f, "Aceptable, pero se puede mejorar la relación entre clases."),
        Calificacion("3", "Prototipo de UI", 4.9f, "¡Excelente trabajo! Muy creativo y funcional.")
    )

    fun obtenerCalificaciones(userId: String, rol: String): Result<List<Calificacion>> {
        return try {
            val calificaciones = when (rol) {
                "Administrador" -> calificacionesAdmin
                "Docente" -> calificacionesDocente
                "Alumno" -> calificacionesAlumno
                else -> emptyList()
            }
            Result.success(calificaciones)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}