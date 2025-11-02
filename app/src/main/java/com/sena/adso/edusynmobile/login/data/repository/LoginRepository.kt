package com.sena.adso.edusynmobile.login.data.repository

import com.sena.adso.edusynmobile.login.data.LoginDataSource
import com.sena.adso.edusynmobile.login.data.model.LoggedInUser

/**
 * Repositorio para el login. Su constructor está vacío porque su DataSource es un Singleton.
 */
class LoginRepository {

    fun login(user: String, pass: String): Result<LoggedInUser> {
        // Llama directamente al Singleton LoginDataSource
        return LoginDataSource.login(user, pass)
    }
}
