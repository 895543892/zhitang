package com.zkcarl.zhitang.data.export

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import kotlin.math.max
import kotlin.math.min

/**
 * Renders a simple annotated glucose strip (curve + meal/insulin ticks) for
 * doctor / self-review sharing. Not a pixel-perfect clone of the live chart.
 */
object AnnotatedChartExport {
    data class Point(val atMs: Long, val mgdl: Float)
    data class Marker(val atMs: Long, val label: String, val color: Int)

    fun render(
        points: List<Point>,
        markers: List<Marker>,
        width: Int = 1280,
        height: Int = 720,
        title: String = "知糖 · 带标注曲线",
    ): Bitmap? {
        if (points.size < 2) return null
        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        canvas.drawColor(Color.WHITE)

        val padL = 72f
        val padR = 36f
        val padT = 72f
        val padB = 64f
        val plotW = width - padL - padR
        val plotH = height - padT - padB

        val t0 = points.first().atMs
        val t1 = points.last().atMs.coerceAtLeast(t0 + 1)
        val yMin = (points.minOf { it.mgdl } - 20f).coerceAtLeast(40f)
        val yMax = (points.maxOf { it.mgdl } + 20f).coerceAtMost(400f)

        fun xOf(t: Long): Float = padL + plotW * ((t - t0).toFloat() / (t1 - t0))
        fun yOf(v: Float): Float = padT + plotH * (1f - ((v - yMin) / (yMax - yMin).coerceAtLeast(1f)))

        val axis = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(120, 120, 128)
            textSize = 28f
        }
        canvas.drawText(title, padL, 44f, axis)
        canvas.drawText("${yMin.toInt()}–${yMax.toInt()} mg/dL", padL, 44f + 34f, axis)

        // Target band 70–180
        val band = Paint().apply { color = Color.argb(40, 48, 164, 108) }
        val yHigh = yOf(min(180f, yMax))
        val yLow = yOf(max(70f, yMin))
        canvas.drawRect(padL, yHigh, padL + plotW, yLow, band)

        val line = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(58, 58, 60)
            strokeWidth = 5f
            style = Paint.Style.STROKE
        }
        val path = Path()
        points.forEachIndexed { i, p ->
            val x = xOf(p.atMs)
            val y = yOf(p.mgdl)
            if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }
        canvas.drawPath(path, line)

        val tick = Paint(Paint.ANTI_ALIAS_FLAG).apply { strokeWidth = 3f }
        val labelPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            textSize = 24f
            color = Color.rgb(60, 60, 60)
        }
        markers.forEach { m ->
            if (m.atMs !in t0..t1) return@forEach
            val x = xOf(m.atMs)
            tick.color = m.color
            canvas.drawLine(x, padT, x, padT + plotH, tick)
            canvas.drawText(m.label, x + 6f, padT + 28f, labelPaint)
        }
        return bitmap
    }
}
