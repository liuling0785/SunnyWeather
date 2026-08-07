package com.sunnyweather.weatherapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.sunnyweather.weatherapp.feature.weather.WeatherRoute

/**
 * 应用导航图
 *
 * 路由定义:
 * - "weather" → WeatherRoute (天气主页)
 */
@Composable
fun AppNavGraph(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = "weather"
    ) {
        composable("weather") {
            WeatherRoute()
        }
    }
}
