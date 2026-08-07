package com.sunnyweather.weatherapp.data.repository

import com.sunnyweather.weatherapp.core.network.ApiConfig
import com.sunnyweather.weatherapp.core.network.RetrofitClient
import com.sunnyweather.weatherapp.data.remote.GeoApiService
import com.sunnyweather.weatherapp.domain.model.LocationInfo
import com.sunnyweather.weatherapp.domain.repository.GeoRepository

/**
 *  Geo位置仓库实现
 */
class GeoRepositoryImpl : GeoRepository {
    companion object {
        const val RESPONSE_SUCCESS : String = "200"
    }

    private val apiService: GeoApiService by lazy {
        RetrofitClient.create(ApiConfig.QWEATHER_BASE_URL)
    }

    override suspend fun getCityLookup(
        lon: Double,
        lat: Double,
        adm: String?,
        range: String?,
        number: Int?,
        lang: String?
    ): Result<LocationInfo> {
        return try {
            val locationStr = "$lon,$lat"
            val response = apiService.getCityLookup(
                locationStr,
                adm,
                range,
                number,
                lang,
                ApiConfig.QWEATHER_API_KEY
            )
            if (response.code == RESPONSE_SUCCESS && !response.location.isNullOrEmpty()) {
                Result.success(response.location.first())
            } else {
                Result.failure(Exception("获取失败：code=${response.code}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getCityTop(
        range: String?,
        number: Int?,
        lang: String?
    ): Result<List<LocationInfo>> {
        return try {
            val response = apiService.getCityTop(
                range,
                number,
                lang,
                ApiConfig.QWEATHER_API_KEY
            )
            if (response.code == RESPONSE_SUCCESS && response.topCityList != null) {
                Result.success(response.topCityList)
            } else {
                Result.failure(Exception("获取失败: code=${response.code}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getPOILookup(
        location: String,
        type: String,
        city: String?,
        number: Int?,
        lang: String?
    ): Result<List<LocationInfo>> {
        return try {
            val response = apiService.getPOILookup(
                location,
                type,
                city,
                number,
                lang,
                ApiConfig.QWEATHER_API_KEY
            )
            if (response.code == RESPONSE_SUCCESS && response.poi != null) {
                Result.success(response.poi)
            } else {
                Result.failure(Exception("获取失败: code=${response.code}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getPOIRange(
        location: String,
        type: String,
        radius: Number?,
        number: Int?,
        lang: String?
    ): Result<List<LocationInfo>> {
        return try {
            val response = apiService.getPOIRange(
                location,
                type,
                radius,
                number,
                lang,
                ApiConfig.QWEATHER_API_KEY
            )
            if (response.code == RESPONSE_SUCCESS && response.poi != null) {
                Result.success(response.poi)
            } else {
                Result.failure(Exception("获取失败: code=${response.code}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}