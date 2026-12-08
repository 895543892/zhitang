@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "LocalVariableName")

package com.zkcarl.zhitang.drivers.sibionics.v116a

internal const val V116_TEMPLATE_HEX = "0100000001000000414c474f524954484d2056312e312e364128323032355f30335f313729000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000976e9a3f000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000009a99993f0000003f17b7d1380000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000a04100000000000000000000000000000000000000000000dc420000000000000000000000000000c03f0000c842000020410000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000c841000020410000000000002041000000000000000000000000000000000000000000002041000020410000204100002041000000000000000000000000000000000000204100000000000020410000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000c84200000000000000000000000000000000000000000000000000000000000000000000c03f0000c03f000000000000000000004842000048420000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000c842000000000000000000002041000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000a041000000000000c8420000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000"

internal fun rf(p: Ptr, offset: Int): Float = readF32(p.plus(offset)).toFloat()
internal fun wf(p: Ptr, offset: Int, value: Float) = writeF32(p.plus(offset), value.toDouble())
internal fun ri(p: Ptr, offset: Int): Int = readI32(p.plus(offset))
internal fun wi(p: Ptr, offset: Int, value: Int) = writeI32(p.plus(offset), value)

internal fun Judgment_of_current_abnormality(p: Ptr, rawValue: Double, temperature: Double, index: Int): Int {
    if (p.bytes.isEmpty()) return 0
    val raw = rawValue.toFloat()
    val temp = temperature.toFloat()
    var flag = if (raw > 70f && index < 60) 1 else 0
    val previous = rf(p, 0x0c)
    val mean = (previous + raw) * 0.5f
    val a = previous - mean
    val b = raw - mean
    val variance = (a * a + b * b) * 0.5f
    wi(p, 0x04, flag)
    wf(p, 0x08, previous)
    wf(p, 0x0c, raw)
    wf(p, 0x10, variance)
    if (
        (kotlin.math.abs(rf(p, 0) - raw) > 3.5f && variance > 1f && index > 20 && flag == 0) ||
        (raw < 1f && index < 60) ||
        (raw.toDouble() <= 0.11 && index < 2880) ||
        (temp < 29f && raw.toDouble() <= 0.3 && index < 2880) ||
        (raw < 1f && index > 2879) ||
        (ri(p, 0x18) == 1 && rf(p, 0x1c) > 0f && index > 20 && rf(p, 0x1c) < raw)
    ) {
        flag = 1
        wi(p, 0x04, 1)
    }
    if (
        (rf(p, 0x1c) < raw && index > 20 && flag == 0) ||
        (index < 21 && raw < 10f && rf(p, 0x1c) < raw)
    ) wf(p, 0x1c, raw)
    wf(p, 0, raw)
    wi(p, 0x18, flag)
    return flag
}

internal fun Abnormal_Judgement(p: Ptr, rawValue: Double, temperature: Double, index: Int): Int {
    if (p.bytes.isEmpty()) return 0
    for (offset in 0..0x34 step 4) writeI32(p.plus(offset), readI32(p.plus(offset + 4)))
    val current = Judgment_of_current_abnormality(p.plus(0x44), rawValue, temperature, index)
    wf(p, 0x38, current.toFloat())
    wf(p, 0x3c, 0f)
    var abnormalCount = 0f
    if (index > 14) {
        for (offset in 0..0x34 step 4) if (rf(p, offset) == 1f) abnormalCount += 1f
        if (current == 1) abnormalCount += 1f
        wf(p, 0x3c, abnormalCount)
    }
    val zeroStreak = if (rawValue.toFloat() == 0f) ri(p, 0x40) + 1 else 0
    wi(p, 0x40, zeroStreak)
    var result = when {
        temperature.toFloat() < 10f -> 1
        temperature.toFloat() > 42f -> 2
        else -> 0
    }
    if (zeroStreak >= 2) return result or 0x10
    if (abnormalCount >= 7f) result = result or 0x20
    return result
}

internal fun Abnormal_Value_Correction(p: Ptr, sensitivity: Double, rawValue: Double, index: Int): Double {
    if (p.bytes.isEmpty()) return 0.0
    val raw = rawValue.toFloat()
    val old = FloatArray(19) { rf(p, 0x10 + it * 4) }
    for (i in old.indices) wf(p, 0x0c + i * 4, old[i])
    var result = raw
    if (index > 20) {
        val previous = rf(p, 0x08)
        val delta = raw - previous
        if (delta >= 1f && delta < 2f) {
            result = (previous + raw) * 0.5f
        } else if (delta <= -1f) {
            var average = old[0] + 0f
            for (i in 1 until old.size) average += old[i]
            average = (average + raw) / 20f
            result = when {
                average > previous -> previous - 0.5f
                average - raw < 3f && kotlin.math.abs(raw - rf(p, 0x04)) < 0.5f -> (average + raw) * 0.5f
                else -> average
            }
        } else if (delta >= 2f) {
            if (delta > 8f && raw >= 35f) {
                result = raw
            } else {
                var average = old[0] + 0f
                for (i in 1 until old.size) average += old[i]
                average = (average + raw) / 20f
                result = if (average < previous) previous + 0.3f else average
            }
        }
    }
    wf(p, 0x58, raw)
    wf(p, 0x04, raw)
    wf(p, 0x08, result)
    return result.toDouble()
}

