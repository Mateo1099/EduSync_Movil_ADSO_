package com.sena.adso.edusynmobile.tareas.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sena.adso.edusynmobile.tareas.data.model.Tarea
import com.sena.adso.edusynmobile.tareas.data.repository.TareasRepository
import kotlinx.coroutines.launch

sealed class TareasResult {
    data class Success(val tareas: List<Tarea>) : TareasResult()
    data class Error(val error: Exception) : TareasResult()
    object Loading : TareasResult()
}

class TareasViewModel(private val repository: TareasRepository) : ViewModel() {

    private val _tareasResult = MutableLiveData<TareasResult>()
    val tareasResult: LiveData<TareasResult> = _tareasResult

    fun cargarTareas(userId: String, rol: String) {
        viewModelScope.launch {
            _tareasResult.value = TareasResult.Loading
            val result = repository.obtenerTareas(userId, rol)
            result.onSuccess {
                _tareasResult.value = TareasResult.Success(it)
            }.onFailure {
                _tareasResult.value = TareasResult.Error(it as Exception)
            }
        }
    }
    
    // Simulación de la función para subir un archivo
    fun subirArchivo(tareaId: String, fileUri: String) {
        // En una app real, aquí se llamaría a Firebase Storage o a un servicio de subida.
        println("Simulando subida del archivo '$fileUri' para la tarea $tareaId")
    }
}
