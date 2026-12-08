@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "LocalVariableName")

package com.zkcarl.zhitang.drivers.sibionics.v116a

internal class algorithmconvertprocessFrame(var param_1: Ptr, var param_2: Double, var param_3: Double, var param_4: Double, var param_5: Int, var param_6: Ptr, var param_7: Double, var param_8: Double) {
    var iVar1: Int = 0
    var iVar2: Int = 0
    var fVar3: Double = 0.0
    var uVar4: Long = 0L
    var uVar5: Long = 0L
    var uVar6: Int = 0
    var uVar7: Int = 0
    var uVar8: Long = 0L
    var pjVar9: Ptr = Ptr(ByteArray(0), 0)
    var fVar10: Double = 0.0
    var fVar11: Double = 0.0
    var fVar12: Double = 0.0
    var fVar13: Double = 0.0
    var dVar14: Double = 0.0
    var dVar15: Double = 0.0
    var fVar16: Double = 0.0
    var fVar17: Double = 0.0
    var fVar18: Double = 0.0
    var fVar19: Double = 0.0
    var fVar20: Double = 0.0
    var result: Double = 0.0
}

internal fun algorithmconvertprocessStep0(f: algorithmconvertprocessFrame, pc: Int): Int {
    return when (pc) {
        0 -> {
            277
        }
        1 -> {
            276
        }
        2 -> {
            290
        }
        3 -> {
            287
        }
        4 -> {
            164
        }
        5 -> {
            117
        }
        6 -> {
            116
        }
        7 -> {
            150
        }
        8 -> {
            144
        }
        9 -> {
            143
        }
        10 -> {
            139
        }
        11 -> {
            138
        }
        12 -> {
            114
        }
        13 -> {
            238
        }
        14 -> {
            236
        }
        15 -> {
            225
        }
        16 -> {
            220
        }
        17 -> {
            209
        }
        18 -> {
            203
        }
        19 -> {
            201
        }
        20 -> {
            196
        }
        21 -> {
            191
        }
        22 -> {
            174
        }
        23 -> {
            181
        }
        24 -> {
            113
        }
        25 -> {
            100
        }
        26 -> {
            32
        }
        27 -> {
            f.result = f32(f.fVar11)
            C_DONE
        }
        28 -> {
            f.fVar11 = f32(0.0)
            27
        }
        29 -> {
            if ((b((f.fVar11) <= (0.0))) != 0) 28 else 27
        }
        30 -> {
            f.fVar11 = f32(f.fVar18)
            29
        }
        31 -> {
            if ((b((f.fVar10) != (-(1.0)))) != 0) 30 else 29
        }
        else -> error("bad C state: $pc")
    }
}

