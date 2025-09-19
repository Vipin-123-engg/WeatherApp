package com.example.weatherforecastapp.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.weatherforecastapp.data.local.dao.ForecastDao
import com.example.weatherforecastapp.data.local.entity.ForecastEntity
import com.example.weatherforecastapp.utils.AppConstants

@Database(entities = [ForecastEntity::class], version = 1)
abstract class WeatherDatabase : RoomDatabase() {
    abstract fun forecastDao(): ForecastDao
}

object DatabaseProvider {
    lateinit var db: WeatherDatabase

    fun init(context: Context) {
        db = Room.databaseBuilder(
            context,
            WeatherDatabase::class.java,
            AppConstants.DB_NAME
        ).build()
    }
}