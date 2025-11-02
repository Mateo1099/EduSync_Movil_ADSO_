package com.sena.adso.edusynmobile.perfil.ui

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.sena.adso.edusynmobile.SessionManager
import com.sena.adso.edusynmobile.perfil.data.PerfilRepository
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito.verify
import org.mockito.MockitoAnnotations

class PerfilViewModelTest {

    @get:Rule
    val instantExecutorRule = InstantTaskExecutorRule()

    @Mock
    private lateinit var repository: PerfilRepository

    @Mock
    private lateinit var sessionManager: SessionManager

    private lateinit var viewModel: PerfilViewModel

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        viewModel = PerfilViewModel(repository, sessionManager)
    }

    @Test
    fun `cerrarSesion - debe limpiar sesion y notificar a la UI`() {
        // When
        viewModel.cerrarSesion()

        // Then
        // Verificar que el método para limpiar la sesión fue llamado
        verify(sessionManager).limpiarSesion()

        // Verificar que el estado de la UI se actualizó a SesionCerrada
        assertTrue(viewModel.perfilState.value is PerfilState.SesionCerrada)
    }
}