internal fun algorithmconvertprocessStep1(f: algorithmconvertprocessFrame, pc: Int): Int {
    return when (pc) {
        32 -> {
            f.fVar11 = f32(0.0)
            31
        }
        33 -> {
            writeI32(f.param_1.plus(0x30), 2)
            26
        }
        34 -> {
            writeI32(f.param_1.plus(0x30), 0)
            26
        }
        35 -> {
            if ((b((f.param_8) <= (readF32(f.param_1.plus(0x28))))) != 0) 33 else 34
        }
        36 -> {
            writeI32(f.param_1.plus(0x30), 1)
            26
        }
        37 -> {
            if ((b((f.param_7) <= (readF32(f.param_1.plus(0x28))))) != 0) 35 else 36
        }
        38 -> {
            writeI32(f.param_1.plus(0x3c), f.uVar7)
            37
        }
        39 -> {
            writeI32(f.param_1.plus(0x950), f.uVar7)
            38
        }
        40 -> {
            f.uVar7 = Arrow_direction(f.param_1.plus(0x950), f.fVar11, f.iVar1)
            39
        }
        41 -> {
            writeF32(f.param_1.plus(0x5b4), f32(f.fVar18))
            40
        }
        42 -> {
            f.fVar18 = f32(((f32(((((((f.fVar18) * (10.0))) + (0.5))).toInt()).toDouble())) / (10.0)))
            41
        }
        43 -> {
            f.fVar18 = f32(f32((f.fVar11) + (readF32(f.param_1.plus(0x40)))))
            42
        }
        44 -> {
            f.fVar18 = f32(f32((f.fVar11) + (readF32(f.param_1.plus(0x40)))))
            42
        }
        45 -> {
            f.fVar18 = f32(f32((f.fVar10) + (readF32(f.param_1.plus(0x40)))))
            42
        }
        46 -> {
            if ((b((readI32(f.param_1.plus(0x57c))) == (1))) != 0) 44 else 45
        }
        47 -> {
            if ((b((readI32(f.param_1.plus(0x57c))) == (0))) != 0) 43 else 46
        }
        48 -> {
            writeF32(f.param_1.plus(0x5ac), f32(f.fVar12))
            47
        }
        49 -> {
            writeF32(f.param_1.plus(0x28), f32(f.fVar11))
            48
        }
        50 -> {
            f.fVar11 = f32(f32(Regular_deconvolution(f.param_1.plus(0x858), f.fVar11, f.iVar1)))
            49
        }
        51 -> {
            writeF32(f.param_1.plus(0x28), f32(f.fVar11))
            50
        }
        52 -> {
            f.fVar11 = f32(f32(ESA_Compensate(f.param_1.plus(0x538), f.fVar10, readF32(f.param_1.plus(0x510)), f.iVar1)))
            51
        }
        53 -> {
            writeF32(f.pjVar9, f32(f.fVar11))
            52
        }
        54 -> {
            if ((b(((b((f.fVar11) != (0.0))) != 0) && ((b((f.fVar11) != (readF32(f.pjVar9)))) != 0))) != 0) 53 else 52
        }
        55 -> {
            f.fVar11 = f32(readF32(f.param_1.plus(0x4c8)))
            54
        }
        56 -> {
            Clipping_filter(f.param_1.plus(0x29c), f.param_1.plus(0x9ac), f.param_1.plus(0x250), f.fVar10, f.fVar11, f.fVar16, f.fVar17, f.fVar12, f.fVar13, f.fVar18, f.fVar19, f.fVar20, f.fVar3, f.iVar1)
            55
        }
        57 -> {
            writeI32(f.param_1.plus(0x4c8), readI32(f.param_1.plus(0xdc)))
            56
        }
        58 -> {
            if ((b((readF32(f.param_1.plus(0x4c8))) == (0.0))) != 0) 57 else 56
        }
        59 -> {
            f.fVar13 = f32(f32(functionFilter(f.fVar10, f.param_1.plus(0x224), f.param_1.plus(0x230), f.param_1.plus(0x238), f.param_1.plus(0x244), f.iVar1)))
            58
        }
        60 -> {
            writeI64(f.param_1.plus(0x248), 4369764740896163294L)
            59
        }
        61 -> {
            writeI64(f.param_1.plus(0x238), f.uVar4)
            60
        }
        62 -> {
            writeI64(f.param_1.plus(0x240), _UNK_0012efe8)
            61
        }
        63 -> {
            f.uVar4 = _DAT_0012efe0
            62
        }
        else -> error("bad C state: $pc")
    }
}

internal fun algorithmconvertprocessStep2(f: algorithmconvertprocessFrame, pc: Int): Int {
    return when (pc) {
        64 -> {
            f.fVar12 = f32(f32(functionFilter(f.fVar10, f.param_1.plus(0x1f8), f.param_1.plus(0x204), f.param_1.plus(0x20c), f.param_1.plus(0x218), f.iVar1)))
            63
        }
        65 -> {
            writeI64(f.param_1.plus(0x21c), 4282177455628573109L)
            64
        }
        66 -> {
            writeI64(f.param_1.plus(0x20c), f.uVar4)
            65
        }
        67 -> {
            writeI64(f.param_1.plus(0x214), _UNK_0012efd8)
            66
        }
        68 -> {
            f.uVar4 = _DAT_0012efd0
            67
        }
        69 -> {
            f.fVar17 = f32(f32(functionFilter(f.fVar10, f.param_1.plus(0x1cc), f.param_1.plus(0x1d8), f.param_1.plus(0x1e0), f.param_1.plus(0x1ec), f.iVar1)))
            68
        }
        70 -> {
            writeI32(f.param_1.plus(500), 0x3922afc3)
            69
        }
        71 -> {
            writeI64(f.param_1.plus(0x1ec), f.uVar5)
            70
        }
        72 -> {
            writeI64(f.param_1.plus(0x1e0), f.uVar4)
            71
        }
        73 -> {
            writeI32(f.param_1.plus(0x1e8), 0x3f770f8f)
            72
        }
        74 -> {
            f.uVar4 = DAT_0012ef90
            73
        }
        75 -> {
            f.uVar5 = DAT_0012ef98
            74
        }
        76 -> {
            f.fVar16 = f32(f32(functionFilter(f.fVar10, f.param_1.plus(0x1a0), f.param_1.plus(0x1ac), f.param_1.plus(0x1b4), f.param_1.plus(0x1c0), f.iVar1)))
            75
        }
        77 -> {
            writeI64(f.param_1.plus(0x1c4), 4302520619770421162L)
            76
        }
        78 -> {
            writeI64(f.param_1.plus(0x1b4), f.uVar4)
            77
        }
        79 -> {
            writeI64(f.param_1.plus(0x1bc), _UNK_0012efc8)
            78
        }
        80 -> {
            f.uVar4 = _DAT_0012efc0
            79
        }
        81 -> {
            f.fVar11 = f32(f32(functionFilter(f.fVar10, f.param_1.plus(0x174), f.param_1.plus(0x180), f.param_1.plus(0x188), f.param_1.plus(0x194), f.iVar1)))
            80
        }
        82 -> {
            writeI64(f.param_1.plus(0x198), 4561288392210183072L)
            81
        }
        83 -> {
            writeI64(f.param_1.plus(0x188), f.uVar4)
            82
        }
        84 -> {
            writeI64(f.param_1.plus(400), f.uVar5)
            83
        }
        85 -> {
            writeF32(f.param_1.plus(0x5b0), f32(f.fVar10))
            84
        }
        86 -> {
            f.uVar4 = _DAT_0012efb0
            85
        }
        87 -> {
            f.uVar5 = _UNK_0012efb8
            86
        }
        88 -> {
            f.fVar10 = f32(f32(((f.fVar10) - (((((((1.0) / (((f.dVar15) + (1.0))))) + (-(0.5)))) * (f.fVar10))))))
            87
        }
        89 -> {
            f.dVar15 = kotlin.math.exp(((((14.0) - (f.fVar10))) * (DAT_0012ef88)))
            88
        }
        90 -> {
            if ((b((14.0) < (f.fVar10))) != 0) 89 else 87
        }
        91 -> {
            f.fVar10 = f32(f32((f32((f.fVar11) - (f.fVar3))) / (f.fVar10)))
            90
        }
        92 -> {
            f.fVar10 = f32(f32((f32((f.fVar11) - (f.fVar3))) / (f.fVar10)))
            90
        }
        93 -> {
            25
        }
        94 -> {
            f.dVar15 = f32((f.fVar11) - (f.fVar3))
            93
        }
        95 -> {
            f.dVar14 = 1.45
            94
        }
        else -> error("bad C state: $pc")
    }
}

