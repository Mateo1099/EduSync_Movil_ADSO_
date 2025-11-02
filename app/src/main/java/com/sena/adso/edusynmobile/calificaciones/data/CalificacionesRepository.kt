package com.sena.adso.edusynmobile.calificaciones.data

import com.sena.adso.edusynmobile.calificaciones.data.model.Calificacion

class CalificacionesRepository() {

    fun obtenerCalificaciones(userId: String, rol: String): Result<List<Calificacion>> {
        return CalificacionDataSource.obtenerCalificaciones(userId, rol)
    }
}