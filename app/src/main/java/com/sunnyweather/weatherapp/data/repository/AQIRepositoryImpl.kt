package com.sunnyweather.weatherapp.data.repository

import com.sunnyweather.weatherapp.core.network.ApiConfig
import com.sunnyweather.weatherapp.core.network.RetrofitClient
import com.sunnyweather.weatherapp.data.remote.AQIApiService
import com.sunnyweather.weatherapp.domain.model.AQIData
import com.sunnyweather.weatherapp.domain.model.AQIHoursData
import com.sunnyweather.weatherapp.domain.repository.AQIRepository

class AQIRepositoryImpl : AQIRepository {
    private val apiService: AQIApiService by lazy {
        RetrofitClient.create(ApiConfig.QWEATHER_BASE_URL)
    }

    override suspend fun getCurrentAQI(
        latitude: Number,
        longitude: Number
    ): Result<AQIData> {
        return try {
            val response = apiService.getCurrentAQI(
                latitude,
                longitude,
                ApiConfig.QWEATHER_API_KEY
            )
            if (response.indexes.isNotEmpty() ||
                response.pollutants?.isNotEmpty() == true ||
                response.stations?.isNotEmpty() == true
            ) {
                Result.success(response)
            } else {
                Result.failure(Exception("获取失败"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getHoursAQI(
        latitude: Number,
        longitude: Number
    ): Result<AQIHoursData> {
        return try {
            val response = apiService.getHoursAQI(
                latitude,
                longitude,
                ApiConfig.QWEATHER_API_KEY
            )
            if (response.hours.isNotEmpty()) {
                Result.success(response)
            } else {
                Result.failure(Exception("获取失败"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}