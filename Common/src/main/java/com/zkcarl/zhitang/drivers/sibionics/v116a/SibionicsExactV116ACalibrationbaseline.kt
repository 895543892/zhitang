@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "LocalVariableName")

package com.zkcarl.zhitang.drivers.sibionics.v116a

internal class CalibrationbaselineFrame(var param_1: Ptr, var param_2: Double, var param_3: Double, var param_4: Double, var param_5: Double, var param_6: Double, var param_7: Double, var param_8: Double, var param_9: Int) {
    var iVar1: Int = 0
    var bVar2: Int = 0
    var fVar3: Double = 0.0
    var fVar4: Double = 0.0
    var fVar5: Double = 0.0
    var fVar6: Double = 0.0
    var result: Int = 0
}

internal fun CalibrationbaselineStep0(f: CalibrationbaselineFrame, pc: Int): Int {
    return when (pc) {
        0 -> {
            30
        }
        1 -> {
            24
        }
        2 -> {
            14
        }
        3 -> {
            5
        }
        4 -> {
            f.result = readI32(f.param_1.plus(0x28))
            C_DONE
        }
        5 -> {
            writeF32(f.param_1.plus(4), f32(f.fVar3))
            4
        }
        6 -> {
            writeI32(f.param_1.plus(0x40), 0)
            3
        }
        7 -> {
            writeI32(f.param_1.plus(0x48), ((readI32(f.param_1.plus(0x48))) + (1)))
            6
        }
        8 -> {
            if ((b((4.0) < (readF32(f.param_1.plus(0x40))))) != 0) 7 else 6
        }
        9 -> {
            writeF32(f.param_1.plus(0x40), f32(((f.fVar3) * (30.0))))
            3
        }
        10 -> {
            if ((b((((f.fVar3) * (30.0))) <= (readF32(f.param_1.plus(0x40))))) != 0) 8 else 9
        }
        11 -> {
            if ((b(((b((0.0) < (f.fVar5))) != 0) && ((b((f.fVar5) < (f.fVar3))) != 0))) != 0) 10 else 3
        }
        12 -> {
            f.fVar5 = f32(readF32(f.param_1.plus(4)))
            11
        }
        13 -> {
            3
        }
        14 -> {
            if ((b((f.fVar3) <= (0.0))) != 0) 13 else 12
        }
        15 -> {
            writeI32(f.param_1.plus(0x34), 0)
            2
        }
        16 -> {
            writeI32(f.param_1.plus(0x20), 0)
            15
        }
        17 -> {
            writeI32(f.param_1.plus(0x18), 0)
            16
        }
        18 -> {
            1
        }
        19 -> {
            f.fVar6 = f32(f32((f.param_4) - (readF32(f.param_1.plus(0x20)))))
            18
        }
        20 -> {
            if ((b(((b((0x11f) < (f.param_9))) != 0) && ((b((4.0) < (f32((readF32(f.param_1.plus(0x3c))) - (readF32(f.param_1.plus(0x38))))))) != 0))) != 0) 19 else 17
        }
        21 -> {
            2
        }
        22 -> {
            writeI64(f.param_1.plus(0x30), (0).toLong())
            21
        }
        23 -> {
            writeI32(f.param_1.plus(8), 1)
            22
        }
        24 -> {
            if ((b((f.fVar6) < (1.0))) != 0) 23 else 17
        }
        25 -> {
            f.fVar6 = f32(f32((f.param_3) - (readF32(f.param_1.plus(0x20)))))
            1
        }
        26 -> {
            if ((b(((b((0x11f) < (f.param_9))) != 0) || ((b((f32((readF32(f.param_1.plus(0x3c))) - (readF32(f.param_1.plus(0x38))))) <= (4.0))) != 0))) != 0) 20 else 25
        }
        27 -> {
            if ((b(((b(!((b(((b((0.0) <= (f.fVar3))).or((f.bVar2).xor(1))) != 0)) != 0))) != 0) && ((b((0.0) < (readF32(f.param_1.plus(4))))) != 0))) != 0) 26 else 2
        }
        28 -> {
            writeF32(f.param_1.plus(0x30), f32(((f.fVar3) * (30.0))))
            2
        }
        29 -> {
            if ((b((((f.fVar3) * (30.0))) < (readF32(f.param_1.plus(0x30))))) != 0) 28 else 2
        }
        30 -> {
            if ((b(((b(((b((0.0) <= (f.fVar3))) != 0) || ((b((readI32(f.param_1.plus(8))) != (1))) != 0))) != 0) || ((b((0.0) <= (readF32(f.param_1.plus(4))))) != 0))) != 0) 27 else 29
        }
        31 -> {
            f.bVar2 = b((b((readI32(f.param_1.plus(0x34))) == (1))) != 0)
            0
        }
        else -> error("bad C state: $pc")
    }
}

