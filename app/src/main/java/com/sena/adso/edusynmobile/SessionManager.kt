package com.sena.adso.edusynmobile

import android.content.Context
import android.content.SharedPreferences

/**
 * Gestiona la sesión del usuario y las preferencias de la app.
 */
class SessionManager(context: Context) {

    private val prefs: SharedPreferences = context.getSharedPreferences("EduSyncPrefs", Context.MODE_PRIVATE)

    companion object {
        const val USER_TOKEN = "user_token"
        const val USER_ID = "user_id"
        const val USER_ROLE = "user_role"
        const val DARK_MODE_ENABLED = "dark_mode_enabled"
    }

    fun guardarDatosSesion(id: String, token: String, rol: String) {
        val editor = prefs.edit()
        editor.putString(USER_ID, id)
        editor.putString(USER_TOKEN, token)
        editor.putString(USER_ROLE, rol)
        editor.apply()
    }

    fun obtenerUserId(): String? {
        return prefs.getString(USER_ID, null)
    }

    fun obtenerUserRole(): String? {
        return prefs.getString(USER_ROLE, null)
    }

    fun guardarPreferenciaModoOscuro(activado: Boolean) {
        prefs.edit().putBoolean(DARK_MODE_ENABLED, activado).apply()
    }

    fun esModoOscuroActivado(): Boolean {
        return prefs.getBoolean(DARK_MODE_ENABLED, false)
    }

    fun limpiarSesion() {
        val editor = prefs.edit()
        val modoOscuro = esModoOscuroActivado() // Guardar la preferencia antes de borrar
        editor.clear()
        editor.putBoolean(DARK_MODE_ENABLED, modoOscuro) // Restaurar la preferencia
        editor.apply()
    }
}