package com.example.campuspark

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.campuspark.ui.CampusParkViewModel
import com.example.campuspark.ui.navigation.AppNav
import com.example.campuspark.ui.theme.CampusParkTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CampusParkTheme {
                val vm: CampusParkViewModel = viewModel()
                AppNav(vm)
            }
        }
    }
}
