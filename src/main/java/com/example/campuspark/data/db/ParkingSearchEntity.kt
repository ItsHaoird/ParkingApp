package com.example.campuspark.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "parking_history")
data class ParkingSearchEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val entranceId: String,
    val buildingId: String,
    val recommendedLotId: String,
    val totalMinutes: Double
)
