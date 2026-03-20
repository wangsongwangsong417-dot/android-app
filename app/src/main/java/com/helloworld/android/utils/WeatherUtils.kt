package com.helloworld.android.utils

import com.helloworld.android.ui.theme.WeatherType

fun getWeatherEmoji(weatherType: WeatherType): String {
    return when (weatherType) {
        WeatherType.SUNNY -> "☀️"
        WeatherType.CLOUDY -> "☁️"
        WeatherType.RAINY -> "🌧️"
        WeatherType.SNOWY -> "❄️"
        WeatherType.STORMY -> "⛈️"
    }
}