internal fun CalibrationbaselineStep1(f: CalibrationbaselineFrame, pc: Int): Int {
    return when (pc) {
        32 -> {
            writeF32(f.param_1.plus(0x3c), f32(((f.fVar3) * (30.0))))
            11
        }
        33 -> {
            if ((b((readF32(f.param_1.plus(0x3c))) < (((f.fVar3) * (30.0))))) != 0) 32 else 11
        }
        34 -> {
            0
        }
        35 -> {
            if ((b(((b(((b((f.fVar3) <= (0.0))) != 0) || ((b((readI32(f.param_1.plus(0x34))) != (1))) != 0))) != 0) || ((run { run { f.fVar5 = f32(readF32(f.param_1.plus(4))); f32(readF32(f.param_1.plus(4))) }; b((f.fVar5) <= (0.0)) }) != 0))) != 0) 34 else 33
        }
        36 -> {
            f.bVar2 = b((b((readI32(f.param_1.plus(0x34))) == (1))) != 0)
            35
        }
        37 -> {
            writeI32(f.param_1.plus(0x3c), 0)
            11
        }
        38 -> {
            writeI32(f.param_1.plus(0x34), 1)
            37
        }
        39 -> {
            writeI32(f.param_1.plus(0x18), ((f.param_9) + (-(1))))
            38
        }
        40 -> {
            writeF32(f.param_1.plus(0x38), f32(f.fVar5))
            39
        }
        41 -> {
            writeF32(f.param_1.plus(0x20), f32(f.fVar6))
            40
        }
        42 -> {
            if ((b(((b((0.0) < (f.fVar5))) != 0) || ((b((readI32(f.param_1.plus(0x34))) != (0))) != 0))) != 0) 36 else 41
        }
        43 -> {
            writeI32(f.param_1.plus(0x2c), 1)
            11
        }
        44 -> {
            writeF32(f.param_1.plus(0x44), f32(f.fVar6))
            43
        }
        45 -> {
            if ((b(((b((f.param_5) < (f.fVar6))) != 0) && ((b((f.fVar6) < (f.param_8))) != 0))) != 0) 44 else 11
        }
        46 -> {
            writeF32(f.param_1.plus(0x28), f32(f32((f.fVar4) / (f32((((f.iVar1) + (1))).toDouble())))))
            45
        }
        47 -> {
            writeI32(f.param_1.plus(0xc), ((f.iVar1) + (1)))
            46
        }
        48 -> {
            writeI32(f.param_1.plus(8), 0)
            47
        }
        49 -> {
            writeF32(f.param_1.plus(0x1c), f32(f.fVar6))
            48
        }
        50 -> {
            writeF32(f.param_1.plus(0x10), f32(f.fVar4))
            49
        }
        51 -> {
            f.fVar4 = f32(f32((f32((readF32(f.param_1.plus(0x10))) + (f32((((f.param_9) + (-(1)))).toDouble())))) - (f32((readI32(f.param_1.plus(0x18))).toDouble()))))
            50
        }
        52 -> {
            writeI32(f.param_1.plus(0x14), ((f.param_9) + (-(1))))
            51
        }
        53 -> {
            f.iVar1 = readI32(f.param_1.plus(0xc))
            52
        }
        54 -> {
            if ((b(((b(((b((f.fVar4) < (-(5.0)))) != 0) || ((b((kotlin.math.abs(f32((f.fVar6) - (readF32(f.param_1.plus(0x20)))))) < (2.0))) != 0))) != 0) && ((b((f.fVar6) < (((f.param_6) * (DAT_0012ef70))))) != 0))) != 0) 53 else 11
        }
        55 -> {
            writeF32(f.param_1.plus(0x28), f32(f32((f.fVar6) / (f32((((f.iVar1) + (1))).toDouble())))))
            11
        }
        56 -> {
            writeI32(f.param_1.plus(0xc), ((f.iVar1) + (1)))
            55
        }
        57 -> {
            writeI32(f.param_1.plus(8), 0)
            56
        }
        58 -> {
            writeF32(f.param_1.plus(0x10), f32(f.fVar6))
            57
        }
        59 -> {
            f.fVar6 = f32(f32((f32((readF32(f.param_1.plus(0x10))) + (f32((((f.param_9) + (-(1)))).toDouble())))) - (f32((readI32(f.param_1.plus(0x18))).toDouble()))))
            58
        }
        60 -> {
            writeF32(f.param_1.plus(0x1c), f32(f.fVar6))
            59
        }
        61 -> {
            writeI32(f.param_1.plus(0x14), ((f.param_9) + (-(1))))
            60
        }
        62 -> {
            f.iVar1 = readI32(f.param_1.plus(0xc))
            61
        }
        63 -> {
            if ((b(((b(((b((f.fVar4) < (-(5.0)))) != 0) || ((b((kotlin.math.abs(f32((f.fVar6) - (readF32(f.param_1.plus(0x20)))))) < (1.5))) != 0))) != 0) && ((b(((b(((b((f.fVar4) < (-(2.0)))) != 0) && ((b((f.fVar6) < (((f.param_7) * (0.7))))) != 0))) != 0) || ((b(((b(((b((f.fVar4) < (-(5.0)))) != 0) && ((b((f.fVar4) < (-(2.0)))) != 0))) != 0) && ((b((f32((f.fVar6) - (readF32(f.param_1.plus(0x20))))) < (1.5))) != 0))) != 0))) != 0))) != 0) 62 else 11
        }
        else -> error("bad C state: $pc")
    }
}

