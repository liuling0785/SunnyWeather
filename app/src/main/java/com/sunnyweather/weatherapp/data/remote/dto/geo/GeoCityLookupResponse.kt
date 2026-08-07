package com.sunnyweather.weatherapp.data.remote.dto.geo

import com.sunnyweather.weatherapp.domain.model.LocationInfo

data class GeoCityLookupResponse (
    val code: String,
    val location: List<LocationInfo>? = null  // API 返回的是数组 [{...}, {...}]
)