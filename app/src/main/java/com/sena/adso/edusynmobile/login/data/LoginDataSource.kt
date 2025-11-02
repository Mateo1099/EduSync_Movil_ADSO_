package com.sena.adso.edusynmobile.login.data

import com.sena.adso.edusynmobile.login.data.model.LoggedInUser
import java.util.Locale

object LoginDataSource {

    fun login(user: String, pass: String): Result<LoggedInUser> {
        // Lógica de simulación
        val userLower = user.lowercase(Locale.getDefault())

        val userRole = when {
            userLower == "mateo" && pass == "123" -> "Administrador"
            userLower == "profesor" -> "Docente"
            userLower == "padre" -> "Padre"
            else -> "Alumno" // Cualquier otro usuario es un alumno
        }

        val userId = when (userRole) {
            "Administrador" -> "id_mateo"
            "Docente" -> "id_profesor"
            "Padre" -> "id_padre"
            else -> "id_" + userLower
        }

        val displayName = if (user.isNotEmpty()) user.replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString() } else ""
        val loggedInUser = LoggedInUser(userId = userId, displayName = displayName, role = userRole)
        return Result.success(loggedInUser)
    }
}