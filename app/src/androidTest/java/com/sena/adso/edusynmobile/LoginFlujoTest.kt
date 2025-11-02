package com.sena.adso.edusynmobile

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class LoginFlujoTest {

    @get:Rule
    var activityRule: ActivityScenarioRule<LoginActivity> = ActivityScenarioRule(LoginActivity::class.java)

    @Test
    fun login_conUsuarioDocente_navegaATareasYVisualizaLista() {
        // 1. Escribir usuario y contraseña
        onView(withId(R.id.username)).perform(typeText("docente"))
        onView(withId(R.id.password)).perform(typeText("password"), closeSoftKeyboard())

        // 2. Hacer clic en el botón de login
        onView(withId(R.id.login)).perform(click())

        // 3. Verificar que la lista de tareas se muestra en la pantalla.
        //    Espresso esperará automáticamente a que la vista aparezca.
        onView(withId(R.id.recycler_view_tareas)).check(matches(isDisplayed()))

        // 4. Como verificación adicional, comprobar que el título es correcto.
        onView(withText("Tareas de Docente")).check(matches(withParent(withId(R.id.toolbar))))
    }
}
