package com.sunnyweather.weatherapp.data.remote.dto.qweather

/** 和风天气 v7/weather/7d 响应 */
data class QWeatherDailyResponse(
    val code: String,
    val updateTime: String? = null,
    val daily: List<DailyItem>? = null
)

data class DailyItem(
    val fxDate: String? = null,
    val tempMax: String? = null,
    val tempMin: String? = null,
    val iconDay: String? = null,
    val textDay: String? = null,
    val sunrise: String? = null,
    val sunset: String? = null
)
