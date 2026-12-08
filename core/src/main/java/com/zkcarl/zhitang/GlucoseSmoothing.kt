package com.zkcarl.zhitang

/**
 * The chart smoothing pipeline, shared by the phone and the watch.
 */
object GlucoseSmoothing {

    private const val MIN_POINTS = 3
    private const val MIN_VALID_VALUE = 0.1f
    private const val MAX_CHUNK_INTERVAL_MINUTES = 5
    private val allowedSmoothingMinutes = intArrayOf(0, 2, 3, 4, 5, 7, 10, 13)

    fun <T> smooth(
        points: List<T>,
        smoothingMinutes: Int,
        collapseIntoChunks: Boolean,
        timestamp: (T) -> Long,
        value: (T) -> Float,
        rawValue: (T) -> Float,
        sensorSerial: (T) -> String? = { null },
        sameSensor: (String?, String?) -> Boolean = { a, b -> a.equals(b, ignoreCase = false) },
        withValues: (T, Float, Float) -> T,
        nowMillis: Long = System.currentTimeMillis(),
        gapThresholdMs: Long = GlucoseChartGap.THRESHOLD_MS,
    ): List<T> {
        if (smoothingMinutes <= 0 || points.size < MIN_POINTS) return points
        return smooth(
            points, smoothingMinutes,
            if (collapseIntoChunks) collapseIntervalMinutes(smoothingMinutes) else 0,
            timestamp, value, rawValue, sensorSerial, sameSensor, withValues, nowMillis, gapThresholdMs
        )
    }

    fun <T> smooth(
        points: List<T>,
        smoothingMinutes: Int,
        collapseMinutes: Int,
        timestamp: (T) -> Long,
        value: (T) -> Float,
        rawValue: (T) -> Float,
        sensorSerial: (T) -> String? = { null },
        sameSensor: (String?, String?) -> Boolean = { a, b -> a.equals(b, ignoreCase = false) },
        withValues: (T, Float, Float) -> T,
        nowMillis: Long = System.currentTimeMillis(),
        gapThresholdMs: Long = GlucoseChartGap.THRESHOLD_MS,
    ): List<T> {
        val halfWindowMs = (smoothingMinutes.coerceAtLeast(0) * 60_000L) / 2L
        if (collapseMinutes <= 0 && (halfWindowMs <= 0L || points.size < MIN_POINTS)) return points
        if (points.isEmpty()) return points

        val result = ArrayList<T>(points.size)

        splitSegments(points, timestamp, sensorSerial, sameSensor, gapThresholdMs).forEach { segment ->
            val smoothed = if (halfWindowMs <= 0L || segment.size < MIN_POINTS) {
                segment
            } else {
                val autoLane = smoothLane(segment, halfWindowMs, timestamp, value)
                val rawLane = smoothLane(segment, halfWindowMs, timestamp, rawValue)
                segment.mapIndexed { index, point ->
                    withValues(point, autoLane[index], rawLane[index])
                }
            }
            if (collapseMinutes > 0) {
                result.addAll(collapse(smoothed, collapseMinutes, timestamp, value, rawValue, nowMillis))
            } else {
                result.addAll(smoothed)
            }
        }
        return result
    }

    fun <T> splitSegments(
        points: List<T>,
        timestamp: (T) -> Long,
        sensorSerial: (T) -> String? = { null },
        sameSensor: (String?, String?) -> Boolean = { a, b -> a.equals(b, ignoreCase = false) },
        gapThresholdMs: Long = GlucoseChartGap.THRESHOLD_MS,
    ): List<List<T>> {
        if (points.isEmpty()) return emptyList()
        val segments = ArrayList<List<T>>()
        var current = ArrayList<T>()
        var lastTimestamp = Long.MIN_VALUE
        var lastSerial: String? = null

        points.forEach { point ->
            val serial = sensorSerial(point)
            val sensorChanged = current.isNotEmpty() && sensorsDiffer(lastSerial, serial, sameSensor)
            val gapExceeded = current.isNotEmpty() &&
                lastTimestamp != Long.MIN_VALUE &&
                (timestamp(point) - lastTimestamp) > gapThresholdMs
            if (sensorChanged || gapExceeded) {
                segments.add(current)
                current = ArrayList()
            }
            current.add(point)
            lastTimestamp = timestamp(point)
            lastSerial = serial
        }
        if (current.isNotEmpty()) segments.add(current)
        return segments
    }

