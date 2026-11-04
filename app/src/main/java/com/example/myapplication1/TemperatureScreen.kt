package com.example.myapplication1

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TemperatureScreen() {
    var temperature by remember { mutableIntStateOf(22) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Температура",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "$temperature °C",
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 24.dp)
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.padding(bottom = 24.dp)
        ) {
            Button(
                onClick = { if (temperature > 16) temperature-- },
                modifier = Modifier.size(64.dp)
            ) {
                Text(text = "-", fontSize = 24.sp)
            }

            Button(
                onClick = { if (temperature < 30) temperature++ },
                modifier = Modifier.size(64.dp)
            ) {
                Text(text = "+", fontSize = 24.sp)
            }
        }

        val statusText = when {
            temperature > 25 -> "Жарко"
            temperature < 20 -> "Прохладно"
            else -> "Комфортная температура"
        }

        Text(
            text = statusText,
            fontSize = 18.sp,
            color = Color.Gray
        )
    }
}