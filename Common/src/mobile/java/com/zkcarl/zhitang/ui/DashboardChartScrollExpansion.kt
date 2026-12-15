package com.zkcarl.zhitang.ui

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animate
import androidx.compose.animation.core.spring
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableFloatState
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.Stable
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import kotlin.math.abs
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

/** Scroll state the chart's snap-to-anchor logic reacts to, as one comparable value. */
private data class ChartBoostSnapInput(
    val scrolling: Boolean,
    val firstIndex: Int,
    val firstOffset: Int,
    val boost: Float,
)

/**
 * Whether pull-to-expand should treat the list as parked on the chart.
 *
 * Banners may sit above the chart item, so index 0 is not always the chart.
 * The chart is the expand target when it is flush with the viewport top, or when
 * the list is at absolute top and only banners precede the chart.
 */
internal fun isDashboardChartExpandAnchor(
    firstVisibleItemIndex: Int,
    firstVisibleItemScrollOffset: Int,
    chartItemIndex: Int,
): Boolean {
    if (chartItemIndex < 0) return false
    return when {
        firstVisibleItemIndex == chartItemIndex ->
            firstVisibleItemScrollOffset == 0
        firstVisibleItemIndex < chartItemIndex ->
            firstVisibleItemIndex == 0 && firstVisibleItemScrollOffset == 0
        else -> false
    }
}

/**
 * Portrait chart pull-to-expand: nested-scroll boost, fling anchors, and settle spring.
 * Height budgets stay in [DashboardScreen]; this owns only the gesture/boost state.
 */
@Stable
internal class DashboardChartScrollExpansion internal constructor(
    private val boostState: MutableFloatState,
    private val settleJobState: MutableState<Job?>,
    val nestedScrollConnection: NestedScrollConnection,
    val gestureGate: DashboardChartExpansionGestureGate,
    val toggleBoostExpand: () -> Unit,
) {
    val boostProgress: Float get() = boostState.floatValue
    val isSettling: Boolean get() = settleJobState.value != null
}

