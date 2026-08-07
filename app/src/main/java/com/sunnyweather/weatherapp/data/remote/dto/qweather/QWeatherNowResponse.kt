package com.sunnyweather.weatherapp.data.remote.dto.qweather

import com.google.gson.annotations.SerializedName

/** 和风天气 v7/weather/now 响应 */
data class QWeatherNowResponse(
    val code: String,
    val updateTime: String? = null,
    val now: NowItem? = null
)

data class NowItem(
    val temp: String? = null,
    @SerializedName("feelsLike") val feelsLike: String? = null,
    val text: String? = null,
    val icon: String? = null,
    val humidity: String? = null,
    val windDir: String? = null,
    val windScale: String? = null
)
