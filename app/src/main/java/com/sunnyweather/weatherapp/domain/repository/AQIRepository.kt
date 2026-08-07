package com.sunnyweather.weatherapp.domain.repository

import com.sunnyweather.weatherapp.domain.model.AQIData
import com.sunnyweather.weatherapp.domain.model.AQIHoursData

interface AQIRepository {
    suspend fun getCurrentAQI(
        latitude: Number,
        longitude: Number
    ): Result<AQIData>
    suspend fun getHoursAQI(
        latitude: Number,
        longitude: Number
    ): Result<AQIHoursData>
}