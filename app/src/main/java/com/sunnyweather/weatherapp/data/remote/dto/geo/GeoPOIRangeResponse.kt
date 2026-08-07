package com.sunnyweather.weatherapp.data.remote.dto.geo

import com.sunnyweather.weatherapp.domain.model.LocationInfo

data class GeoPOIRangeResponse(
    val code: String,
    val poi: List<LocationInfo>? = null
)
