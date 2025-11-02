package com.sena.adso.edusynmobile.perfil.data.model

/**
 * Modelo que representa el perfil completo de un usuario.
 */
data class Usuario(
    val id: String,
    val nombre: String,
    val apellido: String,
    val email: String,
    val telefono: String,
    val cedula: String,
    val direccion: String,
    val edad: Int,
    val rol: String,
    val especialidad: String? // Puede ser nulo si no aplica
)
