package com.sunnyweather.weatherapp.core.network

/**
 * ★ API 配置 — 在此处填入你的和风天气 API Key ★
 *
 * 使用步骤:
 * 1. 访问 https://dev.qweather.com/ 注册账号
 * 2. 进入控制台 -> 项目管理 -> 创建项目
 * 3. 获取 API Key 填入下方的 QWEATHER_API_KEY
 * 4. 如果 API Key 仍为默认值 "YOUR_API_KEY_HERE"，
 *    应用将自动使用 Mock 数据以便预览 UI
 */
object ApiConfig {
    /** TODO: 在此处填入你的和风天气 API Key */
    const val QWEATHER_API_KEY = "c55d28c9c51c4d38bbd71e1dd23b9760"

    /** 和风天气免费订阅 API 基础地址 */
    const val QWEATHER_BASE_URL = "https://mp6k5rbh6v.re.qweatherapi.com/"

    /** 判断是否已配置有效的 API Key */
    val isApiKeyConfigured: Boolean
        get() = QWEATHER_API_KEY.isNotBlank()
}
