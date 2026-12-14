package com.zkcarl.zhitang

object GlucoseValueParser {
    private val NUMBER_REGEX = Regex("""[-+]?\d+(?:[.,]\d+)?""")

    /**
     * Parse a whole numeric field that may use `,` as the decimal separator.
     * Prefer this over ad-hoc `trim().replace(',', '.').toFloatOrNull()` at UI/import call sites
     * (calibration, journal, food) so comma locales stay consistent.
     */
    @JvmStatic
    fun parseLocalizedFloat(text: String?): Float? {
        if (text == null) return null
        return text.trim().replace(',', '.').toFloatOrNull()
    }

    @JvmStatic
    fun parseFirst(text: String?): Float? {
        val token = NUMBER_REGEX.find(text.orEmpty())?.value ?: return null
        return parseLocalizedFloat(token)
    }

    @JvmStatic
    fun parseFirstOrZero(text: String?): Float = parseFirst(text) ?: 0f
}
