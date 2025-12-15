package com.example.campuspark.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoritesDao {
    @Insert
    suspend fun insert(route: FavoriteRouteEntity)

    @Query("SELECT * FROM favorite_routes")
    fun getAll(): Flow<List<FavoriteRouteEntity>>

    @Query("DELETE FROM favorite_routes WHERE id = :id")
    suspend fun delete(id: Long)
}
