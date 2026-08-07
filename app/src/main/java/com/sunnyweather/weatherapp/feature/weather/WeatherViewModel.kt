package com.sunnyweather.weatherapp.feature.weather

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.sunnyweather.weatherapp.core.util.LocationHelper
import com.sunnyweather.weatherapp.data.repository.AQIRepositoryImpl
import com.sunnyweather.weatherapp.data.repository.GeoRepositoryImpl
import com.sunnyweather.weatherapp.data.repository.WeatherRepositoryImpl
import com.sunnyweather.weatherapp.domain.model.AQIData
import com.sunnyweather.weatherapp.domain.model.CurrentWeather
import com.sunnyweather.weatherapp.domain.model.DailyForecast
import com.sunnyweather.weatherapp.domain.model.HourlyForecast
import com.sunnyweather.weatherapp.domain.model.LocationInfo
import kotlinx.coroutines.async
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * 天气主页 ViewModel
 *
 * 职责:
 * 1. 处理 UI 发送的 Intent
 * 2. 通过 Repository 获取数据
 * 3. 更新 State 暴露给 UI
 * 4. 通过 Effect Channel 发送一次性副作用
 */
class WeatherViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = WeatherRepositoryImpl()
    private val geoRepository = GeoRepositoryImpl()
    private val aqiRepository = AQIRepositoryImpl()
    private val locationHelper = LocationHelper(application)

    private val _state = MutableStateFlow(WeatherContract.WeatherState())
    val state: StateFlow<WeatherContract.WeatherState> = _state.asStateFlow()

    private val _effect = Channel<WeatherContract.WeatherEffect>(Channel.BUFFERED)
    val effect = _effect.receiveAsFlow()

    fun processIntent(intent: WeatherContract.WeatherIntent) {
        Log.d(TAG, "收到 Intent: ${intent::class.simpleName}")
        when (intent) {
            is WeatherContract.WeatherIntent.LoadWeather -> loadWeather()
            is WeatherContract.WeatherIntent.Refresh -> loadWeather()
        }
    }

    private fun loadWeather() {
        viewModelScope.launch {
            try {
                _state.update { it.copy(isLoading = true, error = null) }

                // 1. 获取定位 (缓存优先 → 实时定位降级)
                val geoPoint = locationHelper.getLocation()
                if (geoPoint == null) {
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = "无法获取位置，请确保已授予定位权限，或在模拟器中手动设置GPS坐标",
                            cityName = "定位失败"
                        )
                    }
                    return@launch
                }

                // 2. 并发请求所有天气数据
                val locationStr = geoPoint.toLocationString()          // → "lon,lat" (weather API 用)
                val currentDeferred = async { repository.getCurrentWeather(locationStr) }
                val hourlyDeferred = async { repository.getHourlyForecast(locationStr) }
                val dailyDeferred = async { repository.getDailyForecast(locationStr) }
                val aqiDeferred = async { aqiRepository.getCurrentAQI(geoPoint.lat, geoPoint.lon) }
                val geoLocationDeferred = async { geoRepository.getCityLookup(geoPoint.lon, geoPoint.lat) }

                val currentResult: Result<CurrentWeather> = currentDeferred.await()
                val hourlyResult: Result<List<HourlyForecast>> = hourlyDeferred.await()
                val dailyResult: Result<List<DailyForecast>> = dailyDeferred.await()
                val aqiResult: Result<AQIData> = aqiDeferred.await()
                val geoResult: Result<LocationInfo> = geoLocationDeferred.await()

                Log.d(TAG, "天气结果: current=${currentResult.isSuccess}, hourly=${hourlyResult.isSuccess}, daily=${dailyResult.isSuccess}, aqi=${aqiResult.isSuccess}")

                // 收集错误
                val errors = mutableListOf<String>()
                if (currentResult.isFailure) errors.add("天气: 获取失败")
                if (hourlyResult.isFailure) errors.add("逐时: 获取失败")
                if (dailyResult.isFailure) errors.add("逐日: 获取失败")
                if (aqiResult.isFailure) errors.add("空气: 获取失败")
                if (geoResult.isFailure) errors.add("地理位置反推: 获取失败")

                val cityName: String = if (geoResult.isSuccess && geoResult.getOrNull() != null) {
                    val data = geoResult.getOrNull()
                    listOfNotNull(
                        data?.adm1,
                        data?.adm2,
                        "市",
                        data?.name,
                        "区"
                    ).joinToString("")
                } else {
                    ""
                }

                _state.update { state ->
                    state.copy(
                        isLoading = false,
                        cityName = cityName,
                        location = geoResult.getOrNull(),
                        currentWeather = currentResult.getOrNull(),
                        hourlyList = hourlyResult.getOrDefault(emptyList()),
                        dailyList = dailyResult.getOrDefault(emptyList()),
                        aqi = aqiResult.getOrNull(),
                        error = errors.joinToString("\n").ifEmpty { null }
                    )
                }
                Log.d(TAG, "loadWeather() 完成")
            } catch (e: Exception) {
                Log.e(TAG, "loadWeather() 异常", e)
                _state.update {
                    it.copy(
                        isLoading = false,
                        error = "加载失败: ${e.message}"
                    )
                }
            }
        }
    }

    companion object {
        private const val TAG = "WeatherViewModel"
    }

    /** 发送一次性副作用 */
    fun sendEffect(effect: WeatherContract.WeatherEffect) {
        viewModelScope.launch { _effect.send(effect) }
    }
}
