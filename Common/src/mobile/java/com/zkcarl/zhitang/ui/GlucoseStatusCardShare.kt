package com.zkcarl.zhitang.ui

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Typeface
import android.text.format.DateUtils
import androidx.core.content.FileProvider
import androidx.core.content.res.ResourcesCompat
import java.io.File
import java.io.FileOutputStream
import com.zkcarl.zhitang.GlucoseValueTone
import com.zkcarl.zhitang.Natives
import com.zkcarl.zhitang.R
import com.zkcarl.zhitang.logic.TrendEngine

/**
 * One-tap 「当前状态卡」: large Inter reading + traffic colour + relative time +
 * disclaimer, shared as a PNG for WeChat. Not the weekly clinic long-image.
 */
object GlucoseStatusCardShare {
    private const val WIDTH = 1080
    private const val HEIGHT = 1350

    /** Payload for the Compose 落版 dialog before the system share sheet. */
    data class Pending(
        val primaryText: String,
        val ageLabel: String,
        val valueColorArgb: Int,
        val rateMgdlPerMin: Float,
        val readingMillis: Long,
        val isMmol: Boolean,
        val primaryValue: Float,
    )

    fun pending(
        context: Context,
        primaryText: String,
        rateMgdlPerMin: Float,
        readingMillis: Long,
        isMmol: Boolean,
        primaryValue: Float,
    ): Pending {
        val night = false
        val valueColor = GlucoseValueTone.valueColorArgb(
            primaryValue,
            night,
            isMmol,
            Natives.targetlow(),
            Natives.targethigh(),
            Natives.alarmverylow(),
            Natives.alarmveryhigh(),
            0xFF1C1C1E.toInt(),
        )
        val age = if (readingMillis > 0L) {
            DateUtils.getRelativeTimeSpanString(
                readingMillis,
                System.currentTimeMillis(),
                DateUtils.MINUTE_IN_MILLIS,
            ).toString()
        } else {
            ""
        }
        return Pending(
            primaryText = primaryText,
            ageLabel = age,
            valueColorArgb = valueColor,
            rateMgdlPerMin = rateMgdlPerMin,
            readingMillis = readingMillis,
            isMmol = isMmol,
            primaryValue = primaryValue,
        )
    }

    fun share(
        context: Context,
        primaryText: String,
        rateMgdlPerMin: Float,
        readingMillis: Long,
        isMmol: Boolean,
        primaryValue: Float,
    ) {
        val bitmap = render(context, primaryText, rateMgdlPerMin, readingMillis, isMmol, primaryValue)
        val dir = File(context.cacheDir, "exports").apply { mkdirs() }
        dir.listFiles { f -> f.name.startsWith("zhitang-status-") }?.forEach { it.delete() }
        val file = File(dir, "zhitang-status-${System.currentTimeMillis()}.png")
        FileOutputStream(file).use { out -> bitmap.compress(Bitmap.CompressFormat.PNG, 100, out) }
        bitmap.recycle()
        val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
        context.startActivity(
            Intent.createChooser(
                Intent(Intent.ACTION_SEND).apply {
                    type = "image/png"
                    putExtra(Intent.EXTRA_STREAM, uri)
                    putExtra(Intent.EXTRA_TEXT, context.getString(R.string.share_glucose_status_disclaimer))
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                },
                context.getString(R.string.share_glucose_status),
            ),
        )
    }

    private fun render(
        context: Context,
        primaryText: String,
        rateMgdlPerMin: Float,
        readingMillis: Long,
        isMmol: Boolean,
        primaryValue: Float,
    ): Bitmap {
        val bitmap = Bitmap.createBitmap(WIDTH, HEIGHT, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        canvas.drawColor(0xFFF7F6F3.toInt())

        val night = false
        val valueColor = GlucoseValueTone.valueColorArgb(
            primaryValue,
            night,
            isMmol,
            Natives.targetlow(),
            Natives.targethigh(),
            Natives.alarmverylow(),
            Natives.alarmveryhigh(),
            0xFF1C1C1E.toInt(),
        )

        val inter = runCatching { ResourcesCompat.getFont(context, R.font.inter_var) }.getOrNull()
            ?: Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)

        val valuePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = valueColor
            textSize = 168f
            typeface = Typeface.create(inter, Typeface.BOLD)
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText(primaryText, WIDTH / 2f, HEIGHT * 0.42f, valuePaint)

        val age = if (readingMillis > 0L) {
            DateUtils.getRelativeTimeSpanString(
                readingMillis,
                System.currentTimeMillis(),
                DateUtils.MINUTE_IN_MILLIS,
            ).toString()
        } else {
            ""
        }
        val metaPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = 0x991C1C1E.toInt()
            textSize = 42f
            typeface = inter
            textAlign = Paint.Align.CENTER
        }
        val trend = TrendEngine.stateFor(rateMgdlPerMin)
        val meta = buildString {
            append(age)
            if (age.isNotEmpty()) append("  ·  ")
            append(trend.name.replace('_', ' ').lowercase().replaceFirstChar { it.titlecase() })
        }
        canvas.drawText(meta, WIDTH / 2f, HEIGHT * 0.52f, metaPaint)

        val brandPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = 0xFF1C1C1E.toInt()
            textSize = 54f
            typeface = Typeface.create(inter, Typeface.BOLD)
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText(context.getString(R.string.app_name), WIDTH / 2f, HEIGHT * 0.22f, brandPaint)

        val discPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = 0x661C1C1E.toInt()
            textSize = 34f
            typeface = inter
            textAlign = Paint.Align.CENTER
        }
        val disclaimer = context.getString(R.string.share_glucose_status_disclaimer)
        val lines = wrap(disclaimer, discPaint, WIDTH - 160f)
        var y = HEIGHT * 0.82f
        lines.forEach { line ->
            canvas.drawText(line, WIDTH / 2f, y, discPaint)
            y += discPaint.textSize * 1.35f
        }
        return bitmap
    }

    private fun wrap(text: String, paint: Paint, maxWidth: Float): List<String> {
        if (paint.measureText(text) <= maxWidth) return listOf(text)
        val lines = mutableListOf<String>()
        var current = StringBuilder()
        for (ch in text) {
            val candidate = current.toString() + ch
            if (paint.measureText(candidate) <= maxWidth) {
                current.append(ch)
            } else {
                if (current.isNotEmpty()) lines += current.toString()
                current = StringBuilder().append(ch)
            }
        }
        if (current.isNotEmpty()) lines += current.toString()
        return lines.ifEmpty { listOf(text) }
    }
}
