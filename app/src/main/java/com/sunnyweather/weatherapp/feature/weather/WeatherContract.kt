package com.sunnyweather.weatherapp.feature.weather

import com.sunnyweather.weatherapp.domain.model.AQIData
import com.sunnyweather.weatherapp.domain.model.CurrentWeather
import com.sunnyweather.weatherapp.domain.model.DailyForecast
import com.sunnyweather.weatherapp.domain.model.HourlyForecast
import com.sunnyweather.weatherapp.domain.model.LocationInfo

/**
 * MVI Contract: 定义 Weather 页面的 State、Intent、Effect
 *
 * MVI 单向数据流:
 *   UI → Intent → ViewModel.processIntent() → State/Effect → UI
 */
object WeatherContract {

    /**
     * UI 状态 — 页面所有展示数据汇聚于此
     */
    data class WeatherState(
        val isLoading: Boolean = true,
        val cityName: String = "",
        val location: LocationInfo? = null,
        val currentWeather: CurrentWeather? = null,
        val hourlyList: List<HourlyForecast> = emptyList(),
        val dailyList: List<DailyForecast> = emptyList(),
        val aqi: AQIData? = null,
        val error: String? = null
    )

    /**
     * Intent — 用户发出的动作/事件
     */
    sealed interface WeatherIntent {
        /** 加载天气 (定位+获取所有数据) */
        data object LoadWeather : WeatherIntent
        /** 下拉刷新 */
        data object Refresh : WeatherIntent
    }

    /**
     * Effect — 一次性副作用(不持续留在 State 中)
     */
    sealed interface WeatherEffect {
        data class ShowSnackbar(val message: String) : WeatherEffect
    }
}
