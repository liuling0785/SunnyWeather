package com.sunnyweather.weatherapp.data.remote.dto.aqi

import com.sunnyweather.weatherapp.domain.model.Indexes
import com.sunnyweather.weatherapp.domain.model.Pollutants
import com.sunnyweather.weatherapp.domain.model.Stations

data class AQIResponse(
    val metadata: MetaData,
    val indexes: List<Indexes>,
    val pollutants: List<Pollutants>,
    val stations: List<Stations>
)

data class MetaData(
    val tag: String,
    val attributions: List<String>
)