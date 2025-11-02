package com.sena.adso.edusynmobile.configuracion.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.google.android.material.switchmaterial.SwitchMaterial
import com.sena.adso.edusynmobile.LoginActivity
import com.sena.adso.edusynmobile.R
import com.sena.adso.edusynmobile.SessionManager

class ConfiguracionActivity : AppCompatActivity() {

    private lateinit var viewModel: ConfiguracionViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_configuracion)

        val sessionManager = SessionManager(applicationContext)
        val factory = ConfiguracionViewModelFactory(sessionManager)
        viewModel = ViewModelProvider(this, factory).get(ConfiguracionViewModel::class.java)

        val modoOscuroSwitch: SwitchMaterial = findViewById(R.id.switch_modo_oscuro)
        modoOscuroSwitch.isChecked = sessionManager.esModoOscuroActivado()

        modoOscuroSwitch.setOnCheckedChangeListener { _, isChecked ->
            viewModel.cambiarModoOscuro(isChecked)
        }

        findViewById<Button>(R.id.button_logout).setOnClickListener {
            viewModel.cerrarSesion()
        }

        viewModel.sesionCerrada.observe(this) {
            if (it) {
                val intent = Intent(this, LoginActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
            }
        }
    }
}