package com.sunnyweather.weatherapp.feature.weather

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import androidx.lifecycle.viewmodel.compose.viewModel

/**
 * Weather 页面路由入口
 *
 * 职责:
 * - 创建 ViewModel
 * - 请求定位权限
 * - 收集 State 和 Effect
 * - 将 State 传递给 WeatherScreen (无状态 Composable)
 */
@Composable
fun WeatherRoute(
    viewModel: WeatherViewModel = viewModel()
) {
    val context = LocalContext.current
    val state by viewModel.state.collectAsState()

    // 定位权限请求 Launcher
    val locationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val allGranted = permissions.values.all { it }
        if (allGranted) {
            viewModel.processIntent(WeatherContract.WeatherIntent.LoadWeather)
        }
    }

    // 进入页面时检查并请求定位权限
    LaunchedEffect(Unit) {
        val hasLocationPermission = ContextCompat.checkSelfPermission(
            context, Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        if (hasLocationPermission) {
            // 权限已授予 → 直接加载天气
            viewModel.processIntent(WeatherContract.WeatherIntent.LoadWeather)
        } else {
            // 权限未授予 → 弹出系统授权弹窗, 授权后回调中加载
            locationPermissionLauncher.launch(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        }
    }

    // 收集一次性副作用
    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is WeatherContract.WeatherEffect.ShowSnackbar -> {
                    // Snackbar 由 WeatherScreen 内部处理
                }
            }
        }
    }

    WeatherScreen(
        state = state,
        onIntent = viewModel::processIntent
    )
}
