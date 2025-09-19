package com.example.weatherforecastapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class ForecastEntity(
    @PrimaryKey val date: String,
    val temp: Double,
    val condition: String,
    val icon: String,
    val city: String
)