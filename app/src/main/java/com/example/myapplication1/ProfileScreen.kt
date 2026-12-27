package com.example.myapplication1

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Лабораторная работа № 1
// Вариант 1 — Профиль пользователя

@Composable
fun ProfileScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Аватар
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .background(
                            Color(0xFFE3E9F5),
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .padding(bottom = 28.dp)
                            .size(24.dp)
                            .background(
                                Color(0xFF8AA0C1),
                                shape = CircleShape
                            )
                    )
                    Box(
                        modifier = Modifier
                            .padding(top = 24.dp)
                            .size(width = 40.dp, height = 24.dp)
                            .background(
                                color = Color(0xFF8AA0C1),
                                shape = RoundedCornerShape(
                                    topStart = 20.dp,
                                    topEnd = 20.dp
                                )
                            )
                    )
                }

                // Имя и профессия
                Column(
                    modifier = Modifier.padding(top = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Алексей",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1E2B3C)
                    )
                    Text(
                        text = "Android Dev",
                        fontSize = 14.sp,
                        color = Color.Gray,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }

                // Город и возраст
                Row(
                    modifier = Modifier.padding(top = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "📍",
                        fontSize = 12.sp,
                        color = Color(0xFF4A6588)
                    )
                    Text(
                        text = "Москва",
                        fontSize = 14.sp,
                        color = Color(0xFF4A6588),
                        modifier = Modifier.padding(start = 4.dp)
                    )
                    Text(
                        text = "|",
                        fontSize = 14.sp,
                        color = Color.LightGray,
                        modifier = Modifier.padding(horizontal = 12.dp)
                    )
                    Text(
                        text = "📅",
                        fontSize = 12.sp,
                        color = Color(0xFF4A6588)
                    )
                    Text(
                        text = "25 лет",
                        fontSize = 14.sp,
                        color = Color(0xFF4A6588),
                        modifier = Modifier.padding(start = 4.dp)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview() {
    MaterialTheme {
        ProfileScreen()
    }
}