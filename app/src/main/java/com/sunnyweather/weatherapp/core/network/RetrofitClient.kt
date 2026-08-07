package com.sunnyweather.weatherapp.core.network

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

/**
 * Retrofit 工厂 — 统一创建 API Service 实例
 *
 * 避免 WeatherRepositoryImpl / GeoRepositoryImpl 中重复的 createApiService() 代码
 *
 * 使用: private val api = RetrofitClient.create<WeatherApiService>(ApiConfig.QWEATHER_BASE_URL)
 */
object RetrofitClient {

    @PublishedApi
    internal val okHttpClient: OkHttpClient by lazy {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        OkHttpClient.Builder()
            .addInterceptor(logging)
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(15, TimeUnit.SECONDS)
            .build()
    }

    /**
     * 创建 Retrofit API 实例
     * @param baseUrl API 基础地址
     * @return 对应 T 类型的 Retrofit Service 实例
     */
    inline fun <reified T> create(baseUrl: String): T {
        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(T::class.java)
    }
}
