package com.sunnyweather.weatherapp.data.remote.dto.qweather

/** 和风天气 v2/city/lookup 城市查询响应 */
data class QWeatherCityResponse(
    val code: String,
    val location: List<CityLocationItem>? = null
)

data class CityLocationItem(
    val id: String? = null,
    val name: String? = null,
    val adm1: String? = null,
    val adm2: String? = null,
    val lat: String? = null,
    val lon: String? = null
)
