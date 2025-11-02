package com.sena.adso.edusynmobile.perfil.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.sena.adso.edusynmobile.SessionManager
import com.sena.adso.edusynmobile.perfil.data.PerfilRepository
import com.sena.adso.edusynmobile.perfil.data.model.Usuario

sealed class PerfilState {
    data class Exito(val usuario: Usuario) : PerfilState()
    data class Error(val mensaje: String) : PerfilState()
    object Loading : PerfilState()
}

class PerfilViewModel(private val repository: PerfilRepository, private val sessionManager: SessionManager) : ViewModel() {

    private val _perfilState = MutableLiveData<PerfilState>()
    val perfilState: LiveData<PerfilState> = _perfilState

    fun cargarPerfil() {
        _perfilState.value = PerfilState.Loading
        val userId = sessionManager.obtenerUserId()
        if (userId == null) {
            _perfilState.value = PerfilState.Error("No hay sesión activa")
            return
        }

        val result = repository.obtenerPerfil(userId)
        result.onSuccess {
            _perfilState.value = PerfilState.Exito(it)
        }.onFailure {
            _perfilState.value = PerfilState.Error(it.message ?: "Error desconocido")
        }
    }

    fun actualizarPerfil(nombre: String, apellido: String, telefono: String, direccion: String) {
        val userId = sessionManager.obtenerUserId() ?: return

        val result = repository.actualizarPerfil(userId, nombre, apellido, telefono, direccion)
        result.onSuccess {
            _perfilState.value = PerfilState.Exito(it)
        }.onFailure {
            _perfilState.value = PerfilState.Error(it.message ?: "Error al actualizar")
        }
    }
}