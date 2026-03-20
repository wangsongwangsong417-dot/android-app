package com.helloworld.android.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color

// 晴天主题色彩
private val SunnyLightColors = lightColorScheme(
    primary = Color(0xFF4A90E2),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE8F4FD),
    onPrimaryContainer = Color(0xFF001E3C),
    secondary = Color(0xFFF5A623),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFF3E0),
    onSecondaryContainer = Color(0xFF3E2700),
    tertiary = Color(0xFF7B68EE),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFF3E8FF),
    onTertiaryContainer = Color(0xFF251B4D),
    background = Color(0xFFF5F7FA),
    onBackground = Color(0xFF1A1D21),
    surface = Color.White,
    onSurface = Color(0xFF1A1D21),
    surfaceVariant = Color(0xFFF0F2F5),
    onSurfaceVariant = Color(0xFF4A4D52),
    outline = Color(0xFF878C92),
    outlineVariant = Color(0xFFC9CDD4),
    error = Color(0xFFD32F2F),
    onError = Color.White,
)

private val SunnyDarkColors = darkColorScheme(
    primary = Color(0xFF90CAF9),
    onPrimary = Color(0xFF00325B),
    primaryContainer = Color(0xFF004B7B),
    onPrimaryContainer = Color(0xFFCDE5FF),
    secondary = Color(0xFFFFB74D),
    onSecondary = Color(0xFF5E3500),
    secondaryContainer = Color(0xFF854D00),
    onSecondaryContainer = Color(0xFFFFE0B2),
    tertiary = Color(0xFFCAB6FF),
    onTertiary = Color(0xFF392E67),
    tertiaryContainer = Color(0xFF51437B),
    onTertiaryContainer = Color(0xFFE9DEFF),
    background = Color(0xFF1A1D21),
    onBackground = Color(0xFFE5E7EB),
    surface = Color(0xFF262A2E),
    onSurface = Color(0xFFE5E7EB),
    surfaceVariant = Color(0xFF3A3E43),
    onSurfaceVariant = Color(0xFFC9CDD4),
    outline = Color(0xFF949AA0),
    outlineVariant = Color(0xFF4A4D52),
    error = Color(0xFFF44336),
    onError = Color.White,
)

// 多云主题色彩
private val CloudyLightColors = lightColorScheme(
    primary = Color(0xFF757575),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFEEEEEE),
    onPrimaryContainer = Color(0xFF212121),
    secondary = Color(0xFF9E9E9E),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFF5F5F5),
    onSecondaryContainer = Color(0xFF424242),
    tertiary = Color(0xFFBDBDBD),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFF5F5F5),
    onTertiaryContainer = Color(0xFF424242),
    background = Color(0xFFF5F5F5),
    onBackground = Color(0xFF212121),
    surface = Color.White,
    onSurface = Color(0xFF212121),
    surfaceVariant = Color(0xFFF0F0F0),
    onSurfaceVariant = Color(0xFF424242),
    outline = Color(0xFF9E9E9E),
    outlineVariant = Color(0xFFE0E0E0),
    error = Color(0xFFD32F2F),
    onError = Color.White,
)

private val CloudyDarkColors = darkColorScheme(
    primary = Color(0xFF9E9E9E),
    onPrimary = Color(0xFF212121),
    primaryContainer = Color(0xFF424242),
    onPrimaryContainer = Color(0xFFEEEEEE),
    secondary = Color(0xFF757575),
    onSecondary = Color(0xFFE0E0E0),
    secondaryContainer = Color(0xFF424242),
    onSecondaryContainer = Color(0xFFEEEEEE),
    tertiary = Color(0xFF616161),
    onTertiary = Color(0xFFE0E0E0),
    tertiaryContainer = Color(0xFF303030),
    onTertiaryContainer = Color(0xFFE0E0E0),
    background = Color(0xFF121212),
    onBackground = Color(0xFFE0E0E0),
    surface = Color(0xFF1E1E1E),
    onSurface = Color(0xFFE0E0E0),
    surfaceVariant = Color(0xFF2E2E2E),
    onSurfaceVariant = Color(0xFFB0B0B0),
    outline = Color(0xFF757575),
    outlineVariant = Color(0xFF424242),
    error = Color(0xFFF44336),
    onError = Color.White,
)

// 雨天主题色彩
private val RainyLightColors = lightColorScheme(
    primary = Color(0xFF5C6BC0),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE8EAF6),
    onPrimaryContainer = Color(0xFF1A237E),
    secondary = Color(0xFF7986CB),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFE8EAF6),
    onSecondaryContainer = Color(0xFF1A237E),
    tertiary = Color(0xFF9FA8DA),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFE8EAF6),
    onTertiaryContainer = Color(0xFF1A237E),
    background = Color(0xFFF5F5F5),
    onBackground = Color(0xFF212121),
    surface = Color.White,
    onSurface = Color(0xFF212121),
    surfaceVariant = Color(0xFFF0F0F0),
    onSurfaceVariant = Color(0xFF424242),
    outline = Color(0xFF9FA8DA),
    outlineVariant = Color(0xFFC5CAE9),
    error = Color(0xFFD32F2F),
    onError = Color.White,
)

private val RainyDarkColors = darkColorScheme(
    primary = Color(0xFF9FA8DA),
    onPrimary = Color(0xFF1A237E),
    primaryContainer = Color(0xFF3F51B5),
    onPrimaryContainer = Color(0xFFC5CAE9),
    secondary = Color(0xFF7986CB),
    onSecondary = Color(0xFF1A237E),
    secondaryContainer = Color(0xFF3F51B5),
    onSecondaryContainer = Color(0xFFC5CAE9),
    tertiary = Color(0xFF5C6BC0),
    onTertiary = Color(0xFF1A237E),
    tertiaryContainer = Color(0xFF3949AB),
    onTertiaryContainer = Color(0xFFC5CAE9),
    background = Color(0xFF121212),
    onBackground = Color(0xFFE0E0E0),
    surface = Color(0xFF1E1E1E),
    onSurface = Color(0xFFE0E0E0),
    surfaceVariant = Color(0xFF2E2E2E),
    onSurfaceVariant = Color(0xFFB0B0B0),
    outline = Color(0xFF7986CB),
    outlineVariant = Color(0xFF3F51B5),
    error = Color(0xFFF44336),
    onError = Color.White,
)

// 天气类型枚举
enum class WeatherType {
    SUNNY,
    CLOUDY,
    RAINY,
    SNOWY,
    STORMY
}

@Composable
fun WeatherTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    weatherType: WeatherType = WeatherType.SUNNY,
    content: @Composable () -> Unit
) {
    val colorScheme = when (weatherType) {
        WeatherType.SUNNY -> if (darkTheme) SunnyDarkColors else SunnyLightColors
        WeatherType.CLOUDY -> if (darkTheme) CloudyDarkColors else CloudyLightColors
        WeatherType.RAINY -> if (darkTheme) RainyDarkColors else RainyLightColors
        WeatherType.SNOWY -> if (darkTheme) SunnyDarkColors else SunnyLightColors
        WeatherType.STORMY -> if (darkTheme) RainyDarkColors else RainyLightColors
    }

    // 系统UI控制器在实际使用时需要添加依赖
    // 目前暂时移除SystemUiController相关代码

    MaterialTheme(
        colorScheme = colorScheme,
        typography = com.helloworld.android.ui.theme.Typography,
        content = content
    )
}
