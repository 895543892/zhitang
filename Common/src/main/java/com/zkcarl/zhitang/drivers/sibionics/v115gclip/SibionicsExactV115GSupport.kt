@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "LocalVariableName")

package com.zkcarl.zhitang.drivers.sibionics.v115gclip



internal data class Ptr(val bytes: ByteArray, val off: Int = 0) {
    fun plus(delta: Int): Ptr = Ptr(bytes, off + delta)
}
internal fun b(value: Boolean): Int = if (value) 1 else 0
internal const val C_DONE = -1
internal fun f32(value: Double): Double = value.toFloat().toDouble()
internal fun uLt(a: Int, b: Int): Boolean = Integer.compareUnsigned(a, b) < 0
internal fun uLe(a: Int, b: Int): Boolean = Integer.compareUnsigned(a, b) <= 0
internal fun uGt(a: Int, b: Int): Boolean = Integer.compareUnsigned(a, b) > 0
internal fun uGe(a: Int, b: Int): Boolean = Integer.compareUnsigned(a, b) >= 0
internal fun u64ToDouble(value: Long): Double = java.lang.Long.toUnsignedString(value).toDouble()
internal fun sBorrow4(a: Int, b: Int): Boolean { val r = a - b; return ((a xor b) and (a xor r)) < 0 }
internal fun readI32(p: Ptr): Int =
    (p.bytes[p.off].toInt() and 0xff) or ((p.bytes[p.off + 1].toInt() and 0xff) shl 8) or
        ((p.bytes[p.off + 2].toInt() and 0xff) shl 16) or (p.bytes[p.off + 3].toInt() shl 24)
internal fun writeI32(p: Ptr, value: Int) { for (i in 0..3) p.bytes[p.off + i] = (value ushr (8 * i)).toByte() }
internal fun readI64(p: Ptr): Long = (0..7).fold(0L) { a, i -> a or ((p.bytes[p.off + i].toLong() and 0xffL) shl (8 * i)) }
internal fun writeI64(p: Ptr, value: Long) { for (i in 0..7) p.bytes[p.off + i] = (value ushr (8 * i)).toByte() }
internal fun readF32(p: Ptr): Double = Float.fromBits(readI32(p)).toDouble()
internal fun writeF32(p: Ptr, value: Double) = writeI32(p, value.toFloat().toRawBits())
internal fun readF64(p: Ptr): Double = Double.fromBits(readI64(p))
internal fun writeF64(p: Ptr, value: Double) = writeI64(p, value.toRawBits())

internal fun initClipContext(p: Ptr) {
    p.bytes.fill(0)
    writeI64(p.plus(0x000), 0x4120000042c80000L)
    writeI64(p.plus(0x134), 0x4120000041c80000L)
    writeI64(p.plus(0x13c), 0x4120000000000000L)
    for (off in intArrayOf(0x158, 0x15c, 0x160, 0x164, 0x178, 0x180)) writeF32(p.plus(off), 10.0)
    // 0x270 is an integer counter; the constructor's trailing 10.0f is at 0x274.
    writeF32(p.plus(0x274), 10.0)
    writeF32(p.plus(0x1e4), 100.0)
    // The clipping seed is fixed and independent of the decoded per-sensor sensitivity.
    writeF32(p.plus(0x208), 1.5)
    writeF32(p.plus(0x20c), 1.5)
    writeI64(p.plus(0x214), 0x4248000000000000L)
    writeF32(p.plus(0x21c), 50.0)
    writeF32(p.plus(0x268), 100.0)
}

internal fun initCalibrationContext(p: Ptr) {
    p.bytes.fill(0)
    writeI64(p.plus(0x44), 0x0000000041a00000L)
}


