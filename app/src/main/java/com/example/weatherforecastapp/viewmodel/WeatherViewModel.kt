package com.example.weatherforecastapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherforecastapp.data.local.entity.ForecastEntity
import com.example.weatherforecastapp.repository.WeatherRepository
import kotlinx.coroutines.launch

class WeatherViewModel(
    private val repository: WeatherRepository
) : ViewModel() {
    var forecastList by mutableStateOf<List<ForecastEntity>>(emptyList())
    var cityName by mutableStateOf("")

    fun fetchWeather() {
        viewModelScope.launch {
            val data = repository.getForecast(cityName.trim())
            forecastList = data
        }
    }
}
