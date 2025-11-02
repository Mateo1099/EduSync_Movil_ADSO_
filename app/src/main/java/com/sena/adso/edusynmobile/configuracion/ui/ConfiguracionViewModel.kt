package com.sena.adso.edusynmobile.configuracion.ui

import androidx.appcompat.app.AppCompatDelegate
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.sena.adso.edusynmobile.SessionManager

class ConfiguracionViewModel(private val sessionManager: SessionManager) : ViewModel() {

    private val _sesionCerrada = MutableLiveData<Boolean>()
    val sesionCerrada: LiveData<Boolean> = _sesionCerrada

    fun cambiarModoOscuro(activado: Boolean) {
        val modo = if (activado) AppCompatDelegate.MODE_NIGHT_YES else AppCompatDelegate.MODE_NIGHT_NO
        AppCompatDelegate.setDefaultNightMode(modo)
        sessionManager.guardarPreferenciaModoOscuro(activado)
    }

    fun cerrarSesion() {
        sessionManager.limpiarSesion()
        _sesionCerrada.value = true
    }
}