package com.example.campuspark.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.campuspark.ui.CampusParkViewModel
import com.example.campuspark.ui.UiState

@Composable
fun ResultsScreen(state: UiState, vm: CampusParkViewModel, back: () -> Unit) {
    Column(Modifier.padding(16.dp)) {
        Text("Recommended Lot")
        Text(state.result, style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))
        Button(onClick = vm::saveFavorite) { Text("Save Favorite") }
        Button(onClick = back) { Text("Back") }
    }
}

