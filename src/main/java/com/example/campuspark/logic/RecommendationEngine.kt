package com.example.campuspark.logic

import com.example.campuspark.data.*

object RecommendationEngine {
    fun rank(entrance: Entrance, building: Building, lots: List<ParkingLot>) =
        lots.map {
            val drive = haversine(entrance.location, it.location)
            val walk = haversine(it.location, building.location)
            Triple(it, drive, walk)
        }.sortedBy { it.second + it.third }
}
