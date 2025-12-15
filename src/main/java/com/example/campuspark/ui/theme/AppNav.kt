package com.example.campuspark.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.campuspark.ui.CampusParkViewModel
import com.example.campuspark.ui.screens.*

@Composable
fun AppNav(vm: CampusParkViewModel) {
    val nav = rememberNavController()
    val state by vm.state.collectAsState()

    NavHost(nav, "home") {
        composable("home") {
            HomeScreen(state, vm, { nav.navigate("results") })
        }
        composable("results") {
            ResultsScreen(state, vm, { nav.popBackStack() })
        }
        composable("favorites") {
            FavoritesScreen({ nav.popBackStack() })
        }
    }
}
