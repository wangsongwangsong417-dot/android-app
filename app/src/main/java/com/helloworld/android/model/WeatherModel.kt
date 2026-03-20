package com.helloworld.android.model

import com.helloworld.android.ui.theme.WeatherType

data class WeatherData(
    val currentWeather: CurrentWeather,
    val hourlyForecast: List<HourlyForecast>,
    val dailyForecast: List<DailyForecast>
)

data class CurrentWeather(
    val temperature: Int,
    val weatherType: WeatherType,
    val condition: String,
    val humidity: Int,
    val windSpeed: Double,
    val uvIndex: Int,
    val feelsLike: Int,
    val precipitation: Int,
    val location: String,
    val date: String
)

data class HourlyForecast(
    val time: String,
    val temperature: Int,
    val weatherType: WeatherType,
    val precipitation: Int
)

data class DailyForecast(
    val day: String,
    val weatherType: WeatherType,
    val minTemperature: Int,
    val maxTemperature: Int,
    val precipitation: Int
)

val mockWeatherData = WeatherData(
    currentWeather = CurrentWeather(
        temperature = 28,
        weatherType = WeatherType.SUNNY,
        condition = "晴朗",
        humidity = 65,
        windSpeed = 12.5,
        uvIndex = 8,
        feelsLike = 32,
        precipitation = 10,
        location = "北京市",
        date = "2025年10月28日"
    ),
    hourlyForecast = listOf(
        HourlyForecast("现在", 28, WeatherType.SUNNY, 10),
        HourlyForecast("13:00", 29, WeatherType.SUNNY, 8),
        HourlyForecast("14:00", 30, WeatherType.SUNNY, 5),
        HourlyForecast("15:00", 29, WeatherType.SUNNY, 3),
        HourlyForecast("16:00", 28, WeatherType.SUNNY, 2),
        HourlyForecast("17:00", 27, WeatherType.SUNNY, 1),
        HourlyForecast("18:00", 26, WeatherType.SUNNY, 1),
        HourlyForecast("19:00", 24, WeatherType.CLOUDY, 0),
        HourlyForecast("20:00", 23, WeatherType.CLOUDY, 0),
        HourlyForecast("21:00", 22, WeatherType.CLOUDY, 0),
        HourlyForecast("22:00", 21, WeatherType.CLOUDY, 0),
        HourlyForecast("23:00", 20, WeatherType.CLOUDY, 0)
    ),
    dailyForecast = listOf(
        DailyForecast("今天", WeatherType.SUNNY, 18, 30, 10),
        DailyForecast("明天", WeatherType.CLOUDY, 17, 28, 30),
        DailyForecast("周三", WeatherType.CLOUDY, 16, 26, 40),
        DailyForecast("周四", WeatherType.RAINY, 15, 24, 70),
        DailyForecast("周五", WeatherType.RAINY, 14, 22, 80),
        DailyForecast("周六", WeatherType.CLOUDY, 15, 25, 50),
        DailyForecast("周日", WeatherType.SUNNY, 16, 27, 20)
    )
)
