package com.example.practica1moviles22200248.presentation.cars

import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.practica1moviles22200248.model.CarData

class CarsViewModel : ViewModel() {
    // Mock data de 5 autos
    private val _cars = mutableStateListOf(
        CarData("Toyota", "Corolla", 20000.0, "https://www.toyota.com/imgix/responsive/images/mlp/colorizer/2024/corolla/1852/040/2.png?q=75&w=1280"),
        CarData("Honda", "Civic", 22000.0, "https://upload.wikimedia.org/wikipedia/commons/7/72/2022_Honda_Civic_exterior.jpg"),
        CarData("Ford", "Mustang", 35000.0, "https://cdn.motor1.com/images/mgl/9xq6W/s1/2023-ford-mustang.jpg"),
        CarData("Chevrolet", "Camaro", 33000.0, "https://cdn.motor1.com/images/mgl/8Yq6v/s1/chevrolet-camaro.jpg"),
        CarData("BMW", "Serie 3", 41000.0, "https://cdn.motor1.com/images/mgl/0x6vV/s1/2023-bmw-3-series.jpg")
    )

    val cars: List<CarData> = _cars

    val totalCost by derivedStateOf {
        _cars.sumOf { it.precio }
    }
}
