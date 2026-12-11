package com.example.taller2_bim2

import android.os.Bundle
import android.widget.Button
import android.widget.FrameLayout
import androidx.activity.ComponentActivity

internal enum class Ejercicio(val titulo: String, val layout: Int) {
    PERFIL("LinearLayout · Perfil", R.layout.ejercicio1),
    NOTICIA("RelativeLayout · Noticia", R.layout.ejercicio2),
    LOGIN("ConstraintLayout · Inicio de sesión", R.layout.ejercicio3),
    INSIGNIA("FrameLayout · Notificaciones", R.layout.ejercicio4),
    CALCULADORA("GridLayout · Calculadora", R.layout.ejercicio5)
}

class EjercicioActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val ejercicio = Ejercicio.entries.firstOrNull { it.name == intent.getStringExtra(EXTRA_EJERCICIO) }
        if (ejercicio == null) {
            finish()
            return
        }

        setContentView(R.layout.activity_ejercicio)
        findViewById<Button>(R.id.btnVolver).setOnClickListener { finish() }
        val contenido = findViewById<FrameLayout>(R.id.contenidoEjercicio)
        layoutInflater.inflate(ejercicio.layout, contenido, true)
        if (ejercicio == Ejercicio.LOGIN) {
            findViewById<Button>(R.id.btnCancelar).setOnClickListener { finish() }
        }
    }

    companion object {
        const val EXTRA_EJERCICIO = "com.example.taller2_bim2.EJERCICIO"
    }
}
