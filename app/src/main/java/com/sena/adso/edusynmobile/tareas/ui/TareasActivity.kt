package com.sena.adso.edusynmobile.tareas.ui

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.sena.adso.edusynmobile.R
import com.sena.adso.edusynmobile.SessionManager
import com.sena.adso.edusynmobile.calificaciones.ui.CalificacionesActivity
import com.sena.adso.edusynmobile.configuracion.ui.ConfiguracionActivity
import com.sena.adso.edusynmobile.perfil.ui.PerfilActivity
import com.sena.adso.edusynmobile.tareas.data.repository.TareasRepository

class TareasActivity : AppCompatActivity() {

    private lateinit var viewModel: TareasViewModel
    private lateinit var tareasAdapter: TareaAdapter
    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tareas)

        sessionManager = SessionManager(applicationContext)
        val userId = sessionManager.obtenerUserId() ?: ""
        val userRole = sessionManager.obtenerUserRole() ?: ""

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.title = "Tareas de $userRole"

        val repository = TareasRepository()
        val factory = TareasViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory).get(TareasViewModel::class.java)

        setupRecyclerView()

        val loadingProgressBar: ProgressBar = findViewById(R.id.loading_tareas)

        viewModel.tareasResult.observe(this) {
            when (it) {
                is TareasResult.Loading -> loadingProgressBar.visibility = View.VISIBLE
                is TareasResult.Success -> {
                    loadingProgressBar.visibility = View.GONE
                    tareasAdapter.submitList(it.tareas)
                }
                is TareasResult.Error -> {
                    loadingProgressBar.visibility = View.GONE
                    Toast.makeText(this, "Error al cargar las tareas", Toast.LENGTH_SHORT).show()
                }
            }
        }

        if (userRole == "Padre") {
            // Los padres ven las tareas del alumno "Pepito" por ahora
            viewModel.cargarTareas("id_pepito", "Alumno")
        } else {
            viewModel.cargarTareas(userId, userRole)
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.tareas_menu, menu)
        val userRole = sessionManager.obtenerUserRole()
        // El padre de familia no tiene perfil propio ni puede ver calificaciones generales
        if (userRole == "Padre") {
            menu.findItem(R.id.action_ver_perfil).isVisible = false
            menu.findItem(R.id.action_ver_calificaciones).isVisible = false
        }
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_ver_perfil -> {
                startActivity(Intent(this, PerfilActivity::class.java))
                true
            }
            R.id.action_ver_calificaciones -> {
                startActivity(Intent(this, CalificacionesActivity::class.java))
                true
            }
            R.id.action_ver_configuracion -> {
                startActivity(Intent(this, ConfiguracionActivity::class.java))
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun setupRecyclerView() {
        val recyclerView: RecyclerView = findViewById(R.id.recycler_view_tareas)
        recyclerView.layoutManager = LinearLayoutManager(this)
        tareasAdapter = TareaAdapter { tarea ->
            // Solo los alumnos pueden subir entregas
            if (sessionManager.obtenerUserRole() == "Alumno") {
                viewModel.subirArchivo(tarea.id, "uri_del_archivo_seleccionado")
                Toast.makeText(this, "Simulando subida para: ${tarea.titulo}", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Esta acción solo está permitida para Alumnos", Toast.LENGTH_SHORT).show()
            }
        }
        recyclerView.adapter = tareasAdapter
    }
}
