package com.example.weatherforecastapp.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.weatherforecastapp.R
import com.example.weatherforecastapp.data.local.database.DatabaseProvider
import com.example.weatherforecastapp.data.local.entity.ForecastEntity
import com.example.weatherforecastapp.data.model.Forecast
import com.example.weatherforecastapp.data.remote.RetrofitClient
import com.example.weatherforecastapp.repository.WeatherRepository
import com.example.weatherforecastapp.ui.theme.WeatherForecastAppTheme
import com.example.weatherforecastapp.utils.APIConstants
import com.example.weatherforecastapp.viewmodel.WeatherViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val repository = WeatherRepository(
            RetrofitClient.api,
            DatabaseProvider.db.forecastDao(),
            APIConstants.WEATHER_API_KEY
        )

        val viewModel = WeatherViewModel(repository)

        setContent {
            WeatherForecastAppTheme {
                Scaffold(
                    topBar = {
                        WeatherToolbar(title = stringResource(R.string._3_day_weather_forecast))
                    }
                ) { paddingValues ->
                    WeatherScreen(
                        viewModel = viewModel,
                        modifier = Modifier.padding(paddingValues)
                    )
                }
            }
        }
    }
}

@Composable
fun WeatherToolbar(title: String) {
    TopAppBar(
        title = {
            Text(
                text = title,
                style = MaterialTheme.typography.h6
            )
        },
        backgroundColor = MaterialTheme.colors.primary,
        contentColor = Color.White,
        elevation = 4.dp,
        modifier = Modifier.statusBarsPadding()
    )
}

@Composable
fun WeatherScreen(viewModel: WeatherViewModel?, modifier: Modifier) {
    val forecastList = viewModel?.forecastList ?: emptyList()

    Column(modifier = modifier.padding(16.dp)) {
        Row(
            modifier = Modifier.padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextField(
                value = viewModel?.cityName ?: "",
                onValueChange = { viewModel?.cityName = it },
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 8.dp),
                placeholder = { Text(stringResource(R.string.enter_city)) }
            )
            Button(onClick = { viewModel?.fetchWeather() }) {
                Text(stringResource(R.string.search))
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Show empty state if no data
        if (forecastList.isEmpty()) {
            EmptyStateMessage()
        } else {
            LazyColumn {
                items(forecastList) { forecast ->
                    Forecast(forecast)
                }
            }
        }
    }
}

@Composable
fun Forecast(forecast: ForecastEntity) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = forecast.date, fontWeight = FontWeight.Bold)
                Text(text = "${forecast.temp}°C - ${forecast.condition}")
            }
            AsyncImage(
                model = "https://openweathermap.org/img/wn/${forecast.icon}@2x.png",
                contentDescription = null,
                modifier = Modifier.size(48.dp)
            )
        }
    }
}

@Composable
fun EmptyStateMessage() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 48.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Icon(
            imageVector = Icons.Default.CloudOff,
            contentDescription = stringResource(R.string.no_data),
            modifier = Modifier.size(80.dp),
            tint = Color.Gray
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = stringResource(R.string.fore_cast_data_not_available),
            textAlign = TextAlign.Center,
            color = Color.Gray,
            fontSize = 16.sp
        )
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    WeatherForecastAppTheme {
        //WeatherScreen(null,)
    }
}