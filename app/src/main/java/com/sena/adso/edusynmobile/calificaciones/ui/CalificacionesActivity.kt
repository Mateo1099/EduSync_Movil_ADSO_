package com.sena.adso.edusynmobile.calificaciones.ui

import android.graphics.Color
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.sena.adso.edusynmobile.R
import com.sena.adso.edusynmobile.SessionManager
import com.sena.adso.edusynmobile.calificaciones.data.CalificacionesRepository
import java.util.Locale

class CalificacionesActivity : AppCompatActivity() {

    private lateinit var viewModel: CalificacionesViewModel
    private lateinit var adapter: CalificacionAdapter
    private lateinit var pieChart: PieChart
    private lateinit var promedioText: TextView
    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calificaciones)

        sessionManager = SessionManager(applicationContext)
        val userId = sessionManager.obtenerUserId() ?: ""
        val userRole = sessionManager.obtenerUserRole() ?: ""

        val repository = CalificacionesRepository()
        val factory = CalificacionesViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory).get(CalificacionesViewModel::class.java)

        pieChart = findViewById(R.id.pieChart)
        promedioText = findViewById(R.id.promedio_text)

        setupRecyclerView()
        setupObservers()

        viewModel.cargarCalificaciones(userId, userRole)
    }

    private fun setupRecyclerView() {
        val recyclerView: RecyclerView = findViewById(R.id.recycler_view_calificaciones)
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = CalificacionAdapter()
        recyclerView.adapter = adapter
    }

    private fun setupObservers() {
        viewModel.calificaciones.observe(this) {
            adapter.submitList(it)
        }

        viewModel.estadisticas.observe(this) {
            promedioText.text = String.format(Locale.US, "%.1f", it.promedio)
            setupPieChart(it.promedio)
        }
    }

    private fun setupPieChart(promedio: Float) {
        val entries = listOf(
            PieEntry(promedio, "Promedio"),
            PieEntry(5.0f - promedio, "") // Lo que falta para llegar a 5
        )

        val dataSet = PieDataSet(entries, "").apply {
            colors = listOf(Color.parseColor("#2196F3"), Color.parseColor("#E0E0E0"))
            setDrawValues(false) // No mostrar valores en el gráfico
        }

        pieChart.apply {
            data = PieData(dataSet)
            isDrawHoleEnabled = true
            holeRadius = 75f
            description.isEnabled = false
            legend.isEnabled = false
            setTouchEnabled(false)
            invalidate() // Refrescar el gráfico
        }
    }
}
