package com.helloworld.android.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.dp
import com.helloworld.android.ui.theme.WeatherType
import kotlinx.coroutines.delay
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun WeatherIcon(
    weatherType: WeatherType,
    modifier: Modifier = Modifier,
    size: Int = 120
) {
    Box(modifier = modifier.size(size.dp), contentAlignment = Alignment.Center) {
        when (weatherType) {
            WeatherType.SUNNY -> SunnyIcon(size = size)
            WeatherType.CLOUDY -> CloudyIcon(size = size)
            WeatherType.RAINY -> RainyIcon(size = size)
            WeatherType.SNOWY -> SnowyIcon(size = size)
            WeatherType.STORMY -> StormyIcon(size = size)
        }
    }
}

@Composable
fun SunnyIcon(size: Int) {
    val sunRotation = remember { Animatable(0f) }
    val pulseScale = remember { Animatable(1f) }

    LaunchedEffect(Unit) {
        sunRotation.animateTo(
            targetValue = 360f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 20000, easing = FastOutSlowInEasing)
            )
        )
    }

    LaunchedEffect(Unit) {
        while (true) {
            pulseScale.animateTo(
                targetValue = 1.1f,
                animationSpec = tween(durationMillis = 1500, easing = FastOutSlowInEasing)
            )
            pulseScale.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 1500, easing = FastOutSlowInEasing)
            )
        }
    }

    Canvas(modifier = Modifier.size(size.dp)) {
        val centerX = size.toFloat() / 2
        val centerY = size.toFloat() / 2
        val sunRadius = size.toFloat() * 0.3f
        val rayLength = sunRadius * 0.4f

        // 太阳光晕
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    Color(0xFFFFF9C4).copy(alpha = 0.6f),
                    Color.Transparent
                ),
                center = Offset(centerX, centerY),
                radius = sunRadius * 2f * pulseScale.value
            ),
            radius = sunRadius * 2f * pulseScale.value,
            center = Offset(centerX, centerY)
        )

        // 太阳主体
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    Color(0xFFFFD54F),
                    Color(0xFFFFA000)
                ),
                center = Offset(centerX, centerY),
                radius = sunRadius
            ),
            radius = sunRadius,
            center = Offset(centerX, centerY)
        )

        // 太阳光芒
        rotate(sunRotation.value) {
            for (i in 0..11) {
                val angle = i * 30f * (PI / 180f).toFloat()
                val startX = centerX + cos(angle) * sunRadius
                val startY = centerY + sin(angle) * sunRadius
                val endX = centerX + cos(angle) * (sunRadius + rayLength)
                val endY = centerY + sin(angle) * (sunRadius + rayLength)

                drawLine(
                    color = Color(0xFFFFC107).copy(alpha = 0.8f),
                    start = Offset(startX, startY),
                    end = Offset(endX, endY),
                    strokeWidth = 3.dp.toPx(),
                    cap = StrokeCap.Round
                )
            }
        }
    }
}

@Composable
fun CloudyIcon(size: Int) {
    val cloudOffset = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        while (true) {
            cloudOffset.animateTo(
                targetValue = 10f,
                animationSpec = tween(durationMillis = 2000, easing = FastOutSlowInEasing)
            )
            cloudOffset.animateTo(
                targetValue = -10f,
                animationSpec = tween(durationMillis = 2000, easing = FastOutSlowInEasing)
            )
        }
    }

    Canvas(modifier = Modifier.size(size.dp)) {
        val centerX = size.toFloat() / 2 + cloudOffset.value
        val centerY = size.toFloat() / 2

        // 主云朵
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFFF5F5F5), Color(0xFFBDBDBD)),
                center = Offset(centerX - 15f, centerY),
                radius = 35f
            ),
            radius = 35f,
            center = Offset(centerX - 15f, centerY)
        )

        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFFFAFAFA), Color(0xFFE0E0E0)),
                center = Offset(centerX + 15f, centerY - 5f),
                radius = 30f
            ),
            radius = 30f,
            center = Offset(centerX + 15f, centerY - 5f)
        )

        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFFFFFFFF), Color(0xFFEEEEEE)),
                center = Offset(centerX, centerY + 10f),
                radius = 25f
            ),
            radius = 25f,
            center = Offset(centerX, centerY + 10f)
        )

        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFFF5F5F5), Color(0xFFBDBDBD)),
                center = Offset(centerX + 25f, centerY + 15f),
                radius = 20f
            ),
            radius = 20f,
            center = Offset(centerX + 25f, centerY + 15f)
        )
    }
}

