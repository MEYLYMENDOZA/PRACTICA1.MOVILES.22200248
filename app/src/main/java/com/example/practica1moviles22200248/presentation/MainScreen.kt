package com.example.practica1moviles22200248.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(onNavigate: (String) -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Menú Principal") })
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(onClick = { onNavigate("water") }, modifier = Modifier.padding(8.dp)) {
                Text("P1: Calculadora de consumo de agua")
            }
            Button(onClick = { onNavigate("activity") }, modifier = Modifier.padding(8.dp)) {
                Text("P2: Registro de Actividad Física")
            }
            Button(onClick = { onNavigate("cars") }, modifier = Modifier.padding(8.dp)) {
                Text("P3: Catálogo de autos deportivos")
            }
        }
    }
}
