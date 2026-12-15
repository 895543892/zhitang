package com.zkcarl.zhitang

import java.io.File
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * The collapse setting's text is translated into a dozen locales by hand. These guard what a
 * translator can silently break: the format argument the summary lines depend on.
 *
 * There used to be a note here explaining that the xDrip/xInfuus loop feed is exempt from
 * collapse. It no longer is (see ExchangeOutputPolicy's LOOP_FEED destination), so the note was
 * removed from every locale rather than left behind making a claim that is no longer true.
 */
class DataSmoothingStringsTests {
    private val resDir = listOf("src/main/res", "Common/src/main/res").map(::File).first { it.isDirectory }

    /** Shipping locales after the 1.2.x Chinese-first trim (default + zh). */
    private fun localeDirs(): List<File> =
        resDir.listFiles { f -> f.isDirectory && (f.name == "values" || f.name == "values-zh") }!!
            .sortedBy { it.name }

    private fun loadStrings(dir: File): Map<String, String> {
        val out = linkedMapOf<String, String>()
        dir.listFiles { f -> f.isFile && f.name.startsWith("strings") && f.name.endsWith(".xml") }
            ?.sortedBy { it.name }
            ?.forEach { file ->
                Regex("""<string name="([^"]+)"[^>]*>(.*?)</string>""", RegexOption.DOT_MATCHES_ALL)
                    .findAll(file.readText())
                    .forEach { m -> out.putIfAbsent(m.groupValues[1], m.groupValues[2]) }
            }
        return out
    }

    @Test
    fun noLocaleStillHasTheRetiredLoopFeedNote() {
        for (dir in localeDirs()) {
            assertTrue(
                "${dir.name}: data_smoothing_collapse_loop_note should have been removed",
                loadStrings(dir)["data_smoothing_collapse_loop_note"] == null
            )
        }
    }

    @Test
    fun theIntervalIsFilledInByEveryLocaleThatTranslatesTheSummaryLines() {
        val checked = ArrayList<String>()
        for (dir in localeDirs()) {
            val strings = loadStrings(dir)
            val match = strings["data_smoothing_collapse_desc_match"]
            val capped = strings["data_smoothing_collapse_desc_capped"]
            match?.let { assertTrue("${dir.name}: _desc_match lost its %1\$d", it.contains("%1\$d")) }
            capped?.let { assertTrue("${dir.name}: _desc_capped lost its %1\$d", it.contains("%1\$d")) }
            checked += dir.name
        }
        assertTrue("expected default + zh locales, got $checked", checked.containsAll(listOf("values", "values-zh")))
    }

    @Test
    fun noLocaleStillShowsTheSummaryLinesInEnglish() {
        val english = listOf(
            "data_smoothing_collapse_desc_match",
            "data_smoothing_collapse_desc_capped",
            "data_smoothing_collapse_summary_format",
        ).associateWith { loadStrings(File(resDir, "values"))[it] }
        for (dir in localeDirs().filter { it.name != "values" }) {
            val strings = loadStrings(dir)
            for ((key, en) in english) {
                val translated = strings[key] ?: continue
                assertTrue("${dir.name}: $key is still the English text", translated != en)
            }
        }
    }
}
