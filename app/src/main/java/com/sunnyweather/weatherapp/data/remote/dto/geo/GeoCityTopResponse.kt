package com.sunnyweather.weatherapp.data.remote.dto.geo

import com.sunnyweather.weatherapp.domain.model.LocationInfo

data class GeoCityTopResponse(
    val code: String,
    val topCityList: List<LocationInfo>? = null,
)
