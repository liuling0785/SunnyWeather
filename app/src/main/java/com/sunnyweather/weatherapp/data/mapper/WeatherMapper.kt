package com.sunnyweather.weatherapp.data.mapper

import com.sunnyweather.weatherapp.data.remote.dto.qweather.AirNowItem
import com.sunnyweather.weatherapp.data.remote.dto.qweather.DailyItem
import com.sunnyweather.weatherapp.data.remote.dto.qweather.HourlyItem
import com.sunnyweather.weatherapp.data.remote.dto.qweather.NowItem
import com.sunnyweather.weatherapp.domain.model.AqiInfo
import com.sunnyweather.weatherapp.domain.model.CurrentWeather
import com.sunnyweather.weatherapp.domain.model.DailyForecast
import com.sunnyweather.weatherapp.domain.model.HourlyForecast

/**
 * DTO → Domain Model 映射器
 * 将和风天气 API 响应中的字符串字段转为领域模型
 */
object WeatherMapper {

    fun toCurrentWeather(now: NowItem, tempMin: String = "--", tempMax: String = "--"): CurrentWeather {
        return CurrentWeather(
            temp = now.temp ?: "--",
            feelsLike = now.feelsLike ?: "--",
            text = now.text ?: "未知",
            icon = now.icon ?: "999",
            tempMin = tempMin,
            tempMax = tempMax,
            humidity = now.humidity ?: "--",
            windDir = now.windDir ?: "--",
            windScale = now.windScale ?: "--"
        )
    }

    fun toHourlyList(items: List<HourlyItem>): List<HourlyForecast> {
        return items.map { item ->
            HourlyForecast(
                hour = item.fxTime
                    ?.substringAfter("T")
                    ?.take(5)
                    ?: "--:--", // "2024-08-04T14:00+08:00" → "14:00"
                temp = item.temp ?: "--",
                icon = item.icon ?: "999",
                text = item.text ?: "--"
            )
        }
    }

    fun toDailyList(items: List<DailyItem>): List<DailyForecast> {
        return items.map { item ->
            DailyForecast(
                date = item.fxDate?.takeLast(5) ?: "--", // "2024-08-04" → "08-04"
                tempMax = item.tempMax ?: "--",
                tempMin = item.tempMin ?: "--",
                iconDay = item.iconDay ?: "999",
                textDay = item.textDay ?: "--",
                sunrise = item.sunrise ?: "--",
                sunset = item.sunset ?: "--"
            )
        }
    }

    fun toAqiInfo(item: AirNowItem): AqiInfo {
        return AqiInfo(
            aqi = item.aqi?.toIntOrNull() ?: 0,
            category = item.category ?: "未知",
            pm25 = item.pm2p5?.toFloatOrNull() ?: 0f,
            pm10 = item.pm10?.toFloatOrNull() ?: 0f,
            no2 = item.no2?.toFloatOrNull() ?: 0f,
            so2 = item.so2?.toFloatOrNull() ?: 0f,
            co = item.co?.toFloatOrNull() ?: 0f,
            o3 = item.o3?.toFloatOrNull() ?: 0f
        )
    }
}
