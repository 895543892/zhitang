package com.zkcarl.zhitang.data.food

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.ImageDecoder
import android.net.Uri
import android.os.Build
import java.io.ByteArrayOutputStream
import kotlin.math.max

/** Compresses a gallery / camera image into a small JPEG for cloud recognition. */
object MealPhotoImage {
    const val MAX_EDGE_PX = 512
    const val JPEG_QUALITY = 80
    private const val MAX_BYTES = 800 * 1024

    fun compress(context: Context, uri: Uri): ByteArray? = runCatching {
        val bitmap = decode(context, uri) ?: return null
        try {
            encode(bitmap)
        } finally {
            bitmap.recycle()
        }
    }.getOrNull()

    fun compress(bitmap: Bitmap): ByteArray {
        val scaled = scaleDown(bitmap)
        return try {
            encodeKeeping(scaled)
        } finally {
            if (scaled !== bitmap) scaled.recycle()
        }
    }

    private fun decode(context: Context, uri: Uri): Bitmap? {
        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        context.contentResolver.openInputStream(uri)?.use { input ->
            // Bounds-only decode always returns a null bitmap; that is expected.
            BitmapFactory.decodeStream(input, null, bounds)
        }
        if (bounds.outWidth > 0 && bounds.outHeight > 0) {
            val options = BitmapFactory.Options().apply {
                inSampleSize = sampleSize(bounds.outWidth, bounds.outHeight)
                inPreferredConfig = Bitmap.Config.ARGB_8888
            }
            val bitmap = context.contentResolver.openInputStream(uri)?.use { input ->
                BitmapFactory.decodeStream(input, null, options)
            }
            if (bitmap != null) return bitmap
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            return runCatching {
                val source = ImageDecoder.createSource(context.contentResolver, uri)
                ImageDecoder.decodeBitmap(source) { decoder, info, _ ->
                    decoder.isMutableRequired = false
                    val longest = max(info.size.width, info.size.height)
                    if (longest > MAX_EDGE_PX * 2) {
                        val scale = (MAX_EDGE_PX * 2f) / longest
                        decoder.setTargetSize(
                            (info.size.width * scale).toInt().coerceAtLeast(1),
                            (info.size.height * scale).toInt().coerceAtLeast(1),
                        )
                    }
                }.copy(Bitmap.Config.ARGB_8888, false)
            }.getOrNull()
        }
        return null
    }

    private fun sampleSize(width: Int, height: Int): Int {
        val longest = max(width, height).coerceAtLeast(1)
        var sample = 1
        while (longest / sample > MAX_EDGE_PX * 2) sample *= 2
        return sample
    }

    private fun scaleDown(source: Bitmap): Bitmap {
        val longest = max(source.width, source.height)
        if (longest <= MAX_EDGE_PX) return source
        val scale = MAX_EDGE_PX.toFloat() / longest
        val w = (source.width * scale).toInt().coerceAtLeast(1)
        val h = (source.height * scale).toInt().coerceAtLeast(1)
        return Bitmap.createScaledBitmap(source, w, h, true)
    }

    private fun encode(bitmap: Bitmap): ByteArray {
        val scaled = scaleDown(bitmap)
        return try {
            encodeKeeping(scaled)
        } finally {
            if (scaled !== bitmap) scaled.recycle()
        }
    }

    private fun encodeKeeping(bitmap: Bitmap): ByteArray {
        var quality = JPEG_QUALITY
        var bytes: ByteArray
        do {
            val out = ByteArrayOutputStream()
            bitmap.compress(Bitmap.CompressFormat.JPEG, quality, out)
            bytes = out.toByteArray()
            quality -= 10
        } while (bytes.size > MAX_BYTES && quality >= 40)
        return bytes
    }
}
