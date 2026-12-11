package com.example.taller2_bim2

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
internal fun HOME(
    onEjercicio: (Ejercicio) -> Unit,
    onNavegar: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Taller de layouts", style = MaterialTheme.typography.headlineMedium)

        Ejercicio.entries.forEach { ejercicio ->
            Button(onClick = { onEjercicio(ejercicio) }, modifier = Modifier.fillMaxWidth()) {
                Text(ejercicio.titulo)
            }
        }

        TextButton(onClick = onNavegar) {
            Text("Ventana de la clase anterior")
        }
    }
}
