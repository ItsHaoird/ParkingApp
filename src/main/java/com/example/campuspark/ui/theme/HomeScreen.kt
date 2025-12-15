package com.example.campuspark.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.campuspark.data.CampusRepository
import com.example.campuspark.ui.CampusParkViewModel
import com.example.campuspark.ui.UiState

@Composable
fun HomeScreen(state: UiState, vm: CampusParkViewModel, go: () -> Unit) {
    Column(Modifier.padding(16.dp)) {
        CampusRepository.entrances.forEach {
            Button(onClick = { vm.selectEntrance(it.id) }) { Text(it.name) }
        }
        Spacer(Modifier.height(8.dp))
        CampusRepository.buildings.forEach {
            Button(onClick = { vm.selectBuilding(it.id) }) { Text(it.name) }
        }
        Spacer(Modifier.height(16.dp))
        Button(onClick = { vm.calculate(); go() }) { Text("Find Parking") }
    }
}