internal fun algorithmconvertprocessStep3(f: algorithmconvertprocessFrame, pc: Int): Int {
    return when (pc) {
        96 -> {
            if ((b(((b((2.5) <= (f.fVar10))) != 0) || ((b((f.fVar10) <= (0.7))) != 0))) != 0) 95 else 92
        }
        97 -> {
            f.fVar10 = f32(readF32(f.param_1.plus(700)))
            96
        }
        98 -> {
            if ((b(((b(((b((2.5) > (f.fVar10))) != 0) && ((b((f.dVar15) > (0.7))) != 0))) != 0) || ((run { run { f.fVar10 = f32(readF32(f.pjVar9)); f32(readF32(f.pjVar9)) }; b(((b((f.fVar10) < (2.5))) != 0) && ((b((0.7) < (f.fVar10))) != 0)) }) != 0))) != 0) 91 else 97
        }
        99 -> {
            f.fVar10 = f32(f32(f.dVar15))
            90
        }
        100 -> {
            f.dVar15 = ((f.dVar15) / (f.dVar14))
            99
        }
        101 -> {
            f.dVar14 = DAT_0012ef80
            25
        }
        102 -> {
            if ((b(((b((2.5) <= (readF32(f.param_1.plus(700))))) != 0) || ((run { run { f.dVar14 = readF32(f.param_1.plus(700)); readF32(f.param_1.plus(700)) }; b((f.dVar14) <= (0.7)) }) != 0))) != 0) 101 else 25
        }
        103 -> {
            f.dVar15 = ((f.fVar11) + (DAT_0012ef78))
            102
        }
        104 -> {
            f.dVar15 = ((((f.fVar11) + (DAT_0012ef78))) / (f.dVar15))
            99
        }
        105 -> {
            if ((b(((b((2.5) <= (f.fVar10))) != 0) || ((b((f.dVar15) <= (0.7))) != 0))) != 0) 103 else 104
        }
        106 -> {
            if ((b(((b((0.0) <= (f.fVar3))) != 0) || ((b((((readF32(f.param_1.plus(0x4cc))) * (0.95))) <= (f.dVar15))) != 0))) != 0) 98 else 105
        }
        107 -> {
            writeF32(f.param_1.plus(0x54), f32(f.fVar3))
            106
        }
        108 -> {
            f.dVar15 = f.fVar10
            107
        }
        109 -> {
            f.fVar10 = f32(readF32(f.param_1.plus(0x4c8)))
            108
        }
        110 -> {
            writeF32(f.param_1.plus(0x4c8), f32(f.fVar10))
            109
        }
        111 -> {
            writeF32(f.param_1.plus(700), f32(f.fVar10))
            110
        }
        112 -> {
            writeF32(f.param_1.plus(0x4cc), f32(f.fVar10))
            111
        }
        113 -> {
            if ((b(((b((f.iVar2) == (4))) != 0) && ((run { run { f.fVar10 = f32(readF32(f.pjVar9)); f32(readF32(f.pjVar9)) }; b((DAT_0012ef70) < (f.fVar10)) }) != 0))) != 0) 112 else 109
        }
        114 -> {
            f.fVar3 = f32(f32(((f.dVar15) + (0.3))))
            24
        }
        115 -> {
            f.dVar15 = ((f.dVar15) * (DAT_0012eef8))
            12
        }
        116 -> {
            f.dVar15 = ((((f.fVar18) + (20.0))) + (f.dVar15))
            115
        }
        117 -> {
            f.dVar15 = -(36.5)
            6
        }
        118 -> {
            22
        }
        119 -> {
            if ((b((15.5) <= (f.fVar18))) != 0) 118 else 5
        }
        120 -> {
            11
        }
        121 -> {
            f.fVar10 = f32(-(36.0))
            120
        }
        122 -> {
            if ((b((f.fVar18) < (14.5))) != 0) 121 else 119
        }
        123 -> {
            9
        }
        124 -> {
            f.uVar8 = 211106232532992L
            123
        }
        125 -> {
            if ((b((f.fVar18) < (14.0))) != 0) 124 else 122
        }
        126 -> {
            10
        }
        127 -> {
            if ((b((f.fVar18) < (13.0))) != 0) 126 else 125
        }
        else -> error("bad C state: $pc")
    }
}

