package com.example.campuspark.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface HistoryDao {
    @Insert
    suspend fun insert(entry: ParkingSearchEntity)

    @Query("SELECT * FROM parking_history ORDER BY id DESC")
    suspend fun getAll(): List<ParkingSearchEntity>
}
