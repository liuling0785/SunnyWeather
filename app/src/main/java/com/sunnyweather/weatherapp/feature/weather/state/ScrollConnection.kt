package com.sunnyweather.weatherapp.feature.weather.state

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.NestedScrollSource.Companion.Drag
import androidx.compose.ui.unit.Velocity

/**
 * 管理滚动吸顶状态
 *
 * 原理:
 * - 监听 LazyColumn 的滚动偏移
 * - 当 Temperature Header 区域滚出屏幕时，触发 TopAppBar 显示紧凑版信息
 * - headerHeightPx 为温度大卡片的高度，超过此高度即认为"已滚动"
 *
 * 使用方式:
 * ```
 * val scrollState = rememberScrollConnection()
 * Box(Modifier.nestedScroll(scrollState)) { ... }
 * // 在 TopAppBar 中根据 scrollState.isCollapsed 切换显示内容
 * ```
 */
class ScrollConnection(
    private val headerHeightPx: Float
) : NestedScrollConnection {

    /** 当前已滚动距离 (px) */
    var scrollOffset by mutableFloatStateOf(0f)
        private set

    /** 是否已收起 (温度区已滚出屏幕) */
    val isCollapsed: Boolean
        get() = scrollOffset >= headerHeightPx

    /** 收起进度 0f ~ 1f，用于渐变动画 */
    val collapseProgress: Float
        get() = (scrollOffset / headerHeightPx).coerceIn(0f, 1f)

    override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
        // 向下拉时 (available.y > 0) 不拦截
        // 向上滑时，记录滚动偏移
        if (available.y < 0 && source == Drag) {
            scrollOffset = (scrollOffset - available.y).coerceAtMost(headerHeightPx * 1.5f)
        }
        return Offset.Zero
    }

    override fun onPostScroll(consumed: Offset, available: Offset, source: NestedScrollSource): Offset {
        if (source == Drag) {
            scrollOffset = (scrollOffset + consumed.y).coerceIn(0f, headerHeightPx * 1.5f)
        }
        return Offset.Zero
    }

    override suspend fun onPostFling(consumed: Velocity, available: Velocity): Velocity {
        return Velocity.Zero
    }
}

/**
 * 记住一个 ScrollConnection 实例
 */
@Composable
fun rememberScrollConnection(headerHeightPx: Float = 300f): ScrollConnection {
    return remember(headerHeightPx) { ScrollConnection(headerHeightPx) }
}
