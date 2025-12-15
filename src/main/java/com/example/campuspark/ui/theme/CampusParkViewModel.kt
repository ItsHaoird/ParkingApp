package com.example.campuspark.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.campuspark.data.CampusRepository
import com.example.campuspark.data.db.AppDatabase
import com.example.campuspark.data.db.FavoriteRouteEntity
import com.example.campuspark.data.db.ParkingSearchEntity
import com.example.campuspark.logic.RecommendationEngine
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class UiState(
    val entranceId: String? = null,
    val buildingId: String? = null,
    val result: String = ""
)

class CampusParkViewModel(app: Application) : AndroidViewModel(app) {

    private val db = AppDatabase.get(app)

    private val _state = MutableStateFlow(UiState())
    val state: StateFlow<UiState> = _state

    fun selectEntrance(id: String) {
        _state.value = _state.value.copy(entranceId = id)
    }

    fun selectBuilding(id: String) {
        _state.value = _state.value.copy(buildingId = id)
    }

    fun calculate() {
        val e = CampusRepository.entrances.first { it.id == _state.value.entranceId }
        val b = CampusRepository.buildings.first { it.id == _state.value.buildingId }
        val ranked = RecommendationEngine.rank(e, b, CampusRepository.parkingLots)
        val best = ranked.first()
        val minutes = (best.second + best.third) / 100
        _state.value = _state.value.copy(result = best.first.name)

        viewModelScope.launch {
            db.historyDao().insert(
                ParkingSearchEntity(
                    entranceId = e.id,
                    buildingId = b.id,
                    recommendedLotId = best.first.id,
                    totalMinutes = minutes
                )
            )
        }
    }

    fun saveFavorite() {
        viewModelScope.launch {
            db.favoritesDao().insert(
                FavoriteRouteEntity(
                    entranceId = _state.value.entranceId!!,
                    buildingId = _state.value.buildingId!!
                )
            )
        }
    }
}