@Composable
fun RainyIcon(size: Int) {
    val cloudOffset = remember { Animatable(0f) }
    val drops = remember { List(4) { Animatable(0f) } }

    LaunchedEffect(Unit) {
        while (true) {
            cloudOffset.animateTo(
                targetValue = 5f,
                animationSpec = tween(durationMillis = 1500, easing = FastOutSlowInEasing)
            )
            cloudOffset.animateTo(
                targetValue = -5f,
                animationSpec = tween(durationMillis = 1500, easing = FastOutSlowInEasing)
            )
        }
    }

    drops.forEachIndexed { index, drop ->
        LaunchedEffect(index) {
            delay(index * 200L)
            while (true) {
                drop.snapTo(0f)
                drop.animateTo(
                    targetValue = 1f,
                    animationSpec = infiniteRepeatable(
                        animation = tween(durationMillis = 800, easing = FastOutSlowInEasing),
                        repeatMode = RepeatMode.Restart
                    )
                )
            }
        }
    }

    Canvas(modifier = Modifier.size(size.dp)) {
        val centerX = size.toFloat() / 2 + cloudOffset.value
        val centerY = size.toFloat() / 2 - 10f

        // 乌云
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFF90A4AE), Color(0xFF546E7A)),
                center = Offset(centerX - 15f, centerY),
                radius = 30f
            ),
            radius = 30f,
            center = Offset(centerX - 15f, centerY)
        )

        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFFB0BEC5), Color(0xFF78909C)),
                center = Offset(centerX + 10f, centerY - 5f),
                radius = 25f
            ),
            radius = 25f,
            center = Offset(centerX + 10f, centerY - 5f)
        )

        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFFCFD8DC), Color(0xFF90A4AE)),
                center = Offset(centerX, centerY + 8f),
                radius = 22f
            ),
            radius = 22f,
            center = Offset(centerX, centerY + 8f)
        )

        // 雨滴
        val dropPositions = listOf(
            Offset(centerX - 20f, centerY + 40f),
            Offset(centerX, centerY + 35f),
            Offset(centerX + 20f, centerY + 40f),
            Offset(centerX + 35f, centerY + 45f)
        )

        drops.forEachIndexed { index, drop ->
            val pos = dropPositions[index]
            val yOffset = 30f * drop.value
            val alpha = 1f - drop.value

            // 雨滴形状
            drawPath(
                color = Color(0xFF4FC3F7).copy(alpha = alpha),
                path = androidx.compose.ui.graphics.Path().apply {
                    val baseY = pos.y + yOffset
                    moveTo(pos.x, baseY)
                    cubicTo(
                        pos.x - 5f, baseY + 10f,
                        pos.x + 5f, baseY + 10f,
                        pos.x, baseY + 15f
                    )
                    cubicTo(
                        pos.x + 5f, baseY + 10f,
                        pos.x - 5f, baseY + 10f,
                        pos.x, baseY
                    )
                }
            )
        }
    }
}