internal fun CalibrationbaselineStep2(f: CalibrationbaselineFrame, pc: Int): Int {
    return when (pc) {
        64 -> {
            if ((b((f.param_9) < (0x240))) != 0) 54 else 63
        }
        65 -> {
            f.fVar4 = f32(f32((readF32(f.param_1.plus(0x30))) - (f.fVar3)))
            64
        }
        66 -> {
            if ((b(((b((0.0) <= (f.fVar5))) != 0) || ((b((readI32(f.param_1.plus(8))) != (1))) != 0))) != 0) 42 else 65
        }
        67 -> {
            f.fVar5 = f32(readF32(f.param_1.plus(4)))
            66
        }
        68 -> {
            if ((b((f.fVar3) <= (0.0))) != 0) 31 else 67
        }
        69 -> {
            3
        }
        70 -> {
            if ((b((f.param_9) < (6))) != 0) 69 else 68
        }
        71 -> {
            writeF32(f.param_1, f32(f.fVar3))
            70
        }
        72 -> {
            f.fVar3 = f32(f32((f.param_2) - (f.fVar6)))
            71
        }
        73 -> {
            f.fVar6 = f32(readF32(f.param_1.plus(0x24)))
            72
        }
        74 -> {
            3
        }
        75 -> {
            writeI32(f.param_1, 0)
            74
        }
        76 -> {
            f.fVar3 = f32(0.0)
            75
        }
        77 -> {
            if ((b((f.param_9) < (1))) != 0) 76 else 73
        }
        78 -> {
            writeI32(f.param_1, 0)
            77
        }
        79 -> {
            writeI32(f.param_1.plus(0x2c), 0)
            78
        }
        else -> error("bad C state: $pc")
    }
}

internal fun Calibration_baseline(param_1: Ptr, param_2: Double, param_3: Double, param_4: Double, param_5: Double, param_6: Double, param_7: Double, param_8: Double, param_9: Int): Int {
    val f = CalibrationbaselineFrame(param_1, f32(param_2), f32(param_3), f32(param_4), f32(param_5), f32(param_6), f32(param_7), f32(param_8), param_9)
    var pc = 79
    while (true) {
        pc = when (pc / 32) {
            0 -> CalibrationbaselineStep0(f, pc)
            1 -> CalibrationbaselineStep1(f, pc)
            2 -> CalibrationbaselineStep2(f, pc)
            else -> error("bad C chunk: $pc")
        }
        if (pc == C_DONE) {
            return f.result
        }
    }
}

