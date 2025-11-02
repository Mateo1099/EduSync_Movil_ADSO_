package com.sena.adso.edusynmobile.perfil.ui

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.sena.adso.edusynmobile.R
import com.sena.adso.edusynmobile.SessionManager
import com.sena.adso.edusynmobile.perfil.data.PerfilRepository

class PerfilActivity : AppCompatActivity() {

    private lateinit var viewModel: PerfilViewModel
    private lateinit var nombreEditText: EditText
    private lateinit var apellidoEditText: EditText
    private lateinit var cedulaEditText: EditText
    private lateinit var telefonoEditText: EditText
    private lateinit var direccionEditText: EditText
    private lateinit var emailTextView: TextView
    private lateinit var rolTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_perfil)

        // Binding de vistas
        nombreEditText = findViewById(R.id.perfil_nombre)
        apellidoEditText = findViewById(R.id.perfil_apellido)
        cedulaEditText = findViewById(R.id.perfil_cedula)
        telefonoEditText = findViewById(R.id.perfil_telefono)
        direccionEditText = findViewById(R.id.perfil_direccion)
        emailTextView = findViewById(R.id.perfil_email)
        rolTextView = findViewById(R.id.perfil_rol)
        
        val sessionManager = SessionManager(applicationContext)
        val repository = PerfilRepository()
        val factory = PerfilViewModelFactory(repository, sessionManager)
        viewModel = ViewModelProvider(this, factory).get(PerfilViewModel::class.java)

        viewModel.perfilState.observe(this) {
            when (it) {
                is PerfilState.Exito -> {
                    nombreEditText.setText(it.usuario.nombre)
                    apellidoEditText.setText(it.usuario.apellido)
                    cedulaEditText.setText(it.usuario.cedula)
                    telefonoEditText.setText(it.usuario.telefono)
                    direccionEditText.setText(it.usuario.direccion)
                    emailTextView.text = "Email: ${it.usuario.email}"
                    rolTextView.text = "Rol: ${it.usuario.rol}"
                }
                is PerfilState.Error -> {
                    Toast.makeText(this, it.mensaje, Toast.LENGTH_SHORT).show()
                }
                 else -> { /* No hacer nada para el estado de carga */ }
            }
        }

        findViewById<Button>(R.id.button_guardar).setOnClickListener {
            viewModel.actualizarPerfil(
                nombreEditText.text.toString(),
                apellidoEditText.text.toString(),
                telefonoEditText.text.toString(),
                direccionEditText.text.toString()
            )
            Toast.makeText(this, "Perfil actualizado", Toast.LENGTH_SHORT).show()
        }

        viewModel.cargarPerfil()
    }
}