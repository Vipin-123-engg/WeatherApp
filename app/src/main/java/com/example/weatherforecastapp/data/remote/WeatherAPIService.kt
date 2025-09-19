package com.example.weatherforecastapp.data.remote

import com.example.weatherforecastapp.data.model.WeatherResponse
import com.example.weatherforecastapp.utils.APIConstants
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApiService {
    @GET(APIConstants.WEATHER_FORECAST)
    suspend fun getForecast(
        @Query("q") city: String,
        @Query("cnt") count: Int = 24, // 3 days (8 intervals/day)
        @Query("appid") apiKey: String,
        @Query("units") units: String = "metric"
    ): WeatherResponse
}