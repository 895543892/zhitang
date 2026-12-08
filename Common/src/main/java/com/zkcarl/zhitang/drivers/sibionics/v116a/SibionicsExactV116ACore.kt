@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "LocalVariableName")

package com.zkcarl.zhitang.drivers.sibionics.v116a

import com.zkcarl.zhitang.drivers.sibionics.SibionicsChemicalSignal
import com.zkcarl.zhitang.drivers.sibionics.SibionicsSensorObservation


/** Exact managed port of the proprietary Sibionics Algorithm V1.1.6A state machine. */
internal class SibionicsExactV116ACore(decodedSensitivity: Float = 1.27f) {
    private var decodedSensitivity = decodedSensitivity
    private var context = newContext(decodedSensitivity)

    var latestChemicalSignal: SibionicsChemicalSignal? = null
        private set

    /**
     * Vendor sensor-state observation on the absolute glucose scale.
     *
     * The V1.1.6A pipeline has the same shape as V1.1.5G:
     *
     * ```
     *   ESA_Compensate(ctx+0x538, adjusted, ctx[0x510]) -> adjusted + mean(five compensations)
     *   Regular_deconvolution(ctx+0x858, esaOutput)
     * ```
     *
     * The ESA output *is* the calibrated observation — sensor-state
     * compensation applied, deconvolution not yet — and the deconvolution
     * stores its own input at offset 0xf0 of its context, so it can be read
     * back at `ctx + 0x858 + 0xf0` without re-deriving `adjusted`.
     *
     * That slot is only *written* on the vendor's five-sample correction
     * stage, so reading it directly gives a sample-and-held value that stands
     * still for four minutes and then jumps — it moved on 1 minute in 5, and
     * hid every turning point for up to four minutes. The front end behind it
     * runs every minute, so this republishes the held sensor-state terms
     * against the current one-minute chemical signal, exactly as V1.1.5G's
     * core does with `heldBase`/`heldEsaCompensation`. Within a stage the
     * vendor's own arithmetic is `chemical` plus a constant, so carrying that
     * constant is the identity, not an approximation.
     */
    var latestSensorObservation: SibionicsSensorObservation? = null
        private set

    /**
     * `esaOutput - chemical` as captured on the most recent correction stage:
     * the vendor's sensitivity/base/ESA sensor-state terms collapsed into the
     * one constant that separates the two within a stage.
     */
    private var heldCalibrationOffsetMmol = 0f

    /** Raw bits of the last ESA output seen, used to detect a stage refresh. */
    private var lastStageEsaBits = 0L

    /** False until the first correction stage has produced sensor-state terms. */
    private var hasStageState = false

    fun configure(value: Float) {
        val normalized = value.takeIf { it.isFinite() } ?: 1.27f
        if (normalized.toRawBits() == decodedSensitivity.toRawBits()) return
        decodedSensitivity = normalized
        reset()
    }

    fun reset() {
        context = newContext(decodedSensitivity)
        latestChemicalSignal = null
        latestSensorObservation = null
        heldCalibrationOffsetMmol = 0f
        lastStageEsaBits = 0L
        hasStageState = false
    }

    fun process(rawMmol: Float, temperatureC: Float, index: Int): Float? {
        if (!rawMmol.isFinite() || rawMmol <= 0f || !temperatureC.isFinite() || index < 1) {
            latestChemicalSignal = null
            latestSensorObservation = null
            return null
        }
        val trend = Ptr(ByteArray(4))
        val output = algorithm_convert_process(
            Ptr(context), rawMmol.toDouble(), temperatureC.toDouble(), 0.0,
            index, trend, 4.4, 11.1,
        ).toFloat()
        val pointer = Ptr(context)
        val filtered = readF32(pointer.plus(0x158)).toFloat()
        val averageTemperature = readF32(pointer.plus(0x9a0)).toFloat()
        val compensated = temperatureCompensatedValue(filtered, averageTemperature)
        val activeSensitivity = readF32(pointer.plus(0xdc)).toFloat()
        val qualityFlags = readI32(pointer.plus(0x34))
        val chemical = if (activeSensitivity.isFinite() && activeSensitivity > 0f) {
            (compensated / activeSensitivity).coerceAtLeast(0f)
        } else {
            Float.NaN
        }
        latestChemicalSignal = SibionicsChemicalSignal(
            mmol = chemical,
            qualityFlags = qualityFlags,
        )
        publishSensorObservation(pointer, chemical, activeSensitivity, qualityFlags, index)
        return output.takeIf { it.isFinite() && it > 0f }
    }

    private fun publishSensorObservation(
        pointer: Ptr,
        chemical: Float,
        activeSensitivity: Float,
        qualityFlags: Int,
        index: Int,
    ) {
        // Last value handed to the deconvolution, i.e. the ESA output. This
        // slot only changes on a correction stage; the minutes in between must
        // reuse its sensor-state terms rather than its stale absolute value.
        val stageEsa = readF64(pointer.plus(DECONVOLUTION_INPUT_OFFSET))
        val stageEsaBits = stageEsa.toRawBits()
        val stageCalibrated = stageEsa.toFloat()
        if (stageEsaBits != lastStageEsaBits &&
            stageCalibrated.isFinite() && stageCalibrated > 0f && chemical.isFinite()
        ) {
            lastStageEsaBits = stageEsaBits
            heldCalibrationOffsetMmol = stageCalibrated - chemical
            hasStageState = true
        }
        if (!hasStageState || !chemical.isFinite() ||
            !activeSensitivity.isFinite() || activeSensitivity <= 0f
        ) {
            latestSensorObservation = null
            return
        }
        val calibrated = chemical + heldCalibrationOffsetMmol
        if (!calibrated.isFinite() || calibrated <= 0f) {
            latestSensorObservation = null
            return
        }
        var compensationSum = 0f
        for (slot in 0 until ESA_BUFFER_SLOTS) {
            compensationSum += readF32(pointer.plus(ESA_BUFFER_OFFSET + slot * 4)).toFloat()
        }
        latestSensorObservation = SibionicsSensorObservation(
            calibratedMmol = calibrated,
            chemicalMmol = chemical,
            sensorStateCompensationMmol = compensationSum / ESA_BUFFER_SLOTS,
            qualityFlags = qualityFlags,
            factorySensitivity = changeV116Sensitivity(decodedSensitivity).toFloat(),
            activeSensitivity = activeSensitivity,
            sensorAgeMinutes = index,
            family = FAMILY_V116A,
        )
    }

