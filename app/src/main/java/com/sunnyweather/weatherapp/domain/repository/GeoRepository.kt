package com.sunnyweather.weatherapp.domain.repository

import com.sunnyweather.weatherapp.domain.model.LocationInfo

/**
 * Geo数据仓库接口
 */
interface GeoRepository {
    suspend fun getCityLookup(
        lon: Double,
        lat: Double,
        adm: String? = null,
        range: String? = null,
        number: Int? = 10,
        lang: String? = null
    ): Result<LocationInfo>
    suspend fun getCityTop(
        range: String? = null,
        number: Int? = 10,
        lang: String? = null
    ): Result<List<LocationInfo>>
    suspend fun getPOILookup(
        location: String,
        type: String,
        city: String? = null,
        number: Int? = 10,
        lang: String? = null
    ): Result<List<LocationInfo>>
    suspend fun getPOIRange(
        location: String,
        type: String,
        radius: Number? = 5,
        number: Int? = 10,
        lang: String? = null
    ): Result<List<LocationInfo>>
}