package com.example.practica1moviles22200248.model

// Data class para P1 - Agua
data class WaterData(
    val nombre: String = "",
    val pesoKg: Int = 70,
    val genero: Genero = Genero.OTRO
)

enum class Genero {
    MASCULINO, FEMENINO, OTRO
}

