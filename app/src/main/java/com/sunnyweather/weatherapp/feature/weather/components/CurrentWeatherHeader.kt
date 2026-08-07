package com.sunnyweather.weatherapp.feature.weather.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunnyweather.weatherapp.domain.model.CurrentWeather
import com.sunnyweather.weatherapp.domain.model.DailyForecast

/**
 * 当前天气头部 — 占据屏幕上半部分
 * 显示：城市名、大号温度、天气描述、最高/最低温度
 */
@Composable
fun CurrentWeatherHeader(
    cityName: String,
    currentWeather: CurrentWeather?,
    todayTemp: DailyForecast?,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(340.dp)
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF4A90D9),
                        Color(0xFF7EC8E3),
                        Color(0xFFB3E0F2)
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 60.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // 城市名
            Text(
                text = cityName,
                style = MaterialTheme.typography.titleLarge,
                color = Color.White.copy(alpha = 0.9f),
                fontSize = 20.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            // 大号温度
            Text(
                text = currentWeather?.temp?.let { "${it}°" } ?: "--°",
                fontSize = 72.sp,
                fontWeight = FontWeight.Light,
                color = Color.White,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            // 天气描述
            Text(
                text = currentWeather?.text ?: "加载中...",
                style = MaterialTheme.typography.titleMedium,
                color = Color.White.copy(alpha = 0.9f),
                fontSize = 18.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            // 最高 / 最低温度
            Text(
                text = buildString {
                    todayTemp?.tempMax?.let { append("最高 ${it}°") }
                    if (todayTemp?.tempMax != null && todayTemp?.tempMin != null) {
                        append("  ·  ")
                    }
                    todayTemp?.tempMin?.let { append("最低 ${it}°") }
                },
                style = MaterialTheme.typography.bodyLarge,
                color = Color.White.copy(alpha = 0.85f),
                fontSize = 16.sp
            )
        }
    }
}
