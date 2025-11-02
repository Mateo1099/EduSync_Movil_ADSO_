package com.sena.adso.edusynmobile.tareas.data.repository

import com.sena.adso.edusynmobile.tareas.data.TareasDataSource
import com.sena.adso.edusynmobile.tareas.data.model.Tarea

class TareasRepository() {

    suspend fun obtenerTareas(userId: String, rol: String): Result<List<Tarea>> {
        return TareasDataSource.obtenerTareas(userId, rol)
    }
}
