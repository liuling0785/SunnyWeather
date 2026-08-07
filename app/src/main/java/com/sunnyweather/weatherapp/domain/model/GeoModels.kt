package com.sunnyweather.weatherapp.domain.model

/**
 * GPS 坐标点
 * @param lon 经度
 * @param lat 纬度
 */
data class GeoPoint(val lon: Double, val lat: Double) {
    /** 转为 QWeather API 所需的 "lon,lat" 查询字符串 */
    fun toLocationString(): String = "$lon,$lat"
}

/**
 * location城市信息
 * @param name 位置名称
 * @param id 位置id
 * @param lat 纬度
 * @param lon 经度
 * @param adm2 上级行政区
 * @param adm1 一级行政区
 * @param country 国家名称
 * @param tz 时区
 * @param utcOffset 当前位置与UTC时间便宜的小时数
 * @param isDst 是否夏令时，1白哦书处于夏令时，0表示不是夏令时
 * @param type 位置的属性
 * @param rank 位置的评分
 */
data class LocationInfo (
    val name: String,
    val id: String,
    val lat: String,
    val lon: String,
    val adm2: String,
    val adm1: String,
    val country: String,
    val tz: String,
    val utcOffset: String,
    val isDst: String,
    val type: String,
    val rank: String
)