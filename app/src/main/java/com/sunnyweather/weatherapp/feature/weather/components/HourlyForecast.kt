package com.sunnyweather.weatherapp.feature.weather.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunnyweather.weatherapp.domain.model.HourlyForecast

/**
 * 逐小时天气预报卡片 — 横向滚动 LazyRow
 *
 * 每个 item: 时间 / 天气图标(用文字替代) / 温度
 */
@Composable
fun HourlyForecastCard(
    hourlyList: List<HourlyForecast>,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "逐时预报",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(12.dp))

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                itemsIndexed(hourlyList, key = { index, _ -> "hourly_$index" }) { _, forecast ->
                    HourlyItem(forecast = forecast)
                }
            }
        }
    }
}

@Composable
private fun HourlyItem(forecast: HourlyForecast) {
    Column(
        modifier = Modifier
            .width(64.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(
                if (forecast.text.contains("雨")) Color(0xFFE3F2FD)
                else Color(0xFFF5F5F5)
            )
            .padding(vertical = 12.dp, horizontal = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 时间
        Text(
            text = forecast.hour,
            fontSize = 13.sp,
            color = Color.Gray,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        // 天气图标 — 用文字 Emoji 替代网络图片
        Text(
            text = weatherIconText(forecast.icon),
            fontSize = 22.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        // 温度
        Text(
            text = "${forecast.temp}°",
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            textAlign = TextAlign.Center
        )
    }
}

/**
 * 根据和风天气图标代码返回 Emoji 图标
 */
private fun weatherIconText(iconCode: String): String = when (iconCode) {
    "100" -> "☀️"   // 晴
    "101" -> "⛅"   // 多云
    "102" -> "☁️"   // 少云
    "103" -> "☁️"   // 晴间多云
    "104" -> "☁️"   // 阴
    "150" -> "🌙"   // 晴(夜)
    "151" -> "☁️"   // 多云(夜)
    "300" -> "🌦️"   // 阵雨
    "301" -> "🌧️"   // 强阵雨
    "305" -> "🌧️"   // 小雨
    "306" -> "🌧️"   // 中雨
    "307" -> "🌧️"   // 大雨
    "400" -> "❄️"   // 小雪
    "500" -> "🌫️"   // 雾
    else -> "🌤️"    // 默认
}
