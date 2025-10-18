package com.example.practica1moviles22200248.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.practica1moviles22200248.presentation.MainScreen
import com.example.practica1moviles22200248.presentation.activity.ActivityScreen
import com.example.practica1moviles22200248.presentation.activity.ActivityViewModel
import com.example.practica1moviles22200248.presentation.cars.CarsScreen
import com.example.practica1moviles22200248.presentation.cars.CarsViewModel
import com.example.practica1moviles22200248.presentation.water.WaterScreen
import com.example.practica1moviles22200248.presentation.water.WaterViewModel

@Composable
fun AppNavGraph() {
    var currentRoute by remember { mutableStateOf("main") }

    when (currentRoute) {
        "main" -> MainScreen(onNavigate = { route -> currentRoute = route })
        "water" -> {
            val vm = WaterViewModel()
            WaterScreen(onBack = { currentRoute = "main" }, viewModel = vm)
        }
        "activity" -> {
            val vm = ActivityViewModel()
            ActivityScreen(onBack = { currentRoute = "main" }, vm = vm)
        }
        "cars" -> {
            val vm = CarsViewModel()
            CarsScreen(onBack = { currentRoute = "main" }, vm = vm)
        }
        else -> MainScreen(onNavigate = { route -> currentRoute = route })
    }
}
