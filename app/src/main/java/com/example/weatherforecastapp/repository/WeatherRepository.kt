package com.example.weatherforecastapp.repository

import com.example.weatherforecastapp.data.local.dao.ForecastDao
import com.example.weatherforecastapp.data.local.entity.ForecastEntity
import com.example.weatherforecastapp.data.remote.WeatherApiService

class WeatherRepository(
    private val api: WeatherApiService,
    private val dao: ForecastDao,
    private val apiKey: String
) {
    suspend fun getForecast(city: String): List<ForecastEntity> {
        return try {
            val response = api.getForecast(city, 24, apiKey)
            val filtered = response.forecastList.filterIndexed { index, _ -> index % 8 == 0 } // Every 8th (24h)

            val forecasts = filtered.map {
                ForecastEntity(
                    date = it.date,
                    temp = it.main.temp,
                    condition = it.weather.firstOrNull()?.main ?: "",
                    icon = it.weather.firstOrNull()?.icon ?: "",
                    city = response.city.name
                )
            }

            dao.clearCityForecast(city)
            dao.insertForecasts(forecasts)
            forecasts
        } catch (e: Exception) {
            dao.getForecasts(city)
        }
    }
}
