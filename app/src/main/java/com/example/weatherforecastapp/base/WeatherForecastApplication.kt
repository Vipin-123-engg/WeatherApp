package com.example.weatherforecastapp.base

import android.app.Application
import com.example.weatherforecastapp.data.local.database.DatabaseProvider

class WeatherForecastApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        DatabaseProvider.init(applicationContext)
    }
}