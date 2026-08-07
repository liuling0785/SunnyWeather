package com.sunnyweather.weatherapp.feature.weather.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunnyweather.weatherapp.domain.model.DailyForecast

/**
 * 多日天气预报卡片 — 纵向列表
 *
 * 每行: 日期 | 天气图标 | 温度范围
 */
@Composable
fun DailyForecastCard(
    dailyList: List<DailyForecast>,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "七日预报",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(12.dp))

            dailyList.forEachIndexed { index, forecast ->
                DailyRow(forecast = forecast)
                if (index < dailyList.lastIndex) {
                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 4.dp),
                        color = Color.Black.copy(alpha = 0.06f)
                    )
                }
            }
        }
    }
}

@Composable
private fun DailyRow(forecast: DailyForecast) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // 日期
        Text(
            text = forecast.date.takeLast(5),
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.width(56.dp)
        )

        Spacer(modifier = Modifier.width(8.dp))

        // 天气图标
        Text(
            text = dailyIconText(forecast.iconDay),
            fontSize = 24.sp,
            modifier = Modifier.width(32.dp)
        )

        Spacer(modifier = Modifier.width(8.dp))

        // 天气描述
        Text(
            text = forecast.textDay,
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray,
            modifier = Modifier.weight(1f)
        )

        Spacer(modifier = Modifier.width(8.dp))

        // 温度条 + 范围
        Column(
            horizontalAlignment = Alignment.End
        ) {
            // 温度文字
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "${forecast.tempMin}°",
                    fontSize = 14.sp,
                    color = Color(0xFF90CAF9)
                )
                Text(
                    text = "${forecast.tempMax}°",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFFEF5350)
                )
            }
        }
    }
}

private fun dailyIconText(iconCode: String): String = when (iconCode) {
    "100" -> "☀️"
    "101" -> "⛅"
    "102" -> "☁️"
    "103" -> "☁️"
    "104" -> "☁️"
    "305" -> "🌧️"
    "306" -> "🌧️"
    "307" -> "⛈️"
    "400" -> "❄️"
    "500" -> "🌫️"
    else -> "🌤️"
}
