package com.sunnyweather.weatherapp.domain.repository

import com.sunnyweather.weatherapp.domain.model.AqiInfo
import com.sunnyweather.weatherapp.domain.model.CurrentWeather
import com.sunnyweather.weatherapp.domain.model.DailyForecast
import com.sunnyweather.weatherapp.domain.model.HourlyForecast

/**
 * 天气数据仓库接口
 */
interface WeatherRepository {
    suspend fun getCurrentWeather(location: String): Result<CurrentWeather>
    suspend fun getHourlyForecast(location: String): Result<List<HourlyForecast>>
    suspend fun getDailyForecast(location: String): Result<List<DailyForecast>>
    suspend fun getAirQuality(location: String): Result<AqiInfo>
}
