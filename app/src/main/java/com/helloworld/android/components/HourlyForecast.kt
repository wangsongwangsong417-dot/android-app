package com.helloworld.android.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.helloworld.android.model.HourlyForecast
import com.helloworld.android.ui.theme.WeatherType
import com.helloworld.android.utils.getWeatherEmoji

@Composable
fun HourlyForecastCard(
    hourlyForecast: List<HourlyForecast>,
    modifier: Modifier = Modifier,
    onHourClick: (Int) -> Unit = {}
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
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
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "24小时预报",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )

            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                itemsIndexed(hourlyForecast) { index, hour ->
                    HourlyForecastItem(
                        hour = hour,
                        modifier = Modifier
                            .padding(8.dp),
                        isCurrentHour = index == 0
                    )
                }
            }
        }
    }
}

@Composable
fun HourlyForecastItem(
    hour: HourlyForecast,
    modifier: Modifier = Modifier,
    isCurrentHour: Boolean = false
) {
    Column(
        modifier = modifier
            .padding(4.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 时间显示
        Text(
            text = hour.time,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = if (isCurrentHour) FontWeight.SemiBold else FontWeight.Medium,
            color = if (isCurrentHour) {
                MaterialTheme.colorScheme.primary
            } else {
                MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
            },
            textAlign = TextAlign.Center
        )

        // 天气图标
        Box(
            modifier = Modifier
                .size(48.dp)
                .padding(8.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = getWeatherEmoji(hour.weatherType),
                style = MaterialTheme.typography.headlineSmall
            )
        }

        // 温度显示
        Text(
            text = "${hour.temperature}°C",
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = if (isCurrentHour) FontWeight.SemiBold else FontWeight.Medium,
            color = MaterialTheme.colorScheme.primary,
            textAlign = TextAlign.Center
        )

        // 降水概率（如果大于0）
        if (hour.precipitation > 0) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "🌧️${hour.precipitation}%",
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.secondary,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

