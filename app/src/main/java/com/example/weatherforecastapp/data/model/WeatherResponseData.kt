package com.example.weatherforecastapp.data.model

import com.google.gson.annotations.SerializedName

data class WeatherResponse(
    @SerializedName("list") val forecastList: List<Forecast>,
    val city: City
)

data class Forecast(
    @SerializedName("dt_txt") val date: String,
    val main: Main,
    val weather: List<Weather>
)

data class Main(val temp: Double)

data class Weather(val main: String, val icon: String)

data class City(val name: String)