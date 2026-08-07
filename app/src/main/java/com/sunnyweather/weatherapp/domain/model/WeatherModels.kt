package com.sunnyweather.weatherapp.domain.model

/**
 * 当前天气
 * @param temp 当前温度(°C)
 * @param feelsLike 体感温度
 * @param text 天气描述(晴/多云/雨等)
 * @param icon 天气图标代码
 * @param tempMin 今日最低温度
 * @param tempMax 今日最高温度
 * @param humidity 相对湿度(%)
 * @param windDir 风向
 * @param windScale 风力等级
 */
data class CurrentWeather(
    val temp: String,
    val feelsLike: String,
    val text: String,
    val icon: String,
    val tempMin: String,
    val tempMax: String,
    val humidity: String,
    val windDir: String,
    val windScale: String
)

/**
 * 逐小时预报
 * @param hour 小时文本(如 "14:00")
 * @param temp 温度(°C)
 * @param icon 天气图标代码
 * @param text 天气描述
 */
data class HourlyForecast(
    val hour: String,
    val temp: String,
    val icon: String,
    val text: String
)

/**
 * 逐日预报
 * @param date 日期(如 "08-04")
 * @param tempMax 最高温度(°C)
 * @param tempMin 最低温度(°C)
 * @param iconDay 白天天气图标代码
 * @param textDay 白天天气描述
 * @param sunrise 日出时间
 * @param sunset 日落时间
 */
data class DailyForecast(
    val date: String,
    val tempMax: String,
    val tempMin: String,
    val iconDay: String,
    val textDay: String,
    val sunrise: String,
    val sunset: String
)

/**
 * 空气质量指数
 * @param aqi AQI 数值
 * @param category 等级描述(优/良/轻度污染等)
 * @param pm25 PM2.5 浓度
 * @param pm10 PM10 浓度
 * @param no2 NO₂ 浓度
 * @param so2 SO₂ 浓度
 * @param co CO 浓度
 * @param o3 O₃ 浓度
 */
data class AqiInfo(
    val aqi: Int,
    val category: String,
    val pm25: Float,
    val pm10: Float,
    val no2: Float,
    val so2: Float,
    val co: Float,
    val o3: Float
)

/**
 * 城市信息
 */
data class CityInfo(
    val cityName: String,
    val district: String,
    val lat: String,
    val lon: String
)
