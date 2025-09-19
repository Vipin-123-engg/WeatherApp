package com.example.weatherforecastapp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.weatherforecastapp.data.local.entity.ForecastEntity

@Dao
interface ForecastDao {
    @Query("SELECT * FROM ForecastEntity WHERE city = :city")
    suspend fun getForecasts(city: String): List<ForecastEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertForecasts(forecasts: List<ForecastEntity>)

    @Query("DELETE FROM ForecastEntity WHERE city = :city")
    suspend fun clearCityForecast(city: String)
}