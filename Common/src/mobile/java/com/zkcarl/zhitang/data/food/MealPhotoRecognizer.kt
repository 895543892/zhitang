package com.zkcarl.zhitang.data.food

import org.json.JSONArray
import org.json.JSONObject
import com.zkcarl.zhitang.Log
import java.io.ByteArrayOutputStream
import java.net.HttpURLConnection
import java.net.URL
import java.util.UUID
import android.util.Base64

/**
 * Turns a compressed meal photo into a multi-dish draft. Implementations must not
 * keep the image after returning.
 */
fun interface MealPhotoRecognizer {
    fun recognize(jpegBytes: ByteArray, locale: String): MealPhotoResult
}

/** Local multi-dish sample so the flow can be tried without a cloud key. */
object DemoMealPhotoRecognizer : MealPhotoRecognizer {
    override fun recognize(jpegBytes: ByteArray, locale: String): MealPhotoResult {
        val salt = jpegBytes.size % 3
        val items = listOf(
            MealPhotoItem(
                id = "demo-rice",
                name = "白米饭",
                grams = 150f + salt * 10f,
                carbsGrams = 39f + salt * 2f,
                proteinGrams = 4f,
                fatGrams = 0.5f,
                confidence = 0.92f,
                role = MealPhotoRole.STAPLE,
            ),
            MealPhotoItem(
                id = "demo-stirfry",
                name = "青椒肉丝",
                grams = 200f,
                carbsGrams = 12f,
                proteinGrams = 18f,
                fatGrams = 10f,
                confidence = 0.78f,
                role = MealPhotoRole.DISH,
            ),
            MealPhotoItem(
                id = "demo-soup",
                name = "番茄蛋汤",
                grams = 250f,
                carbsGrams = 8f,
                proteinGrams = 6f,
                fatGrams = 4f,
                confidence = 0.61f,
                role = MealPhotoRole.SOUP,
            ),
            MealPhotoItem(
                id = "demo-drink",
                name = "可乐",
                grams = 330f,
                carbsGrams = 35f,
                proteinGrams = 0f,
                fatGrams = 0f,
                confidence = 0.35f,
                role = MealPhotoRole.DRINK,
            ),
        )
        return MealPhotoResult.Ok(
            MealPhotoDraft(
                items = MealPhotoDraftMath.sortItems(items),
                mealHint = "家常午餐",
                requestId = "demo-${UUID.randomUUID()}",
                source = MealPhotoSource.DEMO,
            ),
        )
    }
}

/**
 * POSTs JPEG bytes to a Zhitang-shaped endpoint:
 * `{ "image_jpeg_base64", "locale", "max_items" }` →
 * `{ "meal_hint", "request_id", "items":[{name,grams,carbs_g,protein_g,fat_g,confidence,role}] }`.
 */
class HttpMealPhotoRecognizer(
    private val endpointUrl: String,
    private val connectTimeoutMs: Int = 8_000,
    private val readTimeoutMs: Int = 25_000,
) : MealPhotoRecognizer {
    override fun recognize(jpegBytes: ByteArray, locale: String): MealPhotoResult {
        if (endpointUrl.isBlank()) {
            return MealPhotoResult.Failed("未配置识别地址")
        }
        var connection: HttpURLConnection? = null
        return try {
            val body = JSONObject()
                .put("image_jpeg_base64", Base64.encodeToString(jpegBytes, Base64.NO_WRAP))
                .put("locale", locale)
                .put("max_items", 12)
                .toString()
            connection = (URL(endpointUrl).openConnection() as HttpURLConnection).apply {
                requestMethod = "POST"
                connectTimeout = connectTimeoutMs
                readTimeout = readTimeoutMs
                doOutput = true
                setRequestProperty("Content-Type", "application/json; charset=utf-8")
                setRequestProperty("Accept", "application/json")
            }
            connection.outputStream.use { out ->
                out.write(body.toByteArray(Charsets.UTF_8))
            }
            val code = connection.responseCode
            val stream = if (code in 200..299) connection.inputStream else connection.errorStream
            val text = stream?.readCapped() ?: ""
            if (code !in 200..299) {
                return MealPhotoResult.Failed("HTTP $code")
            }
            MealPhotoJson.parse(text)?.let { MealPhotoResult.Ok(it.copy(source = MealPhotoSource.CLOUD)) }
                ?: MealPhotoResult.Failed("识别结果无法解析")
        } catch (t: Throwable) {
            Log.stack(TAG, "recognize", t)
            MealPhotoResult.Failed(t.message)
        } finally {
            runCatching { connection?.disconnect() }
        }
    }

    private fun java.io.InputStream.readCapped(): String = use { stream ->
        val buffer = ByteArrayOutputStream()
        val chunk = ByteArray(8 * 1024)
        var total = 0
        while (true) {
            val read = stream.read(chunk)
            if (read < 0) break
            total += read
            if (total > MAX_BODY_BYTES) break
            buffer.write(chunk, 0, read)
        }
        buffer.toString(Charsets.UTF_8.name())
    }

    companion object {
        private const val TAG = "MealPhotoHttp"
        private const val MAX_BODY_BYTES = 512 * 1024
    }
}

object MealPhotoJson {
    fun parse(text: String): MealPhotoDraft? = runCatching {
        val root = JSONObject(text)
        val array = root.optJSONArray("items") ?: JSONArray()
        val items = buildList {
            for (i in 0 until array.length()) {
                val obj = array.optJSONObject(i) ?: continue
                val name = obj.optString("name").trim()
                val grams = obj.optDouble("grams", Double.NaN).toFloat()
                val carbs = obj.optDouble("carbs_g", Double.NaN).toFloat()
                if (name.isEmpty() || !grams.isFinite() || grams <= 0f || !carbs.isFinite() || carbs < 0f) {
                    continue
                }
                val confidence = obj.optDouble("confidence", 1.0).toFloat().coerceIn(0f, 1f)
                add(
                    MealPhotoItem(
                        id = obj.optString("id").ifBlank { "item-$i" },
                        name = name,
                        grams = grams,
                        carbsGrams = carbs,
                        proteinGrams = obj.optDouble("protein_g").takeIf { !it.isNaN() }?.toFloat(),
                        fatGrams = obj.optDouble("fat_g").takeIf { !it.isNaN() }?.toFloat(),
                        confidence = confidence,
                        role = roleOf(obj.optString("role")),
                        selected = confidence >= MealPhotoItem.DEFAULT_SELECT_CONFIDENCE,
                    ),
                )
            }
        }
        if (items.isEmpty()) return null
        MealPhotoDraft(
            items = MealPhotoDraftMath.sortItems(items),
            mealHint = root.optString("meal_hint").takeIf { it.isNotBlank() },
            requestId = root.optString("request_id").takeIf { it.isNotBlank() },
            source = MealPhotoSource.CLOUD,
        )
    }.getOrNull()

    private fun roleOf(raw: String): MealPhotoRole = when (raw.trim().lowercase()) {
        "staple" -> MealPhotoRole.STAPLE
        "soup" -> MealPhotoRole.SOUP
        "drink" -> MealPhotoRole.DRINK
        "other" -> MealPhotoRole.OTHER
        else -> MealPhotoRole.DISH
    }
}

object MealPhotoRecognizers {
    fun forEndpoint(endpointUrl: String?): MealPhotoRecognizer {
        val url = endpointUrl?.trim().orEmpty()
        return if (url.startsWith("https://") || url.startsWith("http://")) {
            HttpMealPhotoRecognizer(url)
        } else {
            DemoMealPhotoRecognizer
        }
    }
}