internal fun algorithmconvertprocessStep4(f: algorithmconvertprocessFrame, pc: Int): Int {
    return when (pc) {
        128 -> {
            8
        }
        129 -> {
            if ((b((f.fVar18) < (12.0))) != 0) 128 else 127
        }
        130 -> {
            16
        }
        131 -> {
            if ((b((f.fVar18) < (11.0))) != 0) 130 else 129
        }
        132 -> {
            11
        }
        133 -> {
            f.fVar10 = f32(-(33.0))
            132
        }
        134 -> {
            if ((b((f.fVar18) < (10.0))) != 0) 133 else 131
        }
        135 -> {
            11
        }
        136 -> {
            f.fVar10 = f32(-(32.0))
            135
        }
        137 -> {
            if ((b((f.fVar18) < (9.0))) != 0) 136 else 134
        }
        138 -> {
            f.dVar15 = ((((f.fVar18) + (20.0))) + (f.fVar10))
            115
        }
        139 -> {
            f.fVar10 = f32(-(35.0))
            11
        }
        140 -> {
            22
        }
        141 -> {
            if ((b(((b(((b(((b((12.0) <= (f.fVar18))) != 0) && ((b((13.0) <= (f.fVar18))) != 0))) != 0) && ((b((14.0) <= (f.fVar18))) != 0))) != 0) && ((b((15.0) <= (f.fVar18))) != 0))) != 0) 140 else 10
        }
        142 -> {
            6
        }
        143 -> {
            f.dVar15 = Double.fromBits((f.uVar8).or(-4593390144941195264L))
            142
        }
        144 -> {
            f.uVar8 = 70368744177664L
            9
        }
        145 -> {
            if ((b((f.fVar18) < (11.0))) != 0) 8 else 141
        }
        146 -> {
            7
        }
        147 -> {
            f.uVar8 = 211106232532992L
            146
        }
        148 -> {
            if ((b((f.fVar18) < (10.0))) != 0) 147 else 145
        }
        149 -> {
            6
        }
        150 -> {
            f.dVar15 = Double.fromBits((f.uVar8).or(-4593671619917905920L))
            149
        }
        151 -> {
            f.uVar8 = 70368744177664L
            7
        }
        152 -> {
            if ((b((f.fVar18) < (9.0))) != 0) 151 else 148
        }
        153 -> {
            if ((b(((b((11.0) <= (f.fVar20))) != 0) || ((b((5.0) < (f.fVar10))) != 0))) != 0) 137 else 152
        }
        154 -> {
            24
        }
        155 -> {
            if ((b(((b((15.0) < (readF32(f.param_1.plus(0x4ec))))) != 0) && ((run { run { f.fVar3 = f32(0.3); f32(0.3) }; b(((b((8.0) < (f.fVar17))) != 0) || ((b((8.0) < (f.fVar16))) != 0)) }) != 0))) != 0) 154 else 153
        }
        156 -> {
            22
        }
        157 -> {
            if ((b(((b((f.fVar20) < (10.5))) != 0) && ((b((8.5) < (f.fVar16))) != 0))) != 0) 156 else 155
        }
        158 -> {
            14
        }
        159 -> {
            if ((b(((b((8.6) < (f.fVar17))) != 0) && ((b(((b(((b((9.0) < (f.fVar16))) != 0) || ((b((f32((f.fVar17) - (f.fVar16))) < (2.0))) != 0))) != 0) && ((b((10.0) < (readF32(f.param_1.plus(0x4ec))))) != 0))) != 0))) != 0) 158 else 157
        }
        else -> error("bad C state: $pc")
    }
}

