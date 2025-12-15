package com.example.campuspark.ui.screens

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

@Composable
fun FavoritesScreen(back: () -> Unit) {
    Button(onClick = back) { Text("Back") }
}
