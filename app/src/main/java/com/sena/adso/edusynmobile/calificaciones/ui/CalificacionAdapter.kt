package com.sena.adso.edusynmobile.calificaciones.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.sena.adso.edusynmobile.R
import java.util.Locale

class CalificacionAdapter : RecyclerView.Adapter<CalificacionAdapter.CalificacionViewHolder>() {

    private var calificaciones: List<CalificacionConColor> = emptyList()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CalificacionViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_calificacion, parent, false)
        return CalificacionViewHolder(view)
    }

    override fun onBindViewHolder(holder: CalificacionViewHolder, position: Int) {
        holder.bind(calificaciones[position])
    }

    override fun getItemCount(): Int = calificaciones.size

    fun submitList(lista: List<CalificacionConColor>) {
        calificaciones = lista
        notifyDataSetChanged()
    }

    class CalificacionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val colorIndicator: View = itemView.findViewById(R.id.color_indicator)
        private val tituloTarea: TextView = itemView.findViewById(R.id.calificacion_titulo_tarea)
        private val nota: TextView = itemView.findViewById(R.id.calificacion_nota)
        private val feedback: TextView = itemView.findViewById(R.id.calificacion_feedback)

        fun bind(calificacionConColor: CalificacionConColor) {
            val calificacion = calificacionConColor.calificacion
            colorIndicator.setBackgroundColor(calificacionConColor.color)
            tituloTarea.text = calificacion.nombreTarea
            nota.text = String.format(Locale.US, "%.1f", calificacion.nota)
            feedback.text = calificacion.retroalimentacion
        }
    }
}