@Composable
internal fun rememberDashboardChartScrollExpansion(
    listState: LazyListState,
    maxChartBoostPx: Float,
    middleChartBoostPx: Float,
    chartItemIndex: Int,
): DashboardChartScrollExpansion {
    val chartBoostState = rememberSaveable { mutableFloatStateOf(0f) }
    val chartExpansionGestureGate = remember { DashboardChartExpansionGestureGate() }
    val settleJobState = remember { mutableStateOf<Job?>(null) }
    val scope = rememberCoroutineScope()
    val chartItemIndexState = rememberUpdatedState(chartItemIndex)
    val maxChartBoostPxState = rememberUpdatedState(maxChartBoostPx)
    val middleChartBoostPxState = rememberUpdatedState(middleChartBoostPx)

    fun cancelChartBoostSettle() {
        settleJobState.value?.cancel()
        settleJobState.value = null
    }

    fun animateChartBoostTo(targetPx: Float) {
        val maxPx = maxChartBoostPxState.value
        if (maxPx <= 0f) {
            cancelChartBoostSettle()
            chartBoostState.floatValue = 0f
            return
        }
        val clampedTarget = targetPx.coerceIn(0f, maxPx)
        val currentBoostPx = chartBoostState.floatValue * maxPx
        if (abs(clampedTarget - currentBoostPx) <= 1f) {
            chartBoostState.floatValue = (clampedTarget / maxPx).coerceIn(0f, 1f)
            return
        }
        cancelChartBoostSettle()
        val isCollapsing = clampedTarget < currentBoostPx
        val job = scope.launch {
            animate(
                initialValue = currentBoostPx,
                targetValue = clampedTarget,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioNoBouncy,
                    stiffness = if (isCollapsing) {
                        Spring.StiffnessMedium
                    } else {
                        Spring.StiffnessMediumLow
                    },
                ),
            ) { value, _ ->
                chartBoostState.floatValue = (value / maxPx).coerceIn(0f, 1f)
            }
        }
        settleJobState.value = job
        job.invokeOnCompletion {
            if (settleJobState.value === job) {
                settleJobState.value = null
            }
        }
    }

    val toggleBoostExpand: () -> Unit = remember(listState) {
        {
            scope.launch {
                val idx = chartItemIndexState.value
                val maxPx = maxChartBoostPxState.value
                if (idx >= 0 &&
                    (listState.firstVisibleItemIndex != idx ||
                        listState.firstVisibleItemScrollOffset != 0)
                ) {
                    listState.animateScrollToItem(idx)
                }
                if (chartBoostState.floatValue > 0.5f) {
                    animateChartBoostTo(0f)
                } else {
                    animateChartBoostTo(maxPx)
                }
            }
        }
    }

    val nestedScrollConnection = remember(listState) {
        object : NestedScrollConnection {
            override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
                if (source == NestedScrollSource.UserInput) {
                    chartExpansionGestureGate.onDirectScrollDelta(available.y)
                }
                val maxPx = maxChartBoostPxState.value
                val currentBoostPx = chartBoostState.floatValue * maxPx
                // Dragging UP: shrink chart first, 1:1 with finger.
                if (available.y < 0 && currentBoostPx > 0f && maxPx > 0f) {
                    cancelChartBoostSettle()
                    val newBoost = (currentBoostPx + available.y).coerceAtLeast(0f)
                    val consumed = newBoost - currentBoostPx
                    chartBoostState.floatValue = (newBoost / maxPx).coerceIn(0f, 1f)
                    return Offset(0f, consumed)
                }
                // Dragging DOWN while the chart is the expand target: grow before the list
                // can scroll banners back into view above a chart that already sits at top.
                val atExpandAnchor = isDashboardChartExpandAnchor(
                    firstVisibleItemIndex = listState.firstVisibleItemIndex,
                    firstVisibleItemScrollOffset = listState.firstVisibleItemScrollOffset,
                    chartItemIndex = chartItemIndexState.value,
                )
                if (
                    available.y > 0 &&
                    atExpandAnchor &&
                    maxPx > 0f &&
                    chartExpansionGestureGate.allowsExpansion(
                        directUserInput = source == NestedScrollSource.UserInput,
                    )
                ) {
                    cancelChartBoostSettle()
                    val newBoost = (currentBoostPx + available.y).coerceAtMost(maxPx)
                    val consumedY = newBoost - currentBoostPx
                    chartBoostState.floatValue = (newBoost / maxPx).coerceIn(0f, 1f)
                    return Offset(0f, consumedY)
                }
                return Offset.Zero
            }

            override suspend fun onPreFling(
                available: androidx.compose.ui.unit.Velocity,
            ): androidx.compose.ui.unit.Velocity {
                val maxPx = maxChartBoostPxState.value
                val middlePx = middleChartBoostPxState.value
                val currentBoostPx = chartBoostState.floatValue * maxPx
                if (currentBoostPx > 0f && maxPx > 0f) {
                    val middleAnchor = middlePx.coerceIn(0f, maxPx)

                    val target = when {
                        available.y < -3000f -> 0f
                        available.y < -400f -> {
                            if (currentBoostPx > middleAnchor + 10f) middleAnchor
                            else 0f
                        }
                        available.y > 3000f -> maxPx
                        available.y > 400f -> {
                            if (currentBoostPx < middleAnchor - 10f) middleAnchor
                            else maxPx
                        }
                        else -> when {
                            currentBoostPx <= middleAnchor * 0.5f -> 0f
                            currentBoostPx < ((middleAnchor + maxPx) * 0.5f) -> middleAnchor
                            else -> maxPx
                        }
                    }

                    if (currentBoostPx >= maxPx - 1f && available.y > 0) {
                        return androidx.compose.ui.unit.Velocity.Zero
                    }

                    val isCollapsing = target < currentBoostPx
                    animateChartBoostTo(target)

                    return if (target == 0f && isCollapsing) {
                        androidx.compose.ui.unit.Velocity.Zero
                    } else {
                        available
                    }
                }
                return androidx.compose.ui.unit.Velocity.Zero
            }
        }
    }

    LaunchedEffect(maxChartBoostPx) {
        if (maxChartBoostPx <= 0f) {
            cancelChartBoostSettle()
            chartBoostState.floatValue = 0f
        } else {
            chartBoostState.floatValue = chartBoostState.floatValue.coerceIn(0f, 1f)
        }
    }

    LaunchedEffect(listState, chartBoostState, maxChartBoostPx, middleChartBoostPx, chartItemIndex) {
        snapshotFlow {
            ChartBoostSnapInput(
                scrolling = listState.isScrollInProgress,
                firstIndex = listState.firstVisibleItemIndex,
                firstOffset = listState.firstVisibleItemScrollOffset,
                boost = chartBoostState.floatValue,
            )
        }.collect { input ->
            if (maxChartBoostPx <= 0f || input.scrolling || settleJobState.value != null) {
                return@collect
            }

            val currentBoostPx = input.boost * maxChartBoostPx
            if (currentBoostPx <= 1f) {
                if (input.boost != 0f) chartBoostState.floatValue = 0f
                return@collect
            }

            val middleAnchorPx = middleChartBoostPx.coerceIn(0f, maxChartBoostPx)
            val shouldCollapseToDefault = !isDashboardChartExpandAnchor(
                firstVisibleItemIndex = input.firstIndex,
                firstVisibleItemScrollOffset = input.firstOffset,
                chartItemIndex = chartItemIndex,
            )
            val targetAnchorPx = if (shouldCollapseToDefault) {
                0f
            } else {
                when {
                    currentBoostPx <= middleAnchorPx * 0.5f -> 0f
                    currentBoostPx < ((middleAnchorPx + maxChartBoostPx) * 0.5f) -> middleAnchorPx
                    else -> maxChartBoostPx
                }
            }

            if (abs(targetAnchorPx - currentBoostPx) > 1f) {
                animateChartBoostTo(targetAnchorPx)
            }
        }
    }

    return remember(nestedScrollConnection, chartExpansionGestureGate, chartBoostState, settleJobState, toggleBoostExpand) {
        DashboardChartScrollExpansion(
            boostState = chartBoostState,
            settleJobState = settleJobState,
            nestedScrollConnection = nestedScrollConnection,
            gestureGate = chartExpansionGestureGate,
            toggleBoostExpand = toggleBoostExpand,
        )
    }
}
