package com.sena.adso.edusynmobile.calificaciones.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.sena.adso.edusynmobile.calificaciones.data.CalificacionesRepository

class CalificacionesViewModelFactory(private val repository: CalificacionesRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CalificacionesViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CalificacionesViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
