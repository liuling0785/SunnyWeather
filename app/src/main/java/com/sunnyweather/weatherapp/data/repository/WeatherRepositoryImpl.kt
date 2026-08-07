package com.sunnyweather.weatherapp.data.repository

import com.sunnyweather.weatherapp.core.network.ApiConfig
import com.sunnyweather.weatherapp.core.network.RetrofitClient
import com.sunnyweather.weatherapp.data.mapper.WeatherMapper
import com.sunnyweather.weatherapp.data.remote.WeatherApiService
import com.sunnyweather.weatherapp.domain.model.AqiInfo
import com.sunnyweather.weatherapp.domain.model.CurrentWeather
import com.sunnyweather.weatherapp.domain.model.DailyForecast
import com.sunnyweather.weatherapp.domain.model.HourlyForecast
import com.sunnyweather.weatherapp.domain.repository.WeatherRepository

/**
 * 天气数据仓库实现
 *
 * ★ 当 ApiConfig 中的 API Key 未配置时，自动使用 Mock 数据
 * 填入正确的 API Key 后自动切换为真实 API 数据
 */
class WeatherRepositoryImpl : WeatherRepository {
    companion object {
        const val RESPONSE_SUCCESS : String = "200"
    }

    private val apiService: WeatherApiService by lazy {
        RetrofitClient.create(ApiConfig.QWEATHER_BASE_URL)
    }
    private val useMockData: Boolean get() = !ApiConfig.isApiKeyConfigured

    override suspend fun getCurrentWeather(location: String): Result<CurrentWeather> {
        return if (useMockData) {
            Result.success(MockData.currentWeather)
        } else {
            try {
                val response = apiService.getCurrentWeather(location, ApiConfig.QWEATHER_API_KEY)
                if (response.code == RESPONSE_SUCCESS && response.now != null) {
                    Result.success(WeatherMapper.toCurrentWeather(response.now))
                } else {
                    Result.failure(Exception("获取天气失败: code=${response.code}"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    override suspend fun getHourlyForecast(location: String): Result<List<HourlyForecast>> {
        return if (useMockData) {
            Result.success(MockData.hourlyList)
        } else {
            try {
                val response = apiService.getHourlyForecast(location, ApiConfig.QWEATHER_API_KEY)
                if (response.code == RESPONSE_SUCCESS && response.hourly != null) {
                    Result.success(WeatherMapper.toHourlyList(response.hourly))
                } else {
                    Result.failure(Exception("获取逐时预报失败: code=${response.code}"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    override suspend fun getDailyForecast(location: String): Result<List<DailyForecast>> {
        return if (useMockData) {
            Result.success(MockData.dailyList)
        } else {
            try {
                val response = apiService.getDailyForecast(location, ApiConfig.QWEATHER_API_KEY)
                if (response.code == RESPONSE_SUCCESS && response.daily != null) {
                    Result.success(WeatherMapper.toDailyList(response.daily))
                } else {
                    Result.failure(Exception("获取逐日预报失败: code=${response.code}"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    override suspend fun getAirQuality(location: String): Result<AqiInfo> {
        return if (useMockData) {
            Result.success(MockData.aqiInfo)
        } else {
            try {
                val response = apiService.getAirQuality(location, ApiConfig.QWEATHER_API_KEY)
                if (response.code == RESPONSE_SUCCESS && response.now != null) {
                    Result.success(WeatherMapper.toAqiInfo(response.now))
                } else {
                    Result.failure(Exception("获取空气指数失败: code=${response.code}"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
}

/**
 * ★ Mock 数据 — 当 API Key 未配置时用于预览 UI
 * 填入正确的 API Key 后，此数据不再使用
 */
private object MockData {
    val currentWeather = CurrentWeather(
        temp = "28",
        feelsLike = "30",
        text = "晴",
        icon = "100",
        tempMin = "22",
        tempMax = "31",
        humidity = "65",
        windDir = "东南风",
        windScale = "2"
    )

    val hourlyList: List<HourlyForecast> = listOf(
        HourlyForecast("14:00", "29", "100", "晴"),
        HourlyForecast("15:00", "30", "100", "晴"),
        HourlyForecast("16:00", "30", "100", "晴"),
        HourlyForecast("17:00", "29", "101", "多云"),
        HourlyForecast("18:00", "28", "101", "多云"),
        HourlyForecast("19:00", "27", "101", "多云"),
        HourlyForecast("20:00", "26", "150", "晴"),
        HourlyForecast("21:00", "25", "150", "晴"),
        HourlyForecast("22:00", "24", "150", "晴"),
        HourlyForecast("23:00", "23", "150", "晴"),
        HourlyForecast("00:00", "22", "151", "多云"),
        HourlyForecast("01:00", "21", "151", "多云")
    )

    val dailyList: List<DailyForecast> = listOf(
        DailyForecast("08-04", "31", "22", "100", "晴", "05:48", "18:56"),
        DailyForecast("08-05", "30", "23", "101", "多云", "05:49", "18:55"),
        DailyForecast("08-06", "29", "24", "305", "小雨", "05:50", "18:54"),
        DailyForecast("08-07", "33", "25", "100", "晴", "05:51", "18:53"),
        DailyForecast("08-08", "32", "24", "101", "多云", "05:52", "18:52"),
        DailyForecast("08-09", "28", "21", "306", "中雨", "05:53", "18:51"),
        DailyForecast("08-10", "27", "20", "104", "阴", "05:54", "18:50")
    )

    val aqiInfo = AqiInfo(
        aqi = 52,
        category = "良",
        pm25 = 22.0f,
        pm10 = 46.0f,
        no2 = 18.0f,
        so2 = 6.0f,
        co = 0.5f,
        o3 = 92.0f
    )
}
