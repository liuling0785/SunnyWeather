package com.sunnyweather.weatherapp.domain.model

data class AQIData(
    val indexes: List<Indexes>,
    val pollutants: List<Pollutants>?,
    val stations: List<Stations>?
)

data class Indexes (
    val code: String,
    val name: String,
    val aqi: Double,
    val aqiDisplay: String,
    val level: String,
    val category: String,
    val color: ColorObject,
    val primaryPollutant: PrimaryPollutant?,
    val health: Health?
)

data class ColorObject (
    val red: Number,
    val green: Number,
    val blue: Number,
    val alpha: Number
)

data class PrimaryPollutant (
    val code: String,
    val name: String,
    val fullName: String
)

data class Health (
    val effect: String,
    val device: Device?
)

data class Device (
    val generalPopulation: String?,
    val sensitivePopulation: String?
)

data class Pollutants (
    val code: String,
    val name: String,
    val fullName: String,
    val concentration: Concentration?,
    val subIndexes: List<SubIndexes>?,
)

data class Concentration (
    val value: Number,
    val unit: String
)

data class SubIndexes (
    val code: String,
    val aqi: Number,
    val aqiDisplay: String
)

data class Stations (
    val id: String,
    val name: String
)

data class AQIHoursData(
    val hours: List<HoursData>,
)

data class HoursData(
    val forecastTime: String,
    val indexes: List<Indexes>,
    val pollutants: List<Pollutants>,
)