internal fun algorithmconvertprocessStep5(f: algorithmconvertprocessFrame, pc: Int): Int {
    return when (pc) {
        160 -> {
            f.fVar16 = f32(readF32(f.param_1.plus(0x498)))
            159
        }
        161 -> {
            f.fVar17 = f32(readF32(f.param_1.plus(0x494)))
            160
        }
        162 -> {
            22
        }
        163 -> {
            if ((b(((b((DAT_0012ef68) <= (f.fVar10))) != 0) && ((b(((b(((b((11.0) <= (f.fVar20))) != 0) || ((b((f.fVar10) <= (7.8))) != 0))) != 0) && ((b((DAT_0012ef70) <= (f32((readF32(f.param_1.plus(0x468))) - (f.fVar10))))) != 0))) != 0))) != 0) 162 else 161
        }
        164 -> {
            f.fVar10 = f32(readF32(f.param_1.plus(0x4f4)))
            163
        }
        165 -> {
            writeF32(f.param_1.plus(0x4c8), f32(f.fVar10))
            4
        }
        166 -> {
            f.fVar10 = f32(readF32(f.param_1.plus(0x4cc)))
            165
        }
        167 -> {
            4
        }
        168 -> {
            if ((b((readI32(f.param_1.plus(0x2a8))) != (1))) != 0) 167 else 166
        }
        169 -> {
            if ((b(((b((readI32(f.param_1.plus(0x4bc))) != (0))) != 0) || ((run { run { f.fVar10 = f32(readF32(f.param_1.plus(0x4cc))); f32(readF32(f.param_1.plus(0x4cc))) }; b((f.fVar10) == (0.0)) }) != 0))) != 0) 168 else 165
        }
        170 -> {
            writeF32(f.param_1.plus(0x4c8), f32(((((1.0) - (((((((f.fVar18) / (11.0))) * (((11.0) - (f.fVar18))))) / (11.0))))) * (readF32(f.param_1.plus(0x4cc))))))
            4
        }
        171 -> {
            if ((b(((b(((b((11.0) <= (f.fVar18))) != 0) || ((b((f.fVar18) <= (9.0))) != 0))) != 0) || ((b(((b((readF32(f.param_1.plus(0x438))) <= (3.5))) != 0) || ((b((readI32(f.param_1.plus(0x2a8))) != (0))) != 0))) != 0))) != 0) 169 else 170
        }
        172 -> {
            13
        }
        173 -> {
            if ((b((18.5) <= (readF32(f.param_1.plus(0x404))))) != 0) 172 else 171
        }
        174 -> {
            f.fVar3 = f32(0.3)
            24
        }
        175 -> {
            18
        }
        176 -> {
            17
        }
        177 -> {
            if ((b(((b(((b(((b(((b(((b((10.0) <= (f.fVar18))) != 0) && ((run { run { f.dVar15 = DAT_0012ef50; DAT_0012ef50 }; b((11.0) <= (f.fVar18)) }) != 0))) != 0) && ((run { run { f.dVar15 = DAT_0012ef20; DAT_0012ef20 }; b((12.0) <= (f.fVar18)) }) != 0))) != 0) && ((run { run { f.dVar15 = DAT_0012ef48; DAT_0012ef48 }; b(((b((13.0) <= (f.fVar18))) != 0) && ((run { run { f.dVar15 = DAT_0012ef10; DAT_0012ef10 }; b((14.0) <= (f.fVar18)) }) != 0)) }) != 0))) != 0) && ((run { run { f.dVar15 = DAT_0012ef10; DAT_0012ef10 }; b((14.5) <= (f.fVar18)) }) != 0))) != 0) && ((run { run { f.dVar15 = DAT_0012ef08; DAT_0012ef08 }; run { f.dVar14 = DAT_0012ef40; DAT_0012ef40 }; b((15.0) <= (f.fVar18)) }) != 0))) != 0) 176 else 175
        }
        178 -> {
            f.dVar15 = DAT_0012ef58
            177
        }
        179 -> {
            6
        }
        180 -> {
            f.dVar15 = -(31.2)
            179
        }
        181 -> {
            if ((b((f.fVar18) < (9.0))) != 0) 180 else 178
        }
        182 -> {
            24
        }
        183 -> {
            if ((b(((b((16.0) < (f.fVar16))) != 0) || ((run { run { f.fVar3 = f32(0.3); f32(0.3) }; b(((b((f.fVar10) <= (1.0))) != 0) && ((b((DAT_0012ef38) <= (f.fVar10))) != 0)) }) != 0))) != 0) 182 else 23
        }
        184 -> {
            f.fVar3 = f32(0.3)
            183
        }
        185 -> {
            f.fVar10 = f32(f32((readF32(f.param_1.plus(0x414))) - (readF32(f.param_1.plus(0x430)))))
            184
        }
        186 -> {
            22
        }
        187 -> {
            if ((b((16.0) < (f.fVar16))) != 0) 186 else 23
        }
        188 -> {
            if ((b((DAT_0012ef60) <= (f32((readF32(f.param_1.plus(0x3fc))) - (readF32(f.param_1.plus(0x414))))))) != 0) 185 else 187
        }
        189 -> {
            if ((b(((b((f.fVar10) < (9.0))) != 0) && ((b((readF32(f.param_1.plus(0x534))) < (3.9))) != 0))) != 0) 188 else 24
        }
        190 -> {
            f.fVar3 = f32(0.3)
            189
        }
        191 -> {
            if ((b(((b(((b((readI32(f.param_1.plus(0x4bc))) != (1))) != 0) || ((b((72.0) <= (readF32(f.param_1.plus(0x44c))))) != 0))) != 0) || ((run { run { f.fVar16 = f32(readF32(f.param_1.plus(0x4ec))); f32(readF32(f.param_1.plus(0x4ec))) }; b((f.fVar16) <= (9.5)) }) != 0))) != 0) 22 else 190
        }
        else -> error("bad C state: $pc")
    }
}

