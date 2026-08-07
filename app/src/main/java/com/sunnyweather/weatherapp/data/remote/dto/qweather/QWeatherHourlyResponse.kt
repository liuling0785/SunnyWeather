package com.sunnyweather.weatherapp.data.remote.dto.qweather

/** 和风天气 v7/weather/24h 响应 */
data class QWeatherHourlyResponse(
    val code: String,
    val updateTime: String? = null,
    val hourly: List<HourlyItem>? = null
)

data class HourlyItem(
    val fxTime: String? = null,
    val temp: String? = null,
    val icon: String? = null,
    val text: String? = null
)
