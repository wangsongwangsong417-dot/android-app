package com.helloworld.android.components

import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.helloworld.android.model.CurrentWeather

@Composable
fun WeatherDetailsCard(
    weather: CurrentWeather,
    modifier: Modifier = Modifier,
    onCardClick: (String) -> Unit = {}
) {
    val details = listOf(
        WeatherDetailItem(
            title = "湿度",
            value = "${weather.humidity}%",
            icon = "💧",
            description = "相对湿度",
            type = "humidity"
        ),
        WeatherDetailItem(
            title = "风速",
            value = "${weather.windSpeed} km/h",
            icon = "💨",
            description = "风力强度",
            type = "wind"
        ),
        WeatherDetailItem(
            title = "紫外线",
            value = weather.uvIndex.toString(),
            icon = "☀️",
            description = "UV指数",
            type = "uv"
        ),
        WeatherDetailItem(
            title = "体感温度",
            value = "${weather.feelsLike}°C",
            icon = "🌡️",
            description = "实际体感",
            type = "feelsLike"
        ),
        WeatherDetailItem(
            title = "降水概率",
            value = "${weather.precipitation}%",
            icon = "🌧️",
            description = "降雨概率",
            type = "precipitation"
        ),
        WeatherDetailItem(
            title = "气压",
            value = "1013 hPa",
            icon = "⛈️",
            description = "大气压力",
            type = "pressure"
        )
    )

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.8f),
            contentColor = MaterialTheme.colorScheme.onSurface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 8.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "详细信息",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                details.take(3).forEach { detail ->
                    WeatherDetailItem(
                        item = detail,
                        modifier = Modifier.weight(1f),
                        onItemClick = onCardClick
                    )
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                details.drop(3).forEach { detail ->
                    WeatherDetailItem(
                        item = detail,
                        modifier = Modifier.weight(1f),
                        onItemClick = onCardClick
                    )
                }
            }
        }
    }
}

data class WeatherDetailItem(
    val title: String,
    val value: String,
    val icon: String,
    val description: String,
    val type: String
)

@Composable
fun WeatherDetailItem(
    item: WeatherDetailItem,
    modifier: Modifier = Modifier,
    onItemClick: (String) -> Unit = {}
) {
    val transition = rememberInfiniteTransition()

    val scale by transition.animateFloat(
        initialValue = 1f,
        targetValue = 1.05f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2000),
            repeatMode = androidx.compose.animation.core.RepeatMode.Reverse
        )
    )

    Column(
        modifier = modifier
            .padding(8.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = item.icon,
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.size(24.dp)
            )

            Text(
                text = item.title,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 4.dp)
            )

            Text(
                text = item.value,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 2.dp)
            )
        }
    }
}
