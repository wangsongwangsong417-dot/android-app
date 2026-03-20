package com.helloworld.android.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.helloworld.android.components.CurrentWeatherCard
import com.helloworld.android.components.DailyForecastCard
import com.helloworld.android.components.HourlyForecastCard
import com.helloworld.android.components.WeatherDetailsCard
import com.helloworld.android.model.WeatherData
import com.helloworld.android.model.mockWeatherData

@Composable
fun WeatherScreen() {
    var weatherData by remember { mutableStateOf<WeatherData?>(null) }
    var isLoading by remember { mutableStateOf(true) }

    // 模拟数据加载
    androidx.compose.runtime.LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(1000)
        weatherData = mockWeatherData
        isLoading = false
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                            MaterialTheme.colorScheme.surface.copy(alpha = 0.9f)
                        )
                    )
                ),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (isLoading) {
                LoadingState()
            } else {
                WeatherContent(weatherData!!)
            }
        }
    }
}

@Composable
fun LoadingState() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        CircularProgressIndicator(
            color = MaterialTheme.colorScheme.primary,
            strokeWidth = 4.dp,
            modifier = Modifier.size(60.dp)
        )
        Text(
            text = "加载天气数据...",
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
            modifier = Modifier.padding(top = 16.dp)
        )
    }
}

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun WeatherContent(weatherData: WeatherData) {
    AnimatedVisibility(
        visible = true,
        enter = fadeIn(animationSpec = tween(800)) + slideInVertically(
            initialOffsetY = { -50 },
            animationSpec = tween(800)
        ),
        exit = fadeOut(animationSpec = tween(500)) + slideOutVertically(
            targetOffsetY = { -50 },
            animationSpec = tween(500)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(vertical = 16.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 当前天气卡片
            CurrentWeatherCard(
                weather = weatherData.currentWeather,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            )

            // 详细信息卡片
            WeatherDetailsCard(
                weather = weatherData.currentWeather,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                onCardClick = { type ->
                    // 处理卡片点击事件
                    println("Clicked on: $type")
                }
            )

            // 24小时预报
            HourlyForecastCard(
                hourlyForecast = weatherData.hourlyForecast,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                onHourClick = { index ->
                    // 处理小时预报点击
                    println("Clicked on hour: $index")
                }
            )

            // 7天预报
            DailyForecastCard(
                dailyForecast = weatherData.dailyForecast,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                onDayClick = { index ->
                    // 处理天数预报点击
                    println("Clicked on day: $index")
                }
            )
        }
    }
}
