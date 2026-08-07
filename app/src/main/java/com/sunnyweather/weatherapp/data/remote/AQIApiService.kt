package com.sunnyweather.weatherapp.data.remote

import com.sunnyweather.weatherapp.domain.model.AQIData
import com.sunnyweather.weatherapp.domain.model.AQIHoursData
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface AQIApiService {
    @GET("/airquality/v1/current/{latitude}/{longitude}")
    suspend fun getCurrentAQI(
        @Path("latitude") latitude: Number,
        @Path("longitude") longitude: Number,
        @Query("key") key: String
    ): AQIData

    @GET("/airquality/v1/hourly/{latitude}/{longitude}")
    suspend fun getHoursAQI(
        @Path("latitude") latitude: Number,
        @Path("longitude") longitude: Number,
        @Query("key") key: String
    ) : AQIHoursData
}