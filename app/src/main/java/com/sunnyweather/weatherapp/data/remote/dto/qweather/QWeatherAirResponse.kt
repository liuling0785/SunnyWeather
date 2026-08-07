package com.sunnyweather.weatherapp.data.remote.dto.qweather

/** 和风天气 v7/air/now 响应 */
data class QWeatherAirResponse(
    val code: String,
    val updateTime: String? = null,
    val now: AirNowItem? = null
)

data class AirNowItem(
    val aqi: String? = null,
    val category: String? = null,
    val pm2p5: String? = null,
    val pm10: String? = null,
    val no2: String? = null,
    val so2: String? = null,
    val co: String? = null,
    val o3: String? = null
)
