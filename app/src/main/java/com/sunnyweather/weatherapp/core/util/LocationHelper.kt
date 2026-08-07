package com.sunnyweather.weatherapp.core.util

import android.annotation.SuppressLint
import android.content.Context
import android.location.Location
import android.util.Log
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import com.sunnyweather.weatherapp.domain.model.GeoPoint
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withTimeoutOrNull
import kotlin.coroutines.resume
import kotlin.time.Duration.Companion.seconds

/**
 * 定位帮助类
 *
 * 定位策略 (Google 推荐):
 * 1. 优先使用 lastLocation (缓存位置，毫秒级返回)
 * 2. 缓存为 null 时才降级到 getCurrentLocation (实时GPS，可能很慢)
 */
class LocationHelper(private val context: Context) {

    private val fusedClient: FusedLocationProviderClient =
        LocationServices.getFusedLocationProviderClient(context)

    /**
     * 获取位置 (推荐入口)
     *
     * 策略: 缓存优先 → 实时定位降级
     *
     * @return GeoPoint(lon, lat)，失败返回 null
     */
    @SuppressLint("MissingPermission")
    suspend fun getLocation(): GeoPoint? {
        val cached = getLastLocation()
        if (cached != null) {
            val point = GeoPoint(cached.longitude, cached.latitude)
            Log.d(TAG, "✓ 使用缓存位置: $point")
            return point
        }
        Log.d(TAG, "缓存位置为空，降级到实时定位")
        return getCurrentLocation()
    }

    /**
     * 读取最近一次定位缓存
     */
    @SuppressLint("MissingPermission")
    suspend fun getLastLocation(): Location? {
        return try {
            fusedClient.lastLocation.await()
        } catch (e: Exception) {
            Log.w(TAG, "读取缓存位置异常: ${e.message}")
            null
        }
    }

    /**
     * 请求一次全新的实时定位 (带超时保护)
     */
    @SuppressLint("MissingPermission")
    suspend fun getCurrentLocation(): GeoPoint? {
        Log.d(TAG, "开始实时定位 (超时=${LOCATION_TIMEOUT_MS})...")

        return withTimeoutOrNull(LOCATION_TIMEOUT_MS) {
            suspendCancellableCoroutine { continuation ->
                val cancellationTokenSource = CancellationTokenSource()

                fusedClient.getCurrentLocation(
                    Priority.PRIORITY_HIGH_ACCURACY,
                    cancellationTokenSource.token
                )
                    .addOnSuccessListener { location: Location? ->
                        if (location != null) {
                            Log.d(TAG, "实时定位成功: lon=${location.longitude}, lat=${location.latitude}")
                            if (continuation.isActive) {
                                continuation.resume(GeoPoint(location.longitude, location.latitude))
                            }
                        } else {
                            Log.d(TAG, "实时定位返回 null")
                            if (continuation.isActive) continuation.resume(null)
                        }
                    }
                    .addOnFailureListener { e ->
                        Log.e(TAG, "实时定位失败: ${e.message}")
                        if (continuation.isActive) continuation.resume(null)
                    }
                    .addOnCanceledListener {
                        Log.d(TAG, "实时定位被取消")
                        if (continuation.isActive) continuation.resume(null)
                    }

                continuation.invokeOnCancellation {
                    cancellationTokenSource.cancel()
                }
            }
        }.also { result ->
            if (result == null) {
                Log.d(TAG, "实时定位超时 (${LOCATION_TIMEOUT_MS})")
            }
        }
    }

    companion object {
        private const val TAG = "LocationHelper"
        private val LOCATION_TIMEOUT_MS = 8.seconds
    }
}
