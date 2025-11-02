package com.sena.adso.edusynmobile

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.sena.adso.edusynmobile.login.data.repository.LoginRepository
import com.sena.adso.edusynmobile.login.ui.LoginResult
import com.sena.adso.edusynmobile.login.ui.LoginViewModel
import com.sena.adso.edusynmobile.login.ui.LoginViewModelFactory
import com.sena.adso.edusynmobile.tareas.ui.TareasActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var loginViewModel: LoginViewModel
    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        sessionManager = SessionManager(applicationContext)

        // Si ya hay una sesión, ir directamente a TareasActivity
        if (sessionManager.obtenerUserId() != null) {
            navegarATareas()
            return
        }

        setContentView(R.layout.activity_main)

        val username = findViewById<EditText>(R.id.username)
        val password = findViewById<EditText>(R.id.password)
        val login = findViewById<Button>(R.id.login)
        val loading = findViewById<ProgressBar>(R.id.loading)

        // --- LÍNEA CORREGIDA ---
        val factory = LoginViewModelFactory(LoginRepository())
        loginViewModel = ViewModelProvider(this, factory).get(LoginViewModel::class.java)

        loginViewModel.loginResult.observe(this) {
            when (it) {
                is LoginResult.Loading -> loading.visibility = View.VISIBLE
                is LoginResult.Success -> {
                    loading.visibility = View.GONE
                    // Guardar sesión
                    sessionManager.guardarDatosSesion(it.user.userId, "fake_token_" + it.user.userId, it.user.role)
                    navegarATareas()
                }
                is LoginResult.Error -> {
                    loading.visibility = View.GONE
                    Toast.makeText(this, "Error en el login", Toast.LENGTH_SHORT).show()
                }
            }
        }

        login.setOnClickListener {
            loginViewModel.iniciarSesion(username.text.toString(), password.text.toString())
        }
    }

    private fun navegarATareas() {
        val intent = Intent(this, TareasActivity::class.java)
        startActivity(intent)
        finish()
    }
}