internal fun algorithmconvertprocessStep6(f: algorithmconvertprocessFrame, pc: Int): Int {
    return when (pc) {
        192 -> {
            20
        }
        193 -> {
            if ((b(((b(((b((readI32(f.param_1.plus(0x4bc))) == (1))) != 0) && ((b((f.fVar10) < (9.0))) != 0))) != 0) && ((b((readF32(f.param_1.plus(0x44c))) < (42.0))) != 0))) != 0) 192 else 21
        }
        194 -> {
            23
        }
        195 -> {
            21
        }
        196 -> {
            if ((b(((b(((b((f32((readF32(f.param_1.plus(0x414))) - (readF32(f.param_1.plus(0x430))))) <= (1.0))) != 0) && ((b((DAT_0012ef38) <= (f32((readF32(f.param_1.plus(0x414))) - (readF32(f.param_1.plus(0x430))))))) != 0))) != 0) || ((b((16.0) < (readF32(f.param_1.plus(0x4ec))))) != 0))) != 0) 195 else 194
        }
        197 -> {
            21
        }
        198 -> {
            if ((b((9.0) <= (f.fVar10))) != 0) 197 else 20
        }
        199 -> {
            if ((b((readF32(f.param_1.plus(0x4f4))) < (5.3))) != 0) 198 else 193
        }
        200 -> {
            22
        }
        201 -> {
            if ((b((6.0) <= (readF32(f.param_1.plus(0x468))))) != 0) 200 else 199
        }
        202 -> {
            12
        }
        203 -> {
            f.dVar15 = ((((((f.fVar18) + (20.0))) + (f.dVar15))) * (DAT_0012eef8))
            202
        }
        204 -> {
            24
        }
        205 -> {
            5
        }
        206 -> {
            if ((b((f.fVar18) < (16.5))) != 0) 205 else 204
        }
        207 -> {
            f.fVar3 = f32(0.0)
            206
        }
        208 -> {
            if ((b((15.5) <= (f.fVar18))) != 0) 207 else 18
        }
        209 -> {
            f.dVar15 = f.dVar14
            208
        }
        210 -> {
            18
        }
        211 -> {
            if ((b((f.fVar18) < (15.0))) != 0) 210 else 17
        }
        212 -> {
            f.dVar14 = DAT_0012ef00
            211
        }
        213 -> {
            f.dVar15 = DAT_0012ef08
            212
        }
        214 -> {
            10
        }
        215 -> {
            if ((b((f.fVar18) < (14.5))) != 0) 214 else 213
        }
        216 -> {
            18
        }
        217 -> {
            if ((b(((b((f.fVar18) < (13.0))) != 0) || ((run { run { f.dVar15 = DAT_0012ef10; DAT_0012ef10 }; b((f.fVar18) < (14.0)) }) != 0))) != 0) 216 else 215
        }
        218 -> {
            f.dVar15 = DAT_0012ef18
            217
        }
        219 -> {
            11
        }
        220 -> {
            f.fVar10 = f32(-(34.0))
            219
        }
        221 -> {
            if ((b((f.fVar18) < (12.0))) != 0) 16 else 218
        }
        222 -> {
            if ((b(((b(((b((9.0) <= (f.fVar18))) != 0) && ((run { run { f.dVar15 = DAT_0012ef28; DAT_0012ef28 }; b((10.0) <= (f.fVar18)) }) != 0))) != 0) && ((run { run { f.dVar15 = DAT_0012ef20; DAT_0012ef20 }; b((11.0) <= (f.fVar18)) }) != 0))) != 0) 221 else 18
        }
        223 -> {
            f.dVar15 = DAT_0012ef30
            222
        }
        else -> error("bad C state: $pc")
    }
}

