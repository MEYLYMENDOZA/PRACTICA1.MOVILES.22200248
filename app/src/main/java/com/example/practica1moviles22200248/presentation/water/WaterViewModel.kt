package com.example.practica1moviles22200248.presentation.water

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.practica1moviles22200248.model.Genero

class WaterViewModel : ViewModel() {
    var nombre by mutableStateOf("")
        private set

    var pesoInput by mutableStateOf("")
        private set

    var genero by mutableStateOf(Genero.OTRO)
        private set

    var litros by mutableStateOf(0.0)
        private set

    fun onNombreChange(value: String) {
        nombre = value
    }

    fun onPesoChange(value: String) {
        pesoInput = value
    }

    fun onGeneroChange(g: Genero) {
        genero = g
    }

    fun calcularLitros(): Result<Unit> {
        if (nombre.isBlank()) {
            return Result.failure(Exception("El nombre es obligatorio"))
        }

        val peso = pesoInput.toIntOrNull()
        if (peso == null) {
            return Result.failure(Exception("Peso debe ser un número entero"))
        }

        if (peso < 5 || peso > 200) {
            return Result.failure(Exception("El peso debe estar entre 5 y 200 kg"))
        }

        val factor = when (genero) {
            Genero.MASCULINO -> 1.02
            Genero.FEMENINO -> 1.01
            Genero.OTRO -> 1.00
        }

        litros = peso * 0.035 * factor
        return Result.success(Unit)
    }
}
