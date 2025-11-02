package com.sena.adso.edusynmobile.tareas.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.sena.adso.edusynmobile.R
import com.sena.adso.edusynmobile.tareas.data.model.Tarea
import java.text.SimpleDateFormat
import java.util.Locale

class TareaAdapter(private val onSubirClicked: (Tarea) -> Unit) : RecyclerView.Adapter<TareaAdapter.TareaViewHolder>() {

    private var tareas: List<Tarea> = emptyList()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TareaViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_tarea, parent, false)
        return TareaViewHolder(view)
    }

    override fun onBindViewHolder(holder: TareaViewHolder, position: Int) {
        val tarea = tareas[position]
        holder.bind(tarea, onSubirClicked)
    }

    override fun getItemCount(): Int = tareas.size

    fun submitList(listaTareas: List<Tarea>) {
        tareas = listaTareas
        notifyDataSetChanged()
    }

    class TareaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val titulo: TextView = itemView.findViewById(R.id.tarea_titulo)
        private val descripcion: TextView = itemView.findViewById(R.id.tarea_descripcion)
        private val fecha: TextView = itemView.findViewById(R.id.tarea_fecha)
        private val estado: TextView = itemView.findViewById(R.id.tarea_estado)
        private val botonSubir: Button = itemView.findViewById(R.id.button_subir)

        fun bind(tarea: Tarea, onSubirClicked: (Tarea) -> Unit) {
            titulo.text = tarea.titulo
            descripcion.text = tarea.descripcion
            
            val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            fecha.text = "Entrega: ${dateFormat.format(tarea.fechaEntrega)}"
            
            estado.text = tarea.estado
            
            botonSubir.setOnClickListener { onSubirClicked(tarea) }
        }
    }
}