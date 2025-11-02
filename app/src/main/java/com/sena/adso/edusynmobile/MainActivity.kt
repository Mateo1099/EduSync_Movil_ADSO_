package com.sena.adso.edusynmobile

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.sena.adso.edusynmobile.login.ui.LoginViewModel
import com.sena.adso.edusynmobile.login.ui.LoginResult

class MainActivity : AppCompatActivity() {

    private val loginViewModel: LoginViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        loginViewModel.loginResult.observe(this) {
            when (it) {
                is LoginResult.Success -> {
                    // TODO: Redirigir a la actividad correspondiente según el rol
                    Toast.makeText(this, "Login Exitoso! Rol: ${it.user.role}", Toast.LENGTH_SHORT).show()
                }
                is LoginResult.Error -> {
                    Toast.makeText(this, "Error en el login", Toast.LENGTH_SHORT).show()
                }
                LoginResult.Loading -> {
                    // TODO: Mostrar un ProgressBar
                }
            }
        }

        // TODO: Llamar a loginViewModel.iniciarSesion(user, pass) desde un botón en tu layout
    }
}
