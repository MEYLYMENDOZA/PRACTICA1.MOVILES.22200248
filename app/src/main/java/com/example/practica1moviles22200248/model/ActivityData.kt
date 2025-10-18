package com.example.practica1moviles22200248.model

// Data class para P2 - Actividad
data class ActivityData(
    val tipo: String = "",
    val duracionMin: Int = 0,
    val intensidad: Intensidad = Intensidad.MEDIA
)

enum class Intensidad {
    BAJA, MEDIA, ALTA
}

