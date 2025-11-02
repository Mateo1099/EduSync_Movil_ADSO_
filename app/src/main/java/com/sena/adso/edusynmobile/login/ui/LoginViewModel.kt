package com.sena.adso.edusynmobile.login.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sena.adso.edusynmobile.login.data.model.LoggedInUser
import com.sena.adso.edusynmobile.login.data.repository.LoginRepository
import kotlinx.coroutines.launch

sealed class LoginResult {
    data class Success(val user: LoggedInUser) : LoginResult()
    data class Error(val error: Exception) : LoginResult()
    object Loading : LoginResult()
}

class LoginViewModel(private val loginRepository: LoginRepository) : ViewModel() {

    private val _loginResult = MutableLiveData<LoginResult>()
    val loginResult: LiveData<LoginResult> = _loginResult

    fun iniciarSesion(user: String, pass: String) {
        viewModelScope.launch {
            _loginResult.value = LoginResult.Loading
            val result = loginRepository.login(user, pass)
            result.onSuccess {
                _loginResult.value = LoginResult.Success(it)
            }.onFailure {
                _loginResult.value = LoginResult.Error(it as Exception)
            }
        }
    }
}
