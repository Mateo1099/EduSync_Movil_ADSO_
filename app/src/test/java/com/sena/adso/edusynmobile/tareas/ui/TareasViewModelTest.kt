package com.sena.adso.edusynmobile.tareas.ui

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.sena.adso.edusynmobile.tareas.data.model.Tarea
import com.sena.adso.edusynmobile.tareas.data.repository.TareasRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito.`when`
import org.mockito.MockitoAnnotations
import java.util.Date

@ExperimentalCoroutinesApi
class TareasViewModelTest {

    @get:Rule
    val instantExecutorRule = InstantTaskExecutorRule()

    private val testDispatcher = UnconfinedTestDispatcher()

    @Mock
    private lateinit var tareasRepository: TareasRepository

    private lateinit var tareasViewModel: TareasViewModel

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        Dispatchers.setMain(testDispatcher)
        tareasViewModel = TareasViewModel(tareasRepository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `cargarTareas para Alumno devuelve lista filtrada exitosamente`() = runTest {
        // Given
        val userId = "alumno_id"
        val userRole = "Alumno"
        val tareasDePrueba = listOf(Tarea("1", "Tarea de Alumno", "Desc", Date(), "Pendiente"))
        val successResult = Result.success(tareasDePrueba)
        `when`(tareasRepository.obtenerTareas(userId, userRole)).thenReturn(successResult)

        // When
        tareasViewModel.cargarTareas(userId, userRole)

        // Then
        val result = tareasViewModel.tareasResult.value
        assert(result is TareasResult.Success)
        val successState = result as TareasResult.Success
        assert(successState.tareas.size == 1)
        assert(successState.tareas[0].titulo == "Tarea de Alumno")
    }
}
