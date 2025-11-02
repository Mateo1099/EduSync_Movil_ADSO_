package com.sena.adso.edusynmobile

import android.app.Application
import androidx.appcompat.app.AppCompatDelegate

class EduSyncApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        val sessionManager = SessionManager(applicationContext)
        val modo = if (sessionManager.esModoOscuroActivado()) {
            AppCompatDelegate.MODE_NIGHT_YES
        } else {
            AppCompatDelegate.MODE_NIGHT_NO
        }
        AppCompatDelegate.setDefaultNightMode(modo)
    }
}