    private fun temperatureCompensatedValue(input: Float, averageTemperature: Float): Float {
        if (!input.isFinite() || !averageTemperature.isFinite()) return Float.NaN
        val x = averageTemperature.toDouble()
        val polynomial =
            x * -0.03786363 +
                x * x * -0.7637396454811096 +
                Math.pow(x, 3.0) * 0.061271119862794876 +
                Math.pow(x, 4.0) * -0.0019132299348711967 +
                Math.pow(x, 5.0) * 0.00002677628435776569 +
                Math.pow(x, 6.0) * -0.00000013804908860493015 +
                65.21018525
        return ((input - 0.5) * (34.2 - polynomial) * 0.04 + input).toFloat()
    }

    fun snapshot(): ByteArray {
        val output = ByteArray(HEADER_SIZE + context.size + HELD_STATE_SIZE)
        val header = Ptr(output)
        writeI32(header, SNAPSHOT_MAGIC)
        writeI32(header.plus(4), SNAPSHOT_VERSION)
        writeI32(header.plus(8), decodedSensitivity.toRawBits())
        context.copyInto(output, HEADER_SIZE)
        val held = Ptr(output).plus(HEADER_SIZE + context.size)
        writeI32(held, heldCalibrationOffsetMmol.toRawBits())
        writeI64(held.plus(4), lastStageEsaBits)
        writeI32(held.plus(12), if (hasStageState) 1 else 0)
        return output
    }

    internal fun stateHash(): String {
        var hash = 1469598103934665603L
        context.forEach { byte ->
            hash = hash xor (byte.toLong() and 0xffL)
            hash *= 1099511628211L
        }
        return "%016x".format(hash)
    }

    fun restore(snapshot: ByteArray?): Boolean {
        if (snapshot == null || snapshot.size < HEADER_SIZE) return false
        val header = Ptr(snapshot)
        if (readI32(header) != SNAPSHOT_MAGIC) return false
        val version = readI32(header.plus(4))
        val expectedSize = when (version) {
            SNAPSHOT_VERSION -> HEADER_SIZE + CONTEXT_SIZE + HELD_STATE_SIZE
            CONTEXT_ONLY_SNAPSHOT_VERSION -> HEADER_SIZE + CONTEXT_SIZE
            else -> return false
        }
        if (snapshot.size != expectedSize) return false
        if (readI32(header.plus(8)) != decodedSensitivity.toRawBits()) return false
        context = snapshot.copyOfRange(HEADER_SIZE, HEADER_SIZE + CONTEXT_SIZE)
        if (version == SNAPSHOT_VERSION) {
            val held = Ptr(snapshot).plus(HEADER_SIZE + CONTEXT_SIZE)
            heldCalibrationOffsetMmol = Float.fromBits(readI32(held))
            lastStageEsaBits = readI64(held.plus(4))
            hasStageState = readI32(held.plus(12)) != 0
        } else {
            // A 1.1.x checkpoint has no held stage terms. The exact context is
            // complete, so the stock output continues unchanged; the observation
            // waits for the next stage refresh instead of latching the current
            // slot mid-stage (the five-minute sample-and-hold trap).
            heldCalibrationOffsetMmol = 0f
            lastStageEsaBits = readF64(Ptr(context).plus(DECONVOLUTION_INPUT_OFFSET)).toRawBits()
            hasStageState = false
        }
        latestChemicalSignal = null
        latestSensorObservation = null
        return true
    }

    private companion object {
        private const val CONTEXT_SIZE = 0x9ac
        const val FAMILY_V116A = 116

        private const val SNAPSHOT_MAGIC = 0x5331_3136

        /**
         * 2 adds the held sensor-state terms. A version-1 snapshot still restores
         * its exact context; see [restore].
         */
        private const val SNAPSHOT_VERSION = 2
        /** Written by 1.1.x: header and exact context, no held stage terms. */
        private const val CONTEXT_ONLY_SNAPSHOT_VERSION = 1
        private const val HEADER_SIZE = 12

        /** offset (f32) + last ESA bits (i64) + hasStageState (i32). */
        private const val HELD_STATE_SIZE = 16

        /** ESA_Compensate's five-slot compensation history: ctx + 0x538, four bytes per slot. */
        private const val ESA_BUFFER_OFFSET = 0x538
        private const val ESA_BUFFER_SLOTS = 5

        /** Regular_deconvolution stores its input at 0xf0 of its own context at ctx + 0x858. */
        private const val DECONVOLUTION_INPUT_OFFSET = 0x858 + 0xf0

        private fun newContext(decodedSensitivity: Float): ByteArray {
            val template = V116_TEMPLATE_HEX
            check(template.length == CONTEXT_SIZE * 2)
            val bytes = ByteArray(CONTEXT_SIZE) { index ->
                template.substring(index * 2, index * 2 + 2).toInt(16).toByte()
            }
            writeF32(Ptr(bytes).plus(0xdc), changeV116Sensitivity(decodedSensitivity).toDouble())
            return bytes
        }
    }
}
