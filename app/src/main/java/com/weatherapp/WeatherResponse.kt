package com.weatherapp
import com.squareup.moshi.Json

data class WeatherResponse(
    @field:Json(name = "weather") val weather: List<Weather>,
    @field:Json(name = "name") val name: String
)

data class Weather(
    @field:Json(name = "main") val main: String,
    @field:Json(name = "description") val description: String,
    @field:Json(name = "icon") val icon: String
)