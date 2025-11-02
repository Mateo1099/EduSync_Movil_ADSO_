package com.sena.adso.edusynmobile.tareas.data

import com.sena.adso.edusynmobile.tareas.data.model.Tarea
import java.util.Date

object TareasDataSource {

    private val todasLasTareas = listOf(
        Tarea("1", "Evidencia 1: Documento de Requisitos", "Elaborar el documento de requisitos funcionales y no funcionales.", Date(), "Pendiente"),
        Tarea("2", "Evidencia 2: Diagrama de Clases", "Diseñar el diagrama de clases del sistema.", Date(), "Pendiente"),
        Tarea("3", "Evidencia 3: Prototipo de UI", "Crear un prototipo de baja fidelidad de la interfaz de usuario.", Date(), "Entregada"),
        Tarea("4", "Sustentación Proyecto", "Preparar y presentar la sustentación final del proyecto.", Date(), "Calificada"),
        Tarea("5", "Actividad de Bienestar", "Participar en la actividad de integración.", Date(), "Pendiente")
    )

    fun obtenerTareas(userId: String, rol: String): Result<List<Tarea>> {
        return try {
            val tareasFiltradas = when (rol) {
                "Administrador" -> todasLasTareas
                "Docente" -> todasLasTareas.filter { it.id.toInt() <= 3 } // El docente solo ve las 3 primeras
                "Alumno" -> todasLasTareas.filter { it.estado != "Calificada" } // El alumno no ve las calificadas
                else -> emptyList()
            }
            Result.success(tareasFiltradas)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}