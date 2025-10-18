package com.example.practica1moviles22200248.presentation.activity

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.practica1moviles22200248.model.Intensidad

class ActivityViewModel : ViewModel() {
    val caloriesPerMinMap = mapOf(
        "Correr" to 10,
        "Caminar" to 5,
        "Nadar" to 8,
        "Ciclismo" to 7,
        "Yoga" to 4
    )

    var tipo by mutableStateOf("Correr")
        private set

    var duracion by mutableStateOf(30)
        private set

    var intensidad by mutableStateOf(Intensidad.MEDIA)
        private set

    var caloriasTotales by mutableStateOf(0.0)
        private set

    fun onTipoChange(value: String) {
        tipo = value
    }

    fun onDuracionChange(value: Int) {
        duracion = value
    }

    fun onIntensidadChange(value: Intensidad) {
        intensidad = value
    }

    fun calcularCalorias(): Result<Unit> {
        if (duracion <= 0) {
            caloriasTotales = 0.0
            return Result.failure(IllegalArgumentException("La duración debe ser un entero positivo"))
        }

        val calPerMin = caloriesPerMinMap[tipo] ?: return Result.failure(IllegalArgumentException("Tipo de actividad no válido"))

        val factor = when (intensidad) {
            Intensidad.BAJA -> 0.8
            Intensidad.MEDIA -> 1.0
            Intensidad.ALTA -> 1.2
        }

        val total = calPerMin * duracion * factor
        caloriasTotales = total
        return Result.success(Unit)
    }
}
