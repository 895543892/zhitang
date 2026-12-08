@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "LocalVariableName")

package com.zkcarl.zhitang.drivers.sibionics.v116a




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

internal fun initClipContext(p: Ptr, sensitivity: Double) {
    p.bytes.fill(0)
    writeI64(p.plus(0x000), 0x4120000042c80000L)
    writeI64(p.plus(0x134), 0x4120000041c80000L)
    writeI64(p.plus(0x13c), 0x4120000000000000L)
    for (off in intArrayOf(0x158, 0x15c, 0x160, 0x164, 0x178, 0x180, 0x270)) writeF32(p.plus(off), 10.0)
    writeF32(p.plus(0x1e4), 100.0)
    writeF32(p.plus(0x208), sensitivity)
    writeF32(p.plus(0x20c), sensitivity)
    writeI64(p.plus(0x214), 0x4248000000000000L)
    writeF32(p.plus(0x21c), 50.0)
    writeF32(p.plus(0x268), 100.0)
}

internal fun initCalibrationContext(p: Ptr) {
    p.bytes.fill(0)
    writeI64(p.plus(0x44), 0x0000000041a00000L)
}


internal val ARR_0012f2c8 = doubleArrayOf(-5.2, -4.7)
internal val ARR_0012f2d8 = doubleArrayOf(0.9, 0.4)
internal val ARR_0012f2e8 = doubleArrayOf(0.8, 0.4)
internal const val DAT_0012ee70: Double = 0.9
internal const val DAT_0012ee78: Double = 1.1
internal const val DAT_0012ee80: Double = 1.3
internal const val DAT_0012ee88: Double = 1.6
internal const val DAT_0012ee90: Double = 1.8
internal const val DAT_0012eeb0: Double = 0.93
internal const val DAT_0012eef8: Double = 0.2
internal const val DAT_0012ef00: Double = -35.8
internal const val DAT_0012ef08: Double = -35.2
internal const val DAT_0012ef10: Double = -34.7
internal const val DAT_0012ef18: Double = -34.3
internal const val DAT_0012ef20: Double = -33.7
internal const val DAT_0012ef28: Double = -32.7
internal const val DAT_0012ef30: Double = -31.7
internal const val DAT_0012ef38: Double = 0.4
internal const val DAT_0012ef40: Double = -35.7
internal const val DAT_0012ef48: Double = -34.2
internal const val DAT_0012ef50: Double = -33.2
internal const val DAT_0012ef58: Double = -32.2
internal const val DAT_0012ef60: Double = 0.65
internal const val DAT_0012ef68: Double = 7.2
internal const val DAT_0012ef70: Double = 0.8
internal const val DAT_0012ef78: Double = -0.2
internal const val DAT_0012ef80: Double = 1.35
internal const val DAT_0012ef88: Double = 0.03
internal const val DAT_0012ef90: Long = -4612966458782121984L
internal const val DAT_0012ef98: Long = 4153075059401076675L
internal const val DAT_0012f010: Double = 0.55
internal const val DAT_0012f018: Double = 0.1
internal const val DAT_0012f020: Double = -0.1
internal const val DAT_0012f028: Double = 0.01
internal const val DAT_0012f030: Double = 3.2
internal const val DAT_0012f038: Double = 2.7
internal const val DAT_0012f040: Double = 0.45
internal const val DAT_0012f048: Double = 4.2
internal const val DAT_0012f050: Double = 3.6
internal const val DAT_0012f058: Double = 0.83
internal const val DAT_0012f060: Double = 3.7
internal const val DAT_0012f068: Double = 2.6
internal const val DAT_0012f070: Double = 2.2
internal const val DAT_0012f078: Double = 4.7
internal const val DAT_0012f080: Double = 3.1
internal const val DAT_0012f088: Double = 1.11
internal const val DAT_0012f090: Double = 5.9
internal const val DAT_0012f098: Double = 4.4
internal const val DAT_0012f0a0: Double = -3.2
internal const val DAT_0012f0a8: Double = -4.7
internal const val DAT_0012f0b0: Double = 8.8
internal const val DAT_0012f0b8: Double = -0.01
internal const val DAT_0012f0c0: Double = 0.97
internal const val DAT_0012f0c8: Double = 11.8
internal const val DAT_0012f0d0: Double = -0.4
internal const val DAT_0012f0d8: Double = 0.065
internal const val DAT_0012f0e0: Double = -12.8
internal const val DAT_0012f0e8: Double = 10.8
internal const val DAT_0012f0f0: Double = 11.3
internal const val DAT_0012f0f8: Double = 12.3
internal const val DAT_0012f100: Double = 13.3
internal const val DAT_0012f108: Double = -0.32
internal const val DAT_0012f110: Double = -13.4
internal const val DAT_0012f118: Double = -11.8
internal const val DAT_0012f120: Double = -12.3
internal const val DAT_0012f128: Double = -13.3
internal const val DAT_0012f130: Double = 2.1
internal const val DAT_0012f138: Double = -0.39
internal const val DAT_0012f140: Double = 8.3
internal const val DAT_0012f148: Double = -0.37
internal const val DAT_0012f150: Double = 5.2
internal const val DAT_0012f158: Double = -5.2
internal const val DAT_0012f160: Double = 6.2
internal const val DAT_0012f168: Double = -5.7
internal const val DAT_0012f170: Double = 4.9
internal const val DAT_0012f178: Double = -0.05
internal const val DAT_0012f180: Double = -4.9
internal const val DAT_0012f188: Double = -0.29
internal const val DAT_0012f190: Double = 0.29
internal const val DAT_0012f198: Double = -3.6
internal const val DAT_0012f1a0: Double = -0.04
internal const val DAT_0012f1a8: Double = -0.08
internal const val DAT_0012f1b0: Double = -0.28
internal const val DAT_0012f1b8: Double = 0.27
internal const val DAT_0012f1c0: Double = 0.02
internal const val DAT_0012f1c8: Double = 0.37
internal const val DAT_0012f1d0: Double = 5.7
internal const val DAT_0012f1d8: Long = 1092616192L
internal const val DAT_0012f1e0: Double = -0.03
internal const val DAT_0012f1e8: Double = 0.025
internal const val DAT_0012f1f0: Double = 0.08
internal const val DAT_0012f1f8: Double = -0.33
internal const val DAT_0012f200: Double = 0.28
internal const val DAT_0012f208: Double = 12.8
internal const val DAT_0012f210: Double = -0.34
internal const val DAT_0012f218: Double = 0.33
internal const val DAT_0012f220: Double = -0.06
internal const val DAT_0012f228: Double = 0.05
internal const val DAT_0012f230: Double = 0.32
internal const val DAT_0012f238: Double = 0.31
internal const val DAT_0012f240: Double = -0.27
internal const val DAT_0012f248: Double = 0.04
internal const val DAT_0012f250: Double = -0.45
internal const val DAT_0012f258: Double = 9.4
internal const val DAT_0012f260: Double = 6.4
internal const val DAT_0012f268: Double = -2.2
internal const val DAT_0012f270: Double = -2.7
internal const val DAT_0012f278: Double = 5.4
internal const val DAT_0012f280: Double = -0.8
internal const val DAT_0012f288: Double = -3.7
internal const val DAT_0012f290: Double = 7.4
internal const val DAT_0012f298: Double = -4.2
internal const val DAT_0012f2a0: Double = 8.4
internal const val DAT_0012f2a8: Double = 9.8
internal const val DAT_0012f2b0: Double = -0.02
internal const val DAT_0012f2b8: Double = -0.36
internal const val DAT_0012f2c0: Double = -0.032
internal const val _DAT_0012efb0: Long = 4595870030058487808L
internal const val _DAT_0012efc0: Long = -4619661647076655104L
internal const val _DAT_0012efd0: Long = -4618074106904969216L
internal const val _DAT_0012efe0: Long = -4627502006796288000L
internal const val _UNK_0012efb8: Long = 4561288392199122845L
internal const val _UNK_0012efc8: Long = 4302520619822285159L
internal const val _UNK_0012efd8: Long = 4282177455685783945L
internal const val _UNK_0012efe8: Long = 4369764740929695645L
