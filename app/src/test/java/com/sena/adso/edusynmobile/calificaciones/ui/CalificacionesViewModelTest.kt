package com.sena.adso.edusynmobile.calificaciones.ui

import android.graphics.Color
import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.sena.adso.edusynmobile.calificaciones.data.CalificacionesRepository
import com.sena.adso.edusynmobile.calificaciones.data.model.Calificacion
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito.`when`
import org.mockito.MockitoAnnotations

class CalificacionesViewModelTest {

    @get:Rule
    val instantExecutorRule = InstantTaskExecutorRule()

    @Mock
    private lateinit var repository: CalificacionesRepository

    private lateinit var viewModel: CalificacionesViewModel

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        viewModel = CalificacionesViewModel(repository)
    }

    @Test
    fun `asignarColores - nota alta (4,5) debe ser VERDE`() {
        // Given
        val calificaciones = listOf(Calificacion("1", "Tarea 1", 4.5f, ""))
        `when`(repository.obtenerCalificaciones("user", "rol")).thenReturn(Result.success(calificaciones))

        // When
        viewModel.cargarCalificaciones("user", "rol")

        // Then
        val resultado = viewModel.calificaciones.value?.first()
        assertEquals(Color.parseColor("#4CAF50"), resultado?.color)
    }

    @Test
    fun `asignarColores - nota media (3,5) debe ser AZUL`() {
        // Given
        val calificaciones = listOf(Calificacion("1", "Tarea 1", 3.5f, ""))
        `when`(repository.obtenerCalificaciones("user", "rol")).thenReturn(Result.success(calificaciones))

        // When
        viewModel.cargarCalificaciones("user", "rol")

        // Then
        val resultado = viewModel.calificaciones.value?.first()
        assertEquals(Color.parseColor("#2196F3"), resultado?.color)
    }

    @Test
    fun `asignarColores - nota baja (2,9) debe ser ROJO`() {
        // Given
        val calificaciones = listOf(Calificacion("1", "Tarea 1", 2.9f, ""))
        `when`(repository.obtenerCalificaciones("user", "rol")).thenReturn(Result.success(calificaciones))

        // When
        viewModel.cargarCalificaciones("user", "rol")

        // Then
        val resultado = viewModel.calificaciones.value?.first()
        assertEquals(Color.parseColor("#F44336"), resultado?.color)
    }
}
