package com.sena.adso.edusynmobile.login.ui

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.sena.adso.edusynmobile.login.data.model.LoggedInUser
import com.sena.adso.edusynmobile.login.data.repository.LoginRepository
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

@ExperimentalCoroutinesApi
class LoginViewModelTest {

    @get:Rule
    val instantExecutorRule = InstantTaskExecutorRule()

    private val testDispatcher = UnconfinedTestDispatcher()

    @Mock
    private lateinit var loginRepository: LoginRepository

    private lateinit var loginViewModel: LoginViewModel

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        Dispatchers.setMain(testDispatcher)
        loginViewModel = LoginViewModel(loginRepository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `iniciarSesion con credenciales válidas actualiza LiveData con Success`() = runTest {
        // Given
        val user = "test"
        val pass = "pass"
        val loggedInUser = LoggedInUser("1", "Test User", "Docente")
        val successResult = Result.success(loggedInUser)
        `when`(loginRepository.login(user, pass)).thenReturn(successResult)

        // When
        loginViewModel.iniciarSesion(user, pass)

        // Then
        assert(loginViewModel.loginResult.value is LoginResult.Success)
        val result = loginViewModel.loginResult.value as LoginResult.Success
        assert(result.user == loggedInUser)
    }
}
