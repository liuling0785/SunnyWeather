package com.sunnyweather.weatherapp.feature.weather

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sunnyweather.weatherapp.R
import com.sunnyweather.weatherapp.feature.weather.components.AqiCard
import com.sunnyweather.weatherapp.feature.weather.components.CurrentWeatherHeader
import com.sunnyweather.weatherapp.feature.weather.components.DailyForecastCard
import com.sunnyweather.weatherapp.feature.weather.components.HourlyForecastCard
import com.sunnyweather.weatherapp.feature.weather.state.rememberScrollConnection

/**
 * 天气主页 Screen
 *
 * 布局结构:
 * ┌─────────────────────┐
 * │  TopAppBar (吸顶)    │  ← 滚动后显示城市+温度; 未滚动时透明
 * ├─────────────────────┤
 * │                     │
 * │  LazyColumn:        │
 * │  ┌───────────────┐  │
 * │  │ 温度大卡片      │  │  ← 340dp 头部
 * │  ├───────────────┤  │
 * │  │ AQI 卡片       │  │
 * │  ├───────────────┤  │
 * │  │ 逐时预报(LazyRow)│  │
 * │  ├───────────────┤  │
 * │  │ 七日预报       │  │
 * │  └───────────────┘  │
 * └─────────────────────┘
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherScreen(
    state: WeatherContract.WeatherState,
    onIntent: (WeatherContract.WeatherIntent) -> Unit
) {
    val scrollConnection = rememberScrollConnection(headerHeightPx = 340f)

    Box(modifier = Modifier.fillMaxSize()) {
        // 背景渐变色
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF4A90D9),
                            Color(0xFF7EC8E3),
                            Color(0xFFF5F7FA),
                            Color(0xFFF5F7FA)
                        ),
                        startY = 0f,
                        endY = 800f
                    )
                )
        )

        // 主内容区域
        Column(modifier = Modifier.fillMaxSize()) {
            // TopAppBar — 滚动后吸顶显示城市+温度
            TopAppBar(
                title = {
                    // 收起后显示 mini 信息，展开时不显示
                    if (scrollConnection.isCollapsed && state.currentWeather != null) {
                        Column {
                            Text(
                                text = state.cityName.ifEmpty {
                                    stringResource(R.string.empty)
                                },
                                fontSize = 14.sp,
                                color = Color.White
                            )
                            Text(
                                text = "${state.currentWeather.temp}°  ${state.currentWeather.text}",
                                fontSize = 12.sp,
                                color = Color.White.copy(alpha = 0.8f)
                            )
                        }
                    }
                },
                actions = {
                    TextButton(onClick = { /* TODO: 搜索城市 */ }) {
                        Text(
                            text = "+",
                            color = Color.White,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = if (scrollConnection.isCollapsed)
                        Color(0xFF4A90D9)
                    else
                        Color.Transparent,
                    titleContentColor = Color.White
                ),
                modifier = Modifier.statusBarsPadding()
            )

            // 加载中指示器
            if (state.isLoading) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = 200.dp),
                    contentAlignment = Alignment.TopCenter
                ) {
                    CircularProgressIndicator(color = Color.White)
                }
                return@Column
            }

            // 错误状态
            if (state.error != null && state.currentWeather == null) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = state.error,
                        color = Color.White,
                        fontSize = 16.sp
                    )
                }
                return@Column
            }

            // LazyColumn — 所有卡片; 嵌套滚动侦听
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .nestedScroll(scrollConnection),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
            ) {
                // ★ 第1项: 当前天气大头部 (340dp)
                item(key = "weather_header") {
                    CurrentWeatherHeader(
                        cityName = state.cityName.ifEmpty {
                            stringResource(R.string.empty)
                        },
                        currentWeather = state.currentWeather,
                        todayTemp = state.dailyList.first()
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                }

                // ★ 第2项: AQI 空气质量卡片
                item(key = "aqi_card") {
                    AqiCard(aqi = state.aqi)
                    Spacer(modifier = Modifier.height(12.dp))
                }

                // ★ 第3项: 逐小时天气预报 (内含横向 LazyRow)
                item(key = "hourly_card") {
                    HourlyForecastCard(hourlyList = state.hourlyList)
                    Spacer(modifier = Modifier.height(12.dp))
                }

                // ★ 第4项: 多日天气预报
                item(key = "daily_card") {
                    DailyForecastCard(dailyList = state.dailyList)
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}
