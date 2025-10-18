package com.example.practica1moviles22200248

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.practica1moviles22200248.ui.theme.PRACTICA1MOVILES22200248Theme
import com.example.practica1moviles22200248.presentation.navigation.AppNavGraph

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PRACTICA1MOVILES22200248Theme {
                AppNavGraph()
            }
        }
    }
}