internal fun Kalman_Filter(p: Ptr, measurementValue: Double, index: Int): Double {
    if (p.bytes.isEmpty()) return 0.0
    val measurement = measurementValue.toFloat()
    if (index <= 1) {
        wf(p, 0, measurement)
        return measurement.toDouble()
    }
    val state = rf(p, 0)
    val pMinus = rf(p, 0x18) + rf(p, 0x14)
    val gain = pMinus / (pMinus + rf(p, 0x10))
    wf(p, 0x08, pMinus)
    wf(p, 0x0c, gain)
    val next = gain * (measurement - state) + state
    wf(p, 0x04, state)
    wf(p, 0, next)
    wf(p, 0x18, pMinus * (1f - gain))
    return next.toDouble()
}

internal fun temperature_compensation(p: Ptr, temperatureValue: Double, inputValue: Double, index: Int): Double {
    val temperature = temperatureValue.toFloat()
    val input = inputValue.toFloat()
    val buffer = FloatArray(10) { rf(p, it * 4) }
    val lastAverage = rf(p, 0x28)
    for (i in 0 until 9) wf(p, i * 4, buffer[i + 1])

    val selectedTemperature = when {
        temperature >= 42f -> if (lastAverage.isFinite() && lastAverage in 10f..42f) lastAverage else 32.5f
        kotlin.math.abs(lastAverage - rf(p, 0x2c)) <= 5f -> maxOf(temperature, 10f)
        else -> 31.5f
    }
    wf(p, 0x24, selectedTemperature)
    wf(p, 0x28, rf(p, 0x2c))

    val average = if (index < 9) {
        if (!temperature.isFinite() || temperature < 10f || temperature > 42f) 32.5f else temperature
    } else {
        var total = buffer[1] + 0f
        for (i in 2..9) total += buffer[i]
        (total + selectedTemperature) / 10f
    }
    val runningSum = average + rf(p, 0x34)
    wf(p, 0x34, runningSum)
    wf(p, 0x2c, average)
    wf(p, 0x30, runningSum / (index + 1).toFloat())

    val x = average.toDouble()
    val polynomial = (
        Math.pow(x, 5.0) * 0.00002677628435776569 +
            Math.pow(x, 3.0) * 0.061271119862794876 +
            average * -0.03786363f +
            x * x * -0.7637396454811096 +
            Math.pow(x, 4.0) * -0.0019132299348711967 +
            Math.pow(x, 6.0) * -0.00000013804908860493015 +
            65.21018525
        ).toFloat()
    return ((input.toDouble() - 0.5) * (34.2 - polynomial.toDouble()) * 0.04 + input.toDouble()).toFloat().toDouble()
}

internal fun functionFilter(inputValue: Double, y: Ptr, x: Ptr, a: Ptr, b: Ptr, index: Int): Double {
    val input = inputValue.toFloat()
    if (index == 0) {
        val output = rf(b, 0) * input
        wf(y, 0, output)
        wf(x, 0, input)
        return output.toDouble()
    }
    if (index == 1) {
        val output = (rf(b, 0) * input + rf(b, 4) * rf(x, 0)) - rf(a, 4) * rf(y, 0)
        wf(y, 4, output)
        wf(x, 4, input)
        return output.toDouble()
    }
    val output = ((rf(b, 0) * input + rf(b, 4) * rf(x, 4) + rf(b, 8) * rf(x, 0)) -
        rf(a, 4) * rf(y, 4)) - rf(a, 8) * rf(y, 0)
    val previousX = rf(x, 4)
    wf(y, 8, output)
    wf(x, 4, input)
    wf(x, 0, previousX)
    wf(y, 0, rf(y, 4))
    wf(y, 4, output)
    return output.toDouble()
}

internal fun ESA_Compensate(p: Ptr, currentValue: Double, compensationValue: Double, index: Int): Double {
    val current = currentValue.toFloat()
    val compensation = compensationValue.toFloat()
    val a = rf(p, 4)
    val b = rf(p, 8)
    val c = rf(p, 0x0c)
    val d = rf(p, 0x10)
    wf(p, 0, a)
    wf(p, 4, b)
    wf(p, 8, c)
    wf(p, 0x0c, d)
    wf(p, 0x10, compensation)
    return ((a + 0f + b + c + d + compensation) / 5f + current).toDouble()
}

