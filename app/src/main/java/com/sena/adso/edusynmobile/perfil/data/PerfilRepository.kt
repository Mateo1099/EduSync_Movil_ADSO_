package com.sena.adso.edusynmobile.perfil.data

import com.sena.adso.edusynmobile.perfil.data.model.Usuario

class PerfilRepository() {

    fun obtenerPerfil(userId: String): Result<Usuario> {
        return PerfilDataSource.obtenerPerfil(userId)
    }

    fun actualizarPerfil(userId: String, nombre: String, apellido: String, telefono: String, direccion: String): Result<Usuario> {
        return PerfilDataSource.actualizarPerfil(userId, nombre, apellido, telefono, direccion)
    }
}