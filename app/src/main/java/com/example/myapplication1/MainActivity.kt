package com.example.myapplication1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MaterialTheme {
                LabMenu()
            }
        }
    }
}

// Главное меню лабораторных работ
@Composable
fun LabMenu() {
    var selectedLab by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .padding(16.dp)
    ) {
        if (selectedLab == 0) {
            Text(
                text = "Лабораторные работы",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Jetpack Compose",
                fontSize = 16.sp,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            Button(
                onClick = { selectedLab = 1 },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("ЛР № 1 — Профиль пользователя")
            }

            Button(
                onClick = { selectedLab = 2 },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp)
            ) {
                Text("ЛР № 2 — Регулятор температуры")
            }
        } else {
            TextButton(
                onClick = { selectedLab = 0 }
            ) {
                Text("← К списку работ")
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                when (selectedLab) {
                    1 -> ProfileScreen()
                    2 -> TemperatureScreen()
                }
            }
        }
    }
}