internal val V116_DECONVOLUTION = doubleArrayOf(
    0.212986954, -0.0156069197, -0.0116342456, -0.00867279838, -0.00646517451,
    -0.00481949149, -0.00359270964, -0.00267819938, -0.00199647318, -0.0014882767,
    -0.00110943843, -0.00082703048, -0.000616506464, -0.000459568035, -0.000342574398,
    -0.000255356686, -0.000190334098, -0.000141854993, -0.000105705658, -0.0000787440606,
    -0.0000586267495, -0.0000436051657, -0.0000323736611, -0.0000239560144, -0.0000176205797,
    -0.0000128166926, -0.00000912680852, -0.00000623020949, -0.0000038751286, -0.00000185686662,
)

internal fun Regular_deconvolution(p: Ptr, inputValue: Double, index: Int): Double {
    val input = inputValue.toFloat()
    for (offset in 0x08 until 0xf0 step 8) writeI64(p.plus(offset), readI64(p.plus(offset + 8)))
    writeF64(p.plus(0xf0), input.toDouble())
    var sum = 0f
    var offset = 0xf0
    for (coefficient in V116_DECONVOLUTION) {
        sum = (sum.toDouble() + readF64(p.plus(offset)) * coefficient).toFloat()
        offset -= 8
    }
    return if (input < 3.5f) input.toDouble() else (sum.toDouble() * if (input > 15f) 6.65 else 6.7).toFloat().toDouble()
}

internal fun Arrow_direction(p: Ptr, inputValue: Double, index: Int): Int {
    if (p.bytes.isEmpty()) return 0
    val rounded = ((inputValue.toFloat() * 10f + 0.5f).toInt() / 10f)
    val previousValue = rf(p, 0x0c)
    val delta = rounded - previousValue
    val absolute = kotlin.math.abs(delta.toDouble())
    wf(p, 0x08, rounded)
    var direction = when {
        absolute >= 0.3 -> {
            if (absolute < 0.55) {
                if (delta >= 0f) 1 else -1
            } else if (delta >= 0f) {
                val previous = ri(p, 4)
                if (Integer.compareUnsigned(previous - 1, 2) < 0) 2 else 1
            } else {
                val previous = ri(p, 4)
                if (Integer.compareUnsigned(previous, -2) < 0) -1 else -2
            }
        }
        rounded < 4.5f && absolute >= 0.1 -> if (delta >= 0f) 1 else -1
        else -> 0
    }
    wi(p, 0, direction)
    val downCount = if (delta < -0.1f) ri(p, 0x18) + 1 else 0
    wi(p, 0x18, downCount)
    var upCount = if (delta > 0.1f) ri(p, 0x14) + 1 else 0
    wi(p, 0x14, upCount)
    var steadyCount = if (direction == 0) ri(p, 0x1c) + 1 else 0
    wi(p, 0x1c, steadyCount)
    if (upCount >= 2 && direction == 0) {
        direction = 1
        wi(p, 0, 1)
    }
    if (downCount >= 2 && direction == 0) {
        direction = -1
        wi(p, 0, -1)
    }
    var previousDirection = ri(p, 4)
    var stable = ri(p, 0x20)
    if (steadyCount >= 2) {
        direction = when {
            previousDirection < -1 -> -1
            previousDirection > 1 -> 1
            else -> direction
        }
        wi(p, 0, direction)
    }
    if (previousDirection == direction) {
        stable += 1
    } else if (stable < 3) {
        stable = 0
        previousDirection = direction
    } else {
        direction = previousDirection
        wi(p, 0, direction)
        stable = 0
    }
    wi(p, 0x20, stable)
    if (index == 0) {
        direction = 5
        wi(p, 0, 5)
    }
    wi(p, 4, direction)
    wf(p, 0x0c, rounded)
    wf(p, 0x10, previousValue)
    return direction
}

internal fun changeV116Sensitivity(decodedValue: Float): Float {
    val decoded = decodedValue.toDouble()
    return when {
        decoded < 0.85 -> 1.35f
        decodedValue > 2.5f -> 1.45f
        decoded < 0.9 -> 0.93f
        decodedValue < 1f -> 1.02f
        decoded < 1.1 -> 1.12f
        decoded < 1.2 -> 1.22f
        else -> {
            val multiplier = when {
                decoded < 1.3 -> 0.95
                decoded < 1.4 -> 0.93
                decoded < 1.5 -> 0.92
                decoded < 1.6 -> 0.92
                decoded < 1.7 -> 0.92
                decoded < 1.8 -> 0.91
                decoded < 1.9 -> 0.9
                else -> 0.89
            }
            (decoded * multiplier).toFloat()
        }
    }
}

