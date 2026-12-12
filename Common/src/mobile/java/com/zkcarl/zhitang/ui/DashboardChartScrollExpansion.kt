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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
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
 * Portrait chart pull-to-expand: nested-scroll boost, fling anchors, and settle spring.
 * Height budgets stay in [DashboardScreen]; this owns only the gesture/boost state.
 */
@Stable
internal class DashboardChartScrollExpansion internal constructor(
    private val boostState: MutableFloatState,
    private val settleJobState: MutableState<Job?>,
    val nestedScrollConnection: NestedScrollConnection,
    val gestureGate: DashboardChartExpansionGestureGate,
) {
    val boostProgress: Float get() = boostState.floatValue
    val isSettling: Boolean get() = settleJobState.value != null
}

@Composable
internal fun rememberDashboardChartScrollExpansion(
    listState: LazyListState,
    maxChartBoostPx: Float,
    middleChartBoostPx: Float,
): DashboardChartScrollExpansion {
    val chartBoostState = rememberSaveable { mutableFloatStateOf(0f) }
    val chartExpansionGestureGate = remember { DashboardChartExpansionGestureGate() }
    val settleJobState = remember { mutableStateOf<Job?>(null) }
    val scope = rememberCoroutineScope()

    fun cancelChartBoostSettle() {
        settleJobState.value?.cancel()
        settleJobState.value = null
    }

    fun animateChartBoostTo(targetPx: Float) {
        if (maxChartBoostPx <= 0f) {
            cancelChartBoostSettle()
            chartBoostState.floatValue = 0f
            return
        }
        val clampedTarget = targetPx.coerceIn(0f, maxChartBoostPx)
        val currentBoostPx = chartBoostState.floatValue * maxChartBoostPx
        if (abs(clampedTarget - currentBoostPx) <= 1f) {
            chartBoostState.floatValue = (clampedTarget / maxChartBoostPx).coerceIn(0f, 1f)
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
                chartBoostState.floatValue = (value / maxChartBoostPx).coerceIn(0f, 1f)
            }
        }
        settleJobState.value = job
        job.invokeOnCompletion {
            if (settleJobState.value === job) {
                settleJobState.value = null
            }
        }
    }

    val nestedScrollConnection = remember(maxChartBoostPx, middleChartBoostPx, listState) {
        object : NestedScrollConnection {
            override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
                if (source == NestedScrollSource.UserInput) {
                    chartExpansionGestureGate.onDirectScrollDelta(available.y)
                }
                // Dragging UP: shrink chart first, 1:1 with finger.
                val currentBoostPx = chartBoostState.floatValue * maxChartBoostPx
                if (available.y < 0 && currentBoostPx > 0f && maxChartBoostPx > 0f) {
                    cancelChartBoostSettle()
                    val newBoost = (currentBoostPx + available.y).coerceAtLeast(0f)
                    val consumed = newBoost - currentBoostPx
                    chartBoostState.floatValue = (newBoost / maxChartBoostPx).coerceIn(0f, 1f)
                    return Offset(0f, consumed)
                }
                return Offset.Zero
            }

            override fun onPostScroll(
                consumed: Offset,
                available: Offset,
                source: NestedScrollSource,
            ): Offset {
                // Dragging DOWN at top of list: grow chart 1:1 with finger.
                val currentBoostPx = chartBoostState.floatValue * maxChartBoostPx
                if (
                    chartExpansionGestureGate.allowsExpansion(
                        directUserInput = source == NestedScrollSource.UserInput,
                    ) &&
                    available.y > 0 &&
                    maxChartBoostPx > 0f &&
                    listState.firstVisibleItemIndex == 0 &&
                    listState.firstVisibleItemScrollOffset == 0
                ) {
                    cancelChartBoostSettle()
                    val newBoost = (currentBoostPx + available.y).coerceAtMost(maxChartBoostPx)
                    val consumedY = newBoost - currentBoostPx
                    chartBoostState.floatValue = (newBoost / maxChartBoostPx).coerceIn(0f, 1f)
                    return Offset(0f, consumedY)
                }
                return Offset.Zero
            }

            override suspend fun onPreFling(
                available: androidx.compose.ui.unit.Velocity,
            ): androidx.compose.ui.unit.Velocity {
                val currentBoostPx = chartBoostState.floatValue * maxChartBoostPx
                if (currentBoostPx > 0f && maxChartBoostPx > 0f) {
                    val middleAnchor = middleChartBoostPx.coerceIn(0f, maxChartBoostPx)

                    val target = when {
                        available.y < -3000f -> 0f
                        available.y < -400f -> {
                            if (currentBoostPx > middleAnchor + 10f) middleAnchor
                            else 0f
                        }
                        available.y > 3000f -> maxChartBoostPx
                        available.y > 400f -> {
                            if (currentBoostPx < middleAnchor - 10f) middleAnchor
                            else maxChartBoostPx
                        }
                        else -> when {
                            currentBoostPx <= middleAnchor * 0.5f -> 0f
                            currentBoostPx < ((middleAnchor + maxChartBoostPx) * 0.5f) -> middleAnchor
                            else -> maxChartBoostPx
                        }
                    }

                    if (currentBoostPx >= maxChartBoostPx - 1f && available.y > 0) {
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

    LaunchedEffect(listState, chartBoostState, maxChartBoostPx, middleChartBoostPx) {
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
            val shouldCollapseToDefault = input.firstIndex > 0 || input.firstOffset > 0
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

    return remember(nestedScrollConnection, chartExpansionGestureGate, chartBoostState, settleJobState) {
        DashboardChartScrollExpansion(
            boostState = chartBoostState,
            settleJobState = settleJobState,
            nestedScrollConnection = nestedScrollConnection,
            gestureGate = chartExpansionGestureGate,
        )
    }
}