internal fun algorithmconvertprocessStep7(f: algorithmconvertprocessFrame, pc: Int): Int {
    return when (pc) {
        224 -> {
            19
        }
        225 -> {
            if ((b((16.0) < (readF32(f.param_1.plus(0x4ec))))) != 0) 224 else 223
        }
        226 -> {
            19
        }
        227 -> {
            if ((b((9.0) <= (f.fVar10))) != 0) 226 else 15
        }
        228 -> {
            19
        }
        229 -> {
            15
        }
        230 -> {
            if ((b(((b((f.fVar10) < (9.0))) != 0) && ((b((readI32(f.param_1.plus(0x4bc))) == (1))) != 0))) != 0) 229 else 228
        }
        231 -> {
            if ((b(((b((11.5) <= (f.fVar20))) != 0) && ((b((5.3) <= (readF32(f.param_1.plus(0x4f4))))) != 0))) != 0) 230 else 227
        }
        232 -> {
            if ((b((f.param_5) < (0x5a5))) != 0) 231 else 19
        }
        233 -> {
            22
        }
        234 -> {
            if ((b(((b((f.fVar20) < (10.5))) != 0) && ((b((8.5) < (f.fVar10))) != 0))) != 0) 233 else 232
        }
        235 -> {
            24
        }
        236 -> {
            f.fVar3 = f32(0.2)
            235
        }
        237 -> {
            if ((b(((b((8.6) < (readF32(f.param_1.plus(0x494))))) != 0) && ((b(((b(((b((9.0) < (f.fVar10))) != 0) || ((b((f32((readF32(f.param_1.plus(0x494))) - (f.fVar10))) < (2.0))) != 0))) != 0) && ((b((10.0) < (readF32(f.param_1.plus(0x4ec))))) != 0))) != 0))) != 0) 14 else 234
        }
        238 -> {
            f.fVar10 = f32(readF32(f.param_1.plus(0x498)))
            237
        }
        239 -> {
            22
        }
        240 -> {
            24
        }
        241 -> {
            f.fVar3 = f32(0.5)
            240
        }
        242 -> {
            if ((b((readI32(f.param_1.plus(0x514))) != (1))) != 0) 241 else 240
        }
        243 -> {
            f.fVar3 = f32(0.3)
            242
        }
        244 -> {
            if ((b((readI32(f.param_1.plus(0x4d0))) < (1))) != 0) 243 else 239
        }
        245 -> {
            if ((b((0x1684) < (f.param_5))) != 0) 244 else 13
        }
        246 -> {
            if ((b((f.param_5) < (0x442))) != 0) 173 else 245
        }
        247 -> {
            24
        }
        248 -> {
            f.fVar3 = f32(0.5)
            247
        }
        249 -> {
            if ((b((f.iVar1) < (5))) != 0) 248 else 246
        }
        250 -> {
            f.iVar1 = ((((f.param_5) / (5))) - (1))
            249
        }
        251 -> {
            f.fVar20 = f32(f32((readF32(f.param_1.plus(0x4c))) / (f32((readI32(f.param_1.plus(0x48))).toDouble()))))
            250
        }
        252 -> {
            if ((b((0) < (readI32(f.param_1.plus(0x48))))) != 0) 251 else 250
        }
        253 -> {
            f.fVar19 = f32(f32((readF32(f.param_1.plus(0x50))) / (f32((readI32(f.param_1.plus(0x44))).toDouble()))))
            252
        }
        254 -> {
            if ((b((0) < (readI32(f.param_1.plus(0x44))))) != 0) 253 else 252
        }
        255 -> {
            f.fVar19 = f32(0.0)
            254
        }
        else -> error("bad C state: $pc")
    }
}

