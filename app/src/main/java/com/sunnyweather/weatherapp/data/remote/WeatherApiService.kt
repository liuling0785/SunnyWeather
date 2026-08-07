package com.sunnyweather.weatherapp.data.remote

import com.sunnyweather.weatherapp.data.remote.dto.qweather.QWeatherAirResponse
import com.sunnyweather.weatherapp.data.remote.dto.qweather.QWeatherDailyResponse
import com.sunnyweather.weatherapp.data.remote.dto.qweather.QWeatherHourlyResponse
import com.sunnyweather.weatherapp.data.remote.dto.qweather.QWeatherNowResponse
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * 和风天气 API 接口 (Retrofit)
 *
 * ★ 使用说明:
 * 1. 在 core/network/ApiConfig.kt 中填入你的 API Key
 * 2. API Key 正确配置后，WeatherRepositoryImpl 会自动使用真实数据
 * 3. 如果未配置，将使用 Mock 数据方便预览 UI
 */
interface WeatherApiService {

    /** 实时天气 */
    @GET("v7/weather/now")
    suspend fun getCurrentWeather(
        @Query("location") location: String,
        @Query("key") key: String
    ): QWeatherNowResponse

    /** 逐小时预报 (24小时) */
    @GET("v7/weather/24h")
    suspend fun getHourlyForecast(
        @Query("location") location: String,
        @Query("key") key: String
    ): QWeatherHourlyResponse

    /** 逐日预报 (7天) */
    @GET("v7/weather/7d")
    suspend fun getDailyForecast(
        @Query("location") location: String,
        @Query("key") key: String
    ): QWeatherDailyResponse

    /** 实时空气质量 */
    @GET("v7/air/now")
    suspend fun getAirQuality(
        @Query("location") location: String,
        @Query("key") key: String
    ): QWeatherAirResponse
}
