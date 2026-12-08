@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "LocalVariableName")

package com.zkcarl.zhitang.drivers.sibionics.v115gclip

internal data class ExactV115GClipResult(
    val initialSensitivity: Float,
    val activeSensitivity: Float,
    val compensationSize: Float,
    val calibrationBaseline: Float,
)

/**
 * Generated managed port of v1.1.5G's Clipping_filter/adjustment_range/
 * Calibration_baseline trio.  The three byte arrays intentionally preserve the
 * recovered native layout; do not replace them with field-by-field state.
 */
internal class ExactV115GClip {
    private val clip = Ptr(ByteArray(CLIP_SIZE))
    private val adjustment = Ptr(ByteArray(ADJUSTMENT_SIZE))
    private val calibration = Ptr(ByteArray(CALIBRATION_SIZE))

    init {
        initClipContext(clip)
        initCalibrationContext(calibration)
    }

    val initialSensitivity: Float get() = readF32(clip.plus(0x20c)).toFloat()
    val activeSensitivity: Float get() = readF32(clip.plus(0x208)).toFloat()
    val compensationSize: Float get() = readF32(clip.plus(0x250)).toFloat()
    val calibrationBaseline: Float get() = readF32(clip.plus(0x008)).toFloat()

    /** Raw little-endian clipping-context reads for ExactV115G's base branch. */
    internal fun floatAt(offset: Int): Float {
        require(offset in 0..CLIP_SIZE - 4) { "clip float offset out of range: $offset" }
        return readF32(clip.plus(offset)).toFloat()
    }

    internal fun intAt(offset: Int): Int {
        require(offset in 0..CLIP_SIZE - 4) { "clip int offset out of range: $offset" }
        return readI32(clip.plus(offset))
    }

    fun state(): ExactV115GClipResult = ExactV115GClipResult(
        initialSensitivity = initialSensitivity,
        activeSensitivity = activeSensitivity,
        compensationSize = compensationSize,
        calibrationBaseline = calibrationBaseline,
    )

    fun update(
        adjusted: Float,
        filter1: Float,
        filter2: Float,
        filter3: Float,
        filter4: Float,
        filter5: Float,
        tempRunningM20: Float,
        tempUpAverage: Float,
        tempDownAverage: Float,
        base: Float,
        stageCount: Int,
    ): ExactV115GClipResult {
        Clipping_filter(
            clip, adjustment, calibration,
            adjusted.toDouble(), filter1.toDouble(), filter2.toDouble(),
            filter3.toDouble(), filter4.toDouble(), filter5.toDouble(),
            tempRunningM20.toDouble(), tempUpAverage.toDouble(), tempDownAverage.toDouble(),
            base.toDouble(), stageCount,
        )
        return state()
    }

    /** Versioned raw state; restore() validates before modifying any context. */
    fun snapshot(): ByteArray {
        val out = ByteArray(SNAPSHOT_SIZE)
        val header = Ptr(out)
        writeI32(header.plus(0), SNAPSHOT_MAGIC)
        writeI32(header.plus(4), SNAPSHOT_VERSION)
        writeI32(header.plus(8), CLIP_SIZE)
        writeI32(header.plus(12), ADJUSTMENT_SIZE)
        writeI32(header.plus(16), CALIBRATION_SIZE)
        clip.bytes.copyInto(out, HEADER_SIZE)
        adjustment.bytes.copyInto(out, HEADER_SIZE + CLIP_SIZE)
        calibration.bytes.copyInto(out, HEADER_SIZE + CLIP_SIZE + ADJUSTMENT_SIZE)
        return out
    }

    fun restore(snapshot: ByteArray): Boolean {
        if (snapshot.size != SNAPSHOT_SIZE) return false
        val header = Ptr(snapshot)
        if (
            readI32(header.plus(0)) != SNAPSHOT_MAGIC ||
            readI32(header.plus(4)) != SNAPSHOT_VERSION ||
            readI32(header.plus(8)) != CLIP_SIZE ||
            readI32(header.plus(12)) != ADJUSTMENT_SIZE ||
            readI32(header.plus(16)) != CALIBRATION_SIZE
        ) return false
        // All checks complete: each copy is now in-bounds, so state changes together.
        snapshot.copyInto(clip.bytes, 0, HEADER_SIZE, HEADER_SIZE + CLIP_SIZE)
        snapshot.copyInto(adjustment.bytes, 0, HEADER_SIZE + CLIP_SIZE, HEADER_SIZE + CLIP_SIZE + ADJUSTMENT_SIZE)
        snapshot.copyInto(calibration.bytes, 0, HEADER_SIZE + CLIP_SIZE + ADJUSTMENT_SIZE, SNAPSHOT_SIZE)
        return true
    }

    companion object {
        private const val CLIP_SIZE = 0x4e4
        private const val ADJUSTMENT_SIZE = 0x400
        private const val CALIBRATION_SIZE = 0x4c
        private const val HEADER_SIZE = 20
        private const val SNAPSHOT_SIZE = HEADER_SIZE + CLIP_SIZE + ADJUSTMENT_SIZE + CALIBRATION_SIZE
        private const val SNAPSHOT_MAGIC = 0x53434c50 // "SCLP" little-endian raw marker
        private const val SNAPSHOT_VERSION = 2
    }
}