internal fun algorithmconvertprocessStep8(f: algorithmconvertprocessFrame, pc: Int): Int {
    return when (pc) {
        256 -> {
            f.fVar20 = f32(0.0)
            255
        }
        257 -> {
            writeF32(f.param_1.plus(0x50), f32(f32((f.fVar10) + (readF32(f.param_1.plus(0x50))))))
            256
        }
        258 -> {
            writeI32(f.param_1.plus(0x44), ((readI32(f.param_1.plus(0x44))) + (1)))
            257
        }
        259 -> {
            if ((b((0.0) < (f32((f.fVar10) - (f.fVar18))))) != 0) 258 else 256
        }
        260 -> {
            writeF32(f.param_1.plus(0x4c), f32(f32((f.fVar10) + (readF32(f.param_1.plus(0x4c))))))
            256
        }
        261 -> {
            writeI32(f.param_1.plus(0x48), ((readI32(f.param_1.plus(0x48))) + (1)))
            260
        }
        262 -> {
            if ((b((0.0) <= (f32((f.fVar10) - (f.fVar18))))) != 0) 259 else 261
        }
        263 -> {
            f.fVar18 = f32(((readF32(f.param_1.plus(0x9a4))) + (-(20.0))))
            262
        }
        264 -> {
            f.fVar10 = f32(((readF32(f.param_1.plus(0x9a0))) + (-(20.0))))
            263
        }
        265 -> {
            26
        }
        266 -> {
            if ((b((f.param_5) != (((((f.param_5) / (5))) * (5))))) != 0) 265 else 264
        }
        267 -> {
            writeI32(f.param_1.plus(0x2c), readI32(f.param_1.plus(0x28)))
            266
        }
        268 -> {
            f.fVar18 = f32(0.0)
            267
        }
        269 -> {
            f.fVar10 = f32(-(1.0))
            268
        }
        270 -> {
            if ((b((readI32(f.param_1.plus(0x34))) != (0))) != 0) 269 else 268
        }
        271 -> {
            f.fVar10 = f32(0.0)
            270
        }
        272 -> {
            f.fVar11 = f32(f32(temperature_compensation(f.param_1.plus(0x974), f.param_3, f.fVar10, f.iVar2)))
            271
        }
        273 -> {
            f.fVar10 = f32(f32(Kalman_Filter(f.param_1.plus(0x158), f.fVar10, f.param_5)))
            272
        }
        274 -> {
            f.fVar10 = f32(f32(Abnormal_Value_Correction(f.pjVar9, readF32(f.param_1.plus(0xdc)), f.param_2, f.iVar2)))
            273
        }
        275 -> {
            f.pjVar9 = f.param_1.plus(0xdc)
            274
        }
        276 -> {
            writeI32(f.param_1.plus(0x34), f.uVar7)
            275
        }
        277 -> {
            f.uVar7 = 1
            1
        }
        278 -> {
            3
        }
        279 -> {
            if ((b((((f.uVar6).ushr(4)).and(1)) == (0))) != 0) 278 else 0
        }
        280 -> {
            writeI32(f.param_1.plus(0x38), 0)
            279
        }
        281 -> {
            2
        }
        282 -> {
            f.uVar7 = 2
            281
        }
        283 -> {
            if ((b((((f.uVar6).ushr(1)).and(1)) != (0))) != 0) 282 else 280
        }
        284 -> {
            writeI32(f.param_1.plus(0x34), 0)
            275
        }
        285 -> {
            1
        }
        286 -> {
            f.uVar7 = 2
            285
        }
        287 -> {
            if ((b((((f.uVar6).ushr(5)).and(1)) != (0))) != 0) 286 else 284
        }
        else -> error("bad C state: $pc")
    }
}

internal fun algorithmconvertprocessStep9(f: algorithmconvertprocessFrame, pc: Int): Int {
    return when (pc) {
        288 -> {
            0
        }
        289 -> {
            if ((b((((f.uVar6).ushr(4)).and(1)) != (0))) != 0) 288 else 3
        }
        290 -> {
            writeI32(f.param_1.plus(0x38), f.uVar7)
            289
        }
        291 -> {
            f.uVar7 = 1
            2
        }
        292 -> {
            if ((b(((f.uVar6).and(1)) == (0))) != 0) 283 else 291
        }
        293 -> {
            f.uVar6 = Abnormal_Judgement(f.param_1.plus(0x78), f.param_2, f.param_3, f.iVar2)
            292
        }
        294 -> {
            f.result = f32(0.0)
            C_DONE
        }
        295 -> {
            if ((b((0) == 0 && (f.param_1).bytes.isEmpty())) != 0) 294 else 293
        }
        296 -> {
            f.result = f32(-(1.0))
            C_DONE
        }
        297 -> {
            if ((b((f.param_5) < (1))) != 0) 296 else 295
        }
        298 -> {
            f.iVar2 = ((f.param_5) + (-(1)))
            297
        }
        else -> error("bad C state: $pc")
    }
}

internal fun algorithm_convert_process(param_1: Ptr, param_2: Double, param_3: Double, param_4: Double, param_5: Int, param_6: Ptr, param_7: Double, param_8: Double): Double {
    val f = algorithmconvertprocessFrame(param_1, f32(param_2), f32(param_3), f32(param_4), param_5, param_6, f32(param_7), f32(param_8))
    var pc = 298
    while (true) {
        pc = when (pc / 32) {
            0 -> algorithmconvertprocessStep0(f, pc)
            1 -> algorithmconvertprocessStep1(f, pc)
            2 -> algorithmconvertprocessStep2(f, pc)
            3 -> algorithmconvertprocessStep3(f, pc)
            4 -> algorithmconvertprocessStep4(f, pc)
            5 -> algorithmconvertprocessStep5(f, pc)
            6 -> algorithmconvertprocessStep6(f, pc)
            7 -> algorithmconvertprocessStep7(f, pc)
            8 -> algorithmconvertprocessStep8(f, pc)
            9 -> algorithmconvertprocessStep9(f, pc)
            else -> error("bad C chunk: $pc")
        }
        if (pc == C_DONE) {
            return f.result
        }
    }
}

