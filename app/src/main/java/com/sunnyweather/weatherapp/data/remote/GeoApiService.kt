package com.sunnyweather.weatherapp.data.remote

import com.sunnyweather.weatherapp.data.remote.dto.geo.GeoCityLookupResponse
import com.sunnyweather.weatherapp.data.remote.dto.geo.GeoCityTopResponse
import com.sunnyweather.weatherapp.data.remote.dto.geo.GeoPOICityResponse
import com.sunnyweather.weatherapp.data.remote.dto.geo.GeoPOIRangeResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface GeoApiService {
    @GET("/geo/v2/city/lookup")
    suspend fun getCityLookup(
        @Query("location") location: String,
        @Query("adm") adm: String? = null,
        @Query("range") range: String? = null,
        @Query("number") number: Int? = 10,
        @Query("lang") lang: String? = null,
        @Query("key") key: String
    ): GeoCityLookupResponse

    @GET("/geo/v2/city/top")
    suspend fun getCityTop(
        @Query("range") range: String? = null,
        @Query("number") number: Int? = 10,
        @Query("lang") lang: String? = null,
        @Query("key") key: String
    ): GeoCityTopResponse

    @GET("/geo/v2/poi/lookup")
    suspend fun getPOILookup(
        @Query("location") location: String,
        @Query("type") type: String,
        @Query("city") city: String? = null,
        @Query("number") number: Int? = 10,
        @Query("lang") lang: String? = null,
        @Query("key") key: String
    ): GeoPOICityResponse

    @GET("/geo/v2/poi/range")
    suspend fun getPOIRange(
        @Query("location") location: String,
        @Query("type") type: String,
        @Query("radius") radius: Number? = 5,
        @Query("number") number: Int? = 10,
        @Query("lang") lang: String? = null,
        @Query("key") key: String
    ): GeoPOIRangeResponse
}