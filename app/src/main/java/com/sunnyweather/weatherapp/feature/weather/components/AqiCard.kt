package com.sunnyweather.weatherapp.feature.weather.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunnyweather.weatherapp.domain.model.AQIData
import com.sunnyweather.weatherapp.domain.model.ColorObject

/**
 * AQI 空气质量卡片
 *
 * 和风天气 AQI 等级对应:
 * 1 — 优 (0-50)
 * 2 — 良 (51-100)
 * 3 — 轻度污染 (101-150)
 * 4 — 中度污染 (151-200)
 * 5 — 重度污染 (201-300)
 * 6 — 严重污染 (>300)
 */
@Composable
fun AqiCard(
    aqi: AQIData?,
    modifier: Modifier = Modifier
) {
    val aqiColor = aqiColor(aqi?.indexes?.first()?.color, (aqi?.indexes?.first()?.aqi?.toInt() ?: 0))

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // 标题
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "空气质量",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.width(8.dp))
                // AQI 等级标签
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(aqiColor.copy(alpha = 0.2f))
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = aqi?.indexes?.first()?.category ?: "--",
                        color = aqiColor,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // AQI 大数字 + 污染物指标
            Row(
                verticalAlignment = Alignment.Bottom
            ) {
                // AQI 数值
                Text(
                    text = "${aqi?.indexes?.first()?.aqi ?: "--"}",
                    fontSize = 48.sp,
                    fontWeight = FontWeight.Bold,
                    color = aqiColor
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "AQI",
                    fontSize = 14.sp,
                    color = aqiColor.copy(alpha = 0.7f),
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 主要污染物指标 — 根据 API 返回的 pollutants 列表动态渲染，可左右滑动
            val pollutants = aqi?.pollutants
            if (pollutants.isNullOrEmpty()) {
                Text(
                    text = "--",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
            } else {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    itemsIndexed(
                        items = pollutants,
                        key = { index: Int, _ -> "pollutant_$index" }
                    ) { _, pollutant ->
                        val value = pollutant.concentration?.value?.toString() ?: "--"
                        PollutantItem(label = pollutant.name, value = value)
                    }
                }
            }
        }
    }
}

@Composable
private fun PollutantItem(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = label,
            fontSize = 11.sp,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
        )
    }
}

/**
 * 根据 AQI 数值返回对应颜色
 */
private fun aqiColor(color: ColorObject?, aqi: Int): Color = if (color != null) {
    Color(
        red = color.red.toFloat() / 255f,
        green = color.green.toFloat() / 255f,
        blue = color.blue.toFloat() / 255f,
        alpha = color.alpha.toFloat()
    )
} else {
    when {
        aqi <= 0 -> Color.Gray
        aqi <= 50 -> Color(0xFF4CAF50)    // 优 — 绿色
        aqi <= 100 -> Color(0xFFFFC107)    // 良 — 黄色
        aqi <= 150 -> Color(0xFFFF9800)   // 轻度污染 — 橙色
        aqi <= 200 -> Color(0xFFF44336)   // 中度污染 — 红色
        aqi <= 300 -> Color(0xFF9C27B0)   // 重度污染 — 紫色
        else -> Color(0xFF880E4F)          // 严重污染 — 深红
    }
}
