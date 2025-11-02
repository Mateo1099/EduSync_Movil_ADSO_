package com.sena.adso.edusynmobile.perfil.data

import com.sena.adso.edusynmobile.perfil.data.model.Usuario

object PerfilDataSource {

    private val perfiles = mutableMapOf(
        "id_mateo" to Usuario("id_mateo", "Mateo", "", "mateo@edusync.com", "", "", "", 0, "Administrador", "Administrador del Sistema"),
        "id_profesor" to Usuario("id_profesor", "Carlos", "Mendoza", "carlos.mendoza@edusync.com", "3112223344", "79001002", "Calle de la Enseñanza 45", 38, "Docente", "Ciencias Naturales"),
        "id_padre" to Usuario("id_padre", "Maria", "Rojas", "maria.rojas@email.com", "3211234567", "52001002", "Avenida de los Padres 80", 45, "Padre", "Acudiente de Pepito Gómez"),
        "id_pepito" to Usuario("id_pepito", "Pepito", "Gómez", "pepito.gomez@edusync.com", "3005558899", "1020304050", "Carrera 10 # 20-30", 21, "Alumno", "ADSO Ficha 2556678")
    )

    fun obtenerPerfil(userId: String): Result<Usuario> {
        return perfiles[userId]?.let {
            Result.success(it)
        } ?: Result.failure(Exception("Usuario no encontrado"))
    }

    fun actualizarPerfil(userId: String, nombre: String, apellido: String, telefono: String, direccion: String): Result<Usuario> {
        return perfiles[userId]?.let {
            val perfilActualizado = it.copy(nombre = nombre, apellido = apellido, telefono = telefono, direccion = direccion)
            perfiles[userId] = perfilActualizado
            Result.success(perfilActualizado)
        } ?: Result.failure(Exception("Usuario no encontrado"))
    }
}