internal val ARR_0012d070 = doubleArrayOf(-5.2, -4.7)
internal val ARR_0012d080 = doubleArrayOf(0.9, 0.4)
internal val ARR_0012d090 = doubleArrayOf(0.8, 0.4)
internal const val DAT_0012cc40: Double = 0.8
internal const val DAT_0012cc78: Double = -0.05
internal const val DAT_0012cc80: Double = 1.3
internal const val DAT_0012cc88: Double = 0.03
internal const val DAT_0012cc90: Double = -0.27
internal const val DAT_0012cc98: Double = 0.2
internal const val DAT_0012cca0: Double = 4.2
internal const val DAT_0012cca8: Double = 1.8
internal const val DAT_0012ccb0: Double = 0.4
internal const val DAT_0012ccb8: Double = 0.65
internal const val DAT_0012cd18: Double = 7.2
internal const val DAT_0012cdc0: Double = 0.55
internal const val DAT_0012cdc8: Double = 0.1
internal const val DAT_0012cdd0: Double = -0.1
internal const val DAT_0012cdd8: Double = 0.01
internal const val DAT_0012cde0: Double = 3.2
internal const val DAT_0012cde8: Double = 2.7
internal const val DAT_0012cdf0: Double = 0.45
internal const val DAT_0012cdf8: Double = 3.6
internal const val DAT_0012ce00: Double = 3.7
internal const val DAT_0012ce08: Double = 0.83
internal const val DAT_0012ce10: Double = 2.6
internal const val DAT_0012ce18: Double = 2.2
internal const val DAT_0012ce20: Double = 3.1
internal const val DAT_0012ce28: Double = 1.11
internal const val DAT_0012ce30: Double = 5.9
internal const val DAT_0012ce38: Double = 1.1
internal const val DAT_0012ce40: Double = 1.6
internal const val DAT_0012ce48: Double = 4.4
internal const val DAT_0012ce50: Double = -3.2
internal const val DAT_0012ce58: Double = -4.7
internal const val DAT_0012ce60: Double = 4.7
internal const val DAT_0012ce68: Double = 8.8
internal const val DAT_0012ce70: Double = -0.01
internal const val DAT_0012ce78: Double = 0.93
internal const val DAT_0012ce80: Double = 0.97
internal const val DAT_0012ce88: Double = 0.9
internal const val DAT_0012ce90: Double = 11.8
internal const val DAT_0012ce98: Double = -0.4
internal const val DAT_0012cea0: Double = 0.065
internal const val DAT_0012cea8: Double = -12.8
internal const val DAT_0012ceb0: Double = 10.8
internal const val DAT_0012ceb8: Double = 11.3
internal const val DAT_0012cec0: Double = 12.3
internal const val DAT_0012cec8: Double = 13.3
internal const val DAT_0012ced0: Double = -0.32
internal const val DAT_0012ced8: Double = -13.4
internal const val DAT_0012cee0: Double = -11.8
internal const val DAT_0012cee8: Double = -12.3
internal const val DAT_0012cef0: Double = -13.3
internal const val DAT_0012cef8: Double = 2.1
internal const val DAT_0012cf00: Double = -0.39
internal const val DAT_0012cf08: Double = 8.3
internal const val DAT_0012cf10: Double = -0.37
internal const val DAT_0012cf18: Double = 5.2
internal const val DAT_0012cf20: Double = -5.2
internal const val DAT_0012cf28: Double = 6.2
internal const val DAT_0012cf30: Double = -5.7
internal const val DAT_0012cf38: Double = 4.9
internal const val DAT_0012cf40: Double = -4.9
internal const val DAT_0012cf48: Double = -0.29
internal const val DAT_0012cf50: Double = 0.29
internal const val DAT_0012cf58: Double = -3.6
internal const val DAT_0012cf60: Double = -0.04
internal const val DAT_0012cf68: Double = -0.08
internal const val DAT_0012cf70: Double = -0.28
internal const val DAT_0012cf78: Double = 0.27
internal const val DAT_0012cf80: Double = 0.02
internal const val DAT_0012cf88: Double = 0.37
internal const val DAT_0012cf90: Double = 5.7
internal const val DAT_0012cf98: Double = -0.8
internal const val DAT_0012cfa0: Long = 0x41200000L
internal const val DAT_0012cfa8: Double = -0.03
internal const val DAT_0012cfb0: Double = 0.025
internal const val DAT_0012cfb8: Double = 0.08
internal const val DAT_0012cfc0: Double = -0.33
internal const val DAT_0012cfc8: Double = 0.28
internal const val DAT_0012cfd0: Double = 12.8
internal const val DAT_0012cfd8: Double = -0.34
internal const val DAT_0012cfe0: Double = 0.33
internal const val DAT_0012cfe8: Double = -0.06
internal const val DAT_0012cff0: Double = 0.05
internal const val DAT_0012cff8: Double = 0.32
internal const val DAT_0012d000: Double = 0.31
internal const val DAT_0012d008: Double = 9.4
internal const val DAT_0012d010: Double = 6.4
internal const val DAT_0012d018: Double = -2.2
internal const val DAT_0012d020: Double = -2.7
internal const val DAT_0012d028: Double = 5.4
internal const val DAT_0012d030: Double = -3.7
internal const val DAT_0012d038: Double = 7.4
internal const val DAT_0012d040: Double = -4.2
internal const val DAT_0012d048: Double = 8.4
internal const val DAT_0012d050: Double = 9.8
internal const val DAT_0012d058: Double = -0.02
internal const val DAT_0012d060: Double = -0.36
internal const val DAT_0012d068: Double = -0.032