    fun <T> smoothLane(
        points: List<T>,
        halfWindowMs: Long,
        timestamp: (T) -> Long,
        selector: (T) -> Float,
    ): FloatArray {
        val size = points.size
        val prefixSums = DoubleArray(size + 1)
        val prefixCounts = IntArray(size + 1)
        for (index in 0 until size) {
            val v = selector(points[index])
            val valid = v.isFinite() && v >= MIN_VALID_VALUE
            prefixSums[index + 1] = prefixSums[index] + if (valid) v.toDouble() else 0.0
            prefixCounts[index + 1] = prefixCounts[index] + if (valid) 1 else 0
        }

        val result = FloatArray(size)
        var windowStart = 0
        var windowEndExclusive = 0
        for (index in 0 until size) {
            val original = selector(points[index])
            if (!original.isFinite() || original < MIN_VALID_VALUE) {
                result[index] = original
                continue
            }
            val at = timestamp(points[index])
            val minTime = at - halfWindowMs
            val maxTime = at + halfWindowMs
            while (windowStart < size && timestamp(points[windowStart]) < minTime) windowStart++
            while (windowEndExclusive < size && timestamp(points[windowEndExclusive]) <= maxTime) {
                windowEndExclusive++
            }
            val count = prefixCounts[windowEndExclusive] - prefixCounts[windowStart]
            if (count <= 0) {
                result[index] = original
                continue
            }

            val mean = (prefixSums[windowEndExclusive] - prefixSums[windowStart]) / count
            val clippedByBoundary = minTime < timestamp(points.first()) ||
                maxTime > timestamp(points.last())
            result[index] = if (clippedByBoundary) {
                boundaryLinearEstimate(
                    points = points,
                    windowStart = windowStart,
                    windowEndExclusive = windowEndExclusive,
                    at = at,
                    selector = selector,
                    timestamp = timestamp,
                    fallbackMean = mean,
                ).toFloat()
            } else {
                mean.toFloat()
            }
        }
        return result
    }

    private fun <T> boundaryLinearEstimate(
        points: List<T>,
        windowStart: Int,
        windowEndExclusive: Int,
        at: Long,
        selector: (T) -> Float,
        timestamp: (T) -> Long,
        fallbackMean: Double,
    ): Double {
        var count = 0
        var sumX = 0.0
        var sumY = 0.0
        var sumXX = 0.0
        var sumXY = 0.0
        var measuredMin = Double.POSITIVE_INFINITY
        var measuredMax = Double.NEGATIVE_INFINITY

        for (index in windowStart until windowEndExclusive) {
            val sample = points[index]
            val sampleValue = selector(sample)
            if (!sampleValue.isFinite() || sampleValue < MIN_VALID_VALUE) continue

            val xMinutes = (timestamp(sample) - at) / 60_000.0
            val y = sampleValue.toDouble()
            count++
            sumX += xMinutes
            sumY += y
            sumXX += xMinutes * xMinutes
            sumXY += xMinutes * y
            measuredMin = minOf(measuredMin, y)
            measuredMax = maxOf(measuredMax, y)
        }

        val denominator = count * sumXX - sumX * sumX
        if (count < 2 || denominator <= 1e-12) return fallbackMean

        val slope = (count * sumXY - sumX * sumY) / denominator
        val fittedAtPoint = (sumY - slope * sumX) / count
        return if (fittedAtPoint.isFinite()) {
            fittedAtPoint.coerceIn(measuredMin, measuredMax)
        } else {
            fallbackMean
        }
    }

    private fun <T> collapse(
        points: List<T>,
        intervalMinutes: Int,
        timestamp: (T) -> Long,
        value: (T) -> Float,
        rawValue: (T) -> Float,
        nowMillis: Long,
    ): List<T> {
        if (points.isEmpty() || intervalMinutes <= 0) return points
        val bucketDurationMs = intervalMinutes * 60_000L
        val openBucket = nowMillis / bucketDurationMs
        val collapsed = ArrayList<T>()
        var activeBucket = Long.MIN_VALUE
        var pending: T? = null
        var bucketAuto: T? = null
        var bucketRaw: T? = null

        fun flush() {
            val last = pending ?: return
            val autoHolder = bucketAuto?.takeIf { !isValid(value(last)) }
            val rawHolder = bucketRaw?.takeIf { !isValid(rawValue(last)) }
            listOfNotNull(autoHolder, rawHolder).distinct().sortedBy(timestamp).forEach(collapsed::add)
            collapsed.add(last)
        }

        points.forEach { point ->
            val bucket = timestamp(point) / bucketDurationMs
            if (bucket != activeBucket) {
                if (activeBucket < openBucket) flush()
                activeBucket = bucket
                bucketAuto = null
                bucketRaw = null
            }
            if (isValid(value(point))) bucketAuto = point
            if (isValid(rawValue(point))) bucketRaw = point
            pending = point
        }
        if (activeBucket < openBucket) flush()

        return when {
            collapsed.isNotEmpty() -> collapsed
            points.isNotEmpty() -> listOf(points.last())
            else -> points
        }
    }

    private fun isValid(value: Float): Boolean = value.isFinite() && value >= MIN_VALID_VALUE

    /** Matches [DataSmoothing.collapseIntervalMinutes] without an Android dependency. */
    private fun collapseIntervalMinutes(smoothingMinutes: Int): Int {
        val sanitized = if (allowedSmoothingMinutes.contains(smoothingMinutes)) smoothingMinutes else 0
        if (sanitized <= 0) return 0
        return minOf(sanitized, MAX_CHUNK_INTERVAL_MINUTES)
    }

    private fun sensorsDiffer(
        previous: String?,
        current: String?,
        sameSensor: (String?, String?) -> Boolean,
    ): Boolean {
        val a = previous?.trim()?.takeIf { it.isNotEmpty() }
        val b = current?.trim()?.takeIf { it.isNotEmpty() }
        if (a == null && b == null) return false
        if (a == null || b == null) return true
        return !sameSensor(a, b)
    }
}