package com.sena.adso.edusynmobile.calificaciones.ui

import android.graphics.Color
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.sena.adso.edusynmobile.calificaciones.data.CalificacionesRepository
import com.sena.adso.edusynmobile.calificaciones.data.model.Calificacion
import com.sena.adso.edusynmobile.calificaciones.data.model.Estadisticas

// Modelo de datos para la UI, incluye el color calculado
data class CalificacionConColor(
    val calificacion: Calificacion,
    val color: Int // El color ya viene procesado
)

class CalificacionesViewModel(private val repository: CalificacionesRepository) : ViewModel() {

    private val _calificaciones = MutableLiveData<List<CalificacionConColor>>()
    val calificaciones: LiveData<List<CalificacionConColor>> = _calificaciones

    private val _estadisticas = MutableLiveData<Estadisticas>()
    val estadisticas: LiveData<Estadisticas> = _estadisticas

    fun cargarCalificaciones(userId: String, rol: String) {
        val result = repository.obtenerCalificaciones(userId, rol)

        result.onSuccess {
            val calificaciones = it
            if (calificaciones.isNotEmpty()) {
                // Aplicar lógica de color
                val calificacionesConColor = calificaciones.map { cal ->
                    CalificacionConColor(cal, getColorParaNota(cal.nota))
                }
                _calificaciones.value = calificacionesConColor

                // Calcular estadísticas
                val promedio = calificaciones.map { c -> c.nota }.average().toFloat()
                _estadisticas.value = Estadisticas(promedio = promedio, totalCalificadas = calificaciones.size)
            }
        }.onFailure {
            _calificaciones.value = emptyList()
        }
    }

    private fun getColorParaNota(nota: Float): Int {
        return when {
            nota >= 4.0f -> Color.parseColor("#4CAF50") // Verde
            nota >= 3.0f -> Color.parseColor("#2196F3") // Azul
            else -> Color.parseColor("#F44336")         // Rojo
        }
    }
}