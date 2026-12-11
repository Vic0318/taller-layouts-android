
package com.example.taller2_bim2

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.taller2_bim2.ui.theme.Taller2_Bim2Theme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            Taller2_Bim2Theme {

                var mostrarHome by remember {
                    mutableStateOf(false)
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    if (mostrarHome) {
                        HOME2(
                            onRegresar = {
                                mostrarHome = false
                            },
                            modifier = Modifier.padding(innerPadding)
                        )
                    } else {
                        HOME(
                            onEjercicio = { ejercicio ->
                                val intent = Intent(this@MainActivity, EjercicioActivity::class.java)
                                    .putExtra(EjercicioActivity.EXTRA_EJERCICIO, ejercicio.name)
                                startActivity(intent)
                            },
                            onNavegar = {
                                mostrarHome = true
                            },
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
                }
            }
        }
    }
}