@Composable
fun SnowyIcon(size: Int) {
    val cloudOffset = remember { Animatable(0f) }
    val flakeRotation = remember { Animatable(0f) }
    val flakes = remember { List(3) { Animatable(0f) } }

    LaunchedEffect(Unit) {
        while (true) {
            cloudOffset.animateTo(
                targetValue = 5f,
                animationSpec = tween(durationMillis = 2000, easing = FastOutSlowInEasing)
            )
            cloudOffset.animateTo(
                targetValue = -5f,
                animationSpec = tween(durationMillis = 2000, easing = FastOutSlowInEasing)
            )
        }
    }

    LaunchedEffect(Unit) {
        flakeRotation.animateTo(
            targetValue = 360f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 8000, easing = FastOutSlowInEasing)
            )
        )
    }

    flakes.forEachIndexed { index, flake ->
        LaunchedEffect(index) {
            delay(index * 400L)
            while (true) {
                flake.snapTo(0f)
                flake.animateTo(
                    targetValue = 1f,
                    animationSpec = infiniteRepeatable(
                        animation = tween(durationMillis = 1200, easing = FastOutSlowInEasing),
                        repeatMode = RepeatMode.Restart
                    )
                )
            }
        }
    }

    Canvas(modifier = Modifier.size(size.dp)) {
        val centerX = size.toFloat() / 2 + cloudOffset.value
        val centerY = size.toFloat() / 2 - 10f

        // 云朵
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFFE3F2FD), Color(0xFF90CAF9)),
                center = Offset(centerX - 15f, centerY),
                radius = 30f
            ),
            radius = 30f,
            center = Offset(centerX - 15f, centerY)
        )

        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFFBBDEFB), Color(0xFF64B5F6)),
                center = Offset(centerX + 10f, centerY - 5f),
                radius = 25f
            ),
            radius = 25f,
            center = Offset(centerX + 10f, centerY - 5f)
        )

        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFFE3F2FD), Color(0xFF90CAF9)),
                center = Offset(centerX, centerY + 8f),
                radius = 22f
            ),
            radius = 22f,
            center = Offset(centerX, centerY + 8f)
        )

        // 雪花
        val flakePositions = listOf(
            Offset(centerX - 15f, centerY + 40f),
            Offset(centerX + 10f, centerY + 35f),
            Offset(centerX + 30f, centerY + 45f)
        )

        flakes.forEachIndexed { index, flake ->
            val pos = flakePositions[index]
            val yOffset = 25f * flake.value
            val alpha = 1f - flake.value * 0.5f

            rotate(flakeRotation.value + index * 30f, pivot = pos) {
                for (i in 0..5) {
                    rotate(i * 60f, pivot = pos) {
                        drawLine(
                            color = Color.White.copy(alpha = alpha),
                            start = Offset(pos.x, pos.y + yOffset),
                            end = Offset(pos.x, pos.y + yOffset + 8f),
                            strokeWidth = 2.dp.toPx(),
                            cap = StrokeCap.Round
                        )
                        drawLine(
                            color = Color.White.copy(alpha = alpha),
                            start = Offset(pos.x, pos.y + yOffset + 4f),
                            end = Offset(pos.x + 3f, pos.y + yOffset + 7f),
                            strokeWidth = 1.5.dp.toPx(),
                            cap = StrokeCap.Round
                        )
                        drawLine(
                            color = Color.White.copy(alpha = alpha),
                            start = Offset(pos.x, pos.y + yOffset + 4f),
                            end = Offset(pos.x - 3f, pos.y + yOffset + 7f),
                            strokeWidth = 1.5.dp.toPx(),
                            cap = StrokeCap.Round
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun StormyIcon(size: Int) {
    val cloudOffset = remember { Animatable(0f) }
    val flashAlpha = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        while (true) {
            cloudOffset.animateTo(
                targetValue = 3f,
                animationSpec = tween(durationMillis = 1000, easing = FastOutSlowInEasing)
            )
            cloudOffset.animateTo(
                targetValue = -3f,
                animationSpec = tween(durationMillis = 1000, easing = FastOutSlowInEasing)
            )
        }
    }

    LaunchedEffect(Unit) {
        while (true) {
            delay(2000L)
            flashAlpha.snapTo(1f)
            flashAlpha.animateTo(
                targetValue = 0f,
                animationSpec = tween(durationMillis = 100)
            )
            delay(50L)
            flashAlpha.snapTo(1f)
            flashAlpha.animateTo(
                targetValue = 0f,
                animationSpec = tween(durationMillis = 150)
            )
        }
    }

    Canvas(modifier = Modifier.size(size.dp)) {
        val centerX = size.toFloat() / 2 + cloudOffset.value
        val centerY = size.toFloat() / 2 - 5f

        // 乌云
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFF546E7A), Color(0xFF263238)),
                center = Offset(centerX - 15f, centerY),
                radius = 32f
            ),
            radius = 32f,
            center = Offset(centerX - 15f, centerY)
        )

        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFF607D8B), Color(0xFF37474F)),
                center = Offset(centerX + 10f, centerY - 5f),
                radius = 28f
            ),
            radius = 28f,
            center = Offset(centerX + 10f, centerY - 5f)
        )

        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFF546E7A), Color(0xFF263238)),
                center = Offset(centerX, centerY + 8f),
                radius = 24f
            ),
            radius = 24f,
            center = Offset(centerX, centerY + 8f)
        )

        // 闪电
        drawPath(
            color = Color(0xFFFFEB3B).copy(alpha = flashAlpha.value),
            path = androidx.compose.ui.graphics.Path().apply {
                val startX = centerX + 5f
                val startY = centerY + 20f
                moveTo(startX, startY)
                lineTo(startX - 12f, startY + 15f)
                lineTo(startX - 3f, startY + 15f)
                lineTo(startX - 15f, startY + 35f)
                lineTo(startX + 3f, startY + 18f)
                lineTo(startX - 3f, startY + 18f)
                close()
            }
        )

        // 闪电光晕
        if (flashAlpha.value > 0f) {
            drawCircle(
                color = Color(0xFFFFEB3B).copy(alpha = flashAlpha.value * 0.3f),
                radius = 50f,
                center = Offset(centerX + 5f, centerY + 25f)
            )
        }
    }
}
