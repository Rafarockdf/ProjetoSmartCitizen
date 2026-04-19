package com.example.hackatontecnogame

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.hackatontecnogame.ui.screens.SmartCitizenApp
import com.example.hackatontecnogame.ui.theme.HackatonTecnogameTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HackatonTecnogameTheme {
                SmartCitizenApp()
            }
        }
    }
}
