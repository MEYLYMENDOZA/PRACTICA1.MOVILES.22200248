package com.example.practica1moviles22200248.presentation.activity

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practica1moviles22200248.model.Intensidad

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ActivityScreen(onBack: () -> Unit, vm: ActivityViewModel) {
    var showErrorDialog by remember { mutableStateOf<String?>(null) }

    showErrorDialog?.let {
        AlertDialog(
            onDismissRequest = { showErrorDialog = null },
            title = { Text("Error de Validación") },
            text = { Text(it) },
            confirmButton = {
                Button(onClick = { showErrorDialog = null }) {
                    Text("Aceptar")
                }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Registro de Actividad Física", color = Color.White) },
                navigationIcon = {
                    TextButton(onClick = { onBack() }) {
                        Text("Atrás", color = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            )
        },
        containerColor = Color(0xFFF5F5F5)
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Tipo de Actividad:", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                horizontalArrangement = Arrangement.SpaceAround,
                modifier = Modifier.fillMaxWidth()
            ) {
                vm.caloriesPerMinMap.keys.forEach { tipo ->
                    ActivityTypeButton(vm, tipo)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = vm.duracion.toString(),
                onValueChange = {
                    val intVal = it.toIntOrNull()
                    if (intVal != null) vm.onDuracionChange(intVal)
                },
                label = { Text("Duración (minutos)") },
                placeholder = { Text("Ej: 30") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text("Intensidad:", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier.fillMaxWidth()
            ) {
                IntensityButton(vm, Intensidad.BAJA, "Baja")
                IntensityButton(vm, Intensidad.MEDIA, "Media")
                IntensityButton(vm, Intensidad.ALTA, "Alta")
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    val res = vm.calcularCalorias()
                    if (res.isFailure) {
                        showErrorDialog = res.exceptionOrNull()?.message ?: "Ocurrió un error desconocido"
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 5.dp)
            ) {
                Text("Calcular Calorías", fontSize = 18.sp)
            }

            Spacer(modifier = Modifier.height(24.dp))

            if (vm.caloriasTotales > 0.0) {
                Text(
                    text = "Has quemado aproximadamente ${String.format("%.2f", vm.caloriasTotales)} calorías.",
                    fontSize = 20.sp,
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Normal,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
        }
    }
}

@Composable
private fun ActivityTypeButton(vm: ActivityViewModel, tipo: String) {
    val isSelected = vm.tipo == tipo
    val backgroundColor = if (isSelected) MaterialTheme.colorScheme.primary else Color.White
    val textColor = if (isSelected) Color.White else MaterialTheme.colorScheme.primary

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(backgroundColor)
            .clickable { vm.onTipoChange(tipo) }
            .padding(horizontal = 16.dp, vertical = 10.dp)
    ) {
        Text(tipo, color = textColor, fontWeight = FontWeight.Medium)
    }
}

@Composable
private fun IntensityButton(vm: ActivityViewModel, intensidad: Intensidad, text: String) {
    val isSelected = vm.intensidad == intensidad
    val backgroundColor = if (isSelected) MaterialTheme.colorScheme.primary else Color.White
    val textColor = if (isSelected) Color.White else MaterialTheme.colorScheme.primary

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(backgroundColor)
            .clickable { vm.onIntensidadChange(intensidad) }
            .padding(horizontal = 16.dp, vertical = 10.dp)
    ) {
        Text(text, color = textColor, fontWeight = FontWeight.Medium)
    }
}
