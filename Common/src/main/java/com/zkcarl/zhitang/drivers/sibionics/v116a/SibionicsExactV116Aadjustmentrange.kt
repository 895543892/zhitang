@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "LocalVariableName")

package com.zkcarl.zhitang.drivers.sibionics.v116a

internal class adjustmentrangeFrame(var param_1: Ptr, var param_2: Double, var param_3: Double, var param_4: Double, var param_5: Double, var param_6: Double, var param_7: Double, var param_8: Double, var param_9: Double, var param_10: Double, var param_11: Double, var param_12: Double, var param_13: Double, var param_14: Int, var param_15: Double, var param_16: Double, var param_17: Double, var param_18: Double, var param_19: Double, var param_20: Double, var param_21: Double, var param_22: Double, var param_23: Double, var param_24: Double, var param_25: Double, var param_26: Int, var param_27: Double, var param_28: Double, var param_29: Double, var param_30: Double, var param_31: Double) {
    var iVar1: Int = 0
    var bVar2: Int = 0
    var bVar3: Int = 0
    var bVar4: Int = 0
    var bVar5: Int = 0
    var bVar6: Int = 0
    var bVar7: Int = 0
    var bVar8: Int = 0
    var bVar9: Int = 0
    var fVar10: Double = 0.0
    var dVar11: Double = 0.0
    var fVar12: Double = 0.0
    var fVar13: Double = 0.0
    var fVar14: Double = 0.0
    var fVar15: Double = 0.0
    var fVar16: Double = 0.0
    var fVar17: Double = 0.0
    var fVar18: Double = 0.0
    var fVar19: Double = 0.0
    var fVar20: Double = 0.0
    var fVar21: Double = 0.0
    var fVar22: Double = 0.0
    var fVar23: Double = 0.0
    var fVar24: Double = 0.0
    var fVar25: Double = 0.0
    var fVar26: Double = 0.0
    var fVar27: Double = 0.0
    var fVar28: Double = 0.0
    var fVar29: Double = 0.0
    var fVar30: Double = 0.0
    var dVar31: Double = 0.0
    var dVar32: Double = 0.0
    var dVar33: Double = 0.0
    var fVar34: Double = 0.0
    var dVar35: Double = 0.0
    var fVar36: Double = 0.0
    var fVar37: Double = 0.0
    var dVar38: Double = 0.0
    var fVar39: Double = 0.0
    var fVar40: Double = 0.0
    var fVar41: Double = 0.0
    var dVar42: Double = 0.0
    var fVar43: Double = 0.0
    var dVar44: Double = 0.0
    var dVar45: Double = 0.0
    var dVar46: Double = 0.0
    var dVar47: Double = 0.0
    var dVar48: Double = 0.0
    var fVar49: Double = 0.0
    var dVar50: Double = 0.0
    var fVar51: Double = 0.0
    var fVar52: Double = 0.0
    var dVar53: Double = 0.0
    var fVar54: Double = 0.0
    var fVar55: Double = 0.0
    var fVar56: Double = 0.0
    var dVar57: Double = 0.0
    var fVar58: Double = 0.0
    var dVar59: Double = 0.0
    var result: Double = 0.0
}

internal fun adjustmentrangeStep0(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        0 -> {
            1572
        }
        1 -> {
            1581
        }
        2 -> {
            1571
        }
        3 -> {
            1567
        }
        4 -> {
            1320
        }
        5 -> {
            1414
        }
        6 -> {
            1413
        }
        7 -> {
            1412
        }
        8 -> {
            1125
        }
        9 -> {
            1145
        }
        10 -> {
            1187
        }
        11 -> {
            1165
        }
        12 -> {
            1162
        }
        13 -> {
            1154
        }
        14 -> {
            1193
        }
        15 -> {
            1225
        }
        16 -> {
            1246
        }
        17 -> {
            1259
        }
        18 -> {
            1263
        }
        19 -> {
            1273
        }
        20 -> {
            1270
        }
        21 -> {
            1288
        }
        22 -> {
            1297
        }
        23 -> {
            1295
        }
        24 -> {
            1099
        }
        25 -> {
            1077
        }
        26 -> {
            1064
        }
        27 -> {
            1032
        }
        28 -> {
            1031
        }
        29 -> {
            1000
        }
        30 -> {
            998
        }
        31 -> {
            950
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep1(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        32 -> {
            949
        }
        33 -> {
            948
        }
        34 -> {
            947
        }
        35 -> {
            880
        }
        36 -> {
            864
        }
        37 -> {
            862
        }
        38 -> {
            699
        }
        39 -> {
            652
        }
        40 -> {
            638
        }
        41 -> {
            620
        }
        42 -> {
            591
        }
        43 -> {
            590
        }
        44 -> {
            532
        }
        45 -> {
            531
        }
        46 -> {
            530
        }
        47 -> {
            420
        }
        48 -> {
            409
        }
        49 -> {
            369
        }
        50 -> {
            368
        }
        51 -> {
            362
        }
        52 -> {
            299
        }
        53 -> {
            298
        }
        54 -> {
            665
        }
        55 -> {
            231
        }
        56 -> {
            228
        }
        57 -> {
            809
        }
        58 -> {
            174
        }
        59 -> {
            172
        }
        60 -> {
            76
        }
        61 -> {
            67
        }
        62 -> {
            65
        }
        63 -> {
            64
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep2(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        64 -> {
            f.result = f32(f32(f.dVar31))
            C_DONE
        }
        65 -> {
            f.result = f32(f32(((f.dVar57) * (0.25))))
            C_DONE
        }
        66 -> {
            if ((b(((b((f.param_4) < (3.0))) != 0) || ((b(((b((f.param_5) < (3.0))) != 0) && ((b(((b(!((f.bVar6) != 0))) != 0) && ((b((f.bVar4) == (f.bVar2))) != 0))) != 0))) != 0))) != 0) 62 else 63
        }
        67 -> {
            f.dVar31 = ((f.dVar57) * (0.5))
            66
        }
        68 -> {
            f.bVar2 = b((0) != 0)
            61
        }
        69 -> {
            f.bVar6 = b((b((f.dVar57) == (DAT_0012ee78))) != 0)
            68
        }
        70 -> {
            f.bVar4 = b((b((f.dVar57) < (DAT_0012ee78))) != 0)
            69
        }
        71 -> {
            if ((b(((b(!((b((f.dVar57).isNaN())) != 0))) != 0) && ((b(!((b((DAT_0012ee78).isNaN())) != 0))) != 0))) != 0) 70 else 61
        }
        72 -> {
            f.bVar2 = b((1) != 0)
            71
        }
        73 -> {
            f.bVar6 = b((0) != 0)
            72
        }
        74 -> {
            f.bVar4 = b((0) != 0)
            73
        }
        75 -> {
            35
        }
        76 -> {
            if ((b((f.dVar35) < (3.9))) != 0) 75 else 74
        }
        77 -> {
            62
        }
        78 -> {
            if ((b(((b((((f.dVar48) + (f.dVar46))) < (DAT_0012f050))) != 0) && ((b(((b(((b((((f.dVar48) + (f.dVar46))) < (3.0))) != 0) || ((b((((f.dVar48) + (f.dVar38))) < (3.9))) != 0))) != 0) || ((b((((f.dVar48) + (f.dVar53))) < (3.9))) != 0))) != 0))) != 0) 77 else 60
        }
        79 -> {
            f.dVar48 = ((f.dVar57) * (0.25))
            78
        }
        80 -> {
            63
        }
        81 -> {
            if ((b(((b((((f.dVar31) + (f.dVar46))) < (DAT_0012f050))) != 0) && ((b(((b(((b((((f.dVar31) + (f.dVar46))) < (3.0))) != 0) || ((b((((f.dVar31) + (f.dVar38))) < (3.9))) != 0))) != 0) || ((b((((f.dVar31) + (f.dVar53))) < (3.9))) != 0))) != 0))) != 0) 80 else 79
        }
        82 -> {
            f.dVar31 = ((f.dVar57) * (0.5))
            81
        }
        83 -> {
            63
        }
        84 -> {
            if ((b(((b((((f.dVar31) + (f.dVar46))) < (DAT_0012f050))) != 0) && ((b(((b(((b((((f.dVar31) + (f.dVar46))) < (3.0))) != 0) || ((b((((f.dVar31) + (f.dVar38))) < (3.9))) != 0))) != 0) || ((b((((f.dVar31) + (f.dVar53))) < (3.9))) != 0))) != 0))) != 0) 83 else 82
        }
        85 -> {
            f.dVar31 = ((f.dVar57) * (0.75))
            84
        }
        86 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        87 -> {
            if ((b((f.fVar30) < (3.9))) != 0) 86 else 85
        }
        88 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        89 -> {
            if ((b((f.fVar58) < (3.0))) != 0) 88 else 87
        }
        90 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        91 -> {
            if ((b((f.fVar24) < (3.5))) != 0) 90 else 89
        }
        92 -> {
            if ((b((f.fVar58) < (DAT_0012f050))) != 0) 91 else 85
        }
        93 -> {
            36
        }
        94 -> {
            f.bVar2 = b((0) != 0)
            93
        }
        95 -> {
            f.bVar6 = b((b((f.dVar57) == (DAT_0012ee78))) != 0)
            94
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep3(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        96 -> {
            f.bVar4 = b((b((f.dVar57) < (DAT_0012ee78))) != 0)
            95
        }
        97 -> {
            if ((b(((b(!((b((f.dVar57).isNaN())) != 0))) != 0) && ((b(!((b((DAT_0012ee78).isNaN())) != 0))) != 0))) != 0) 96 else 93
        }
        98 -> {
            f.bVar2 = b((1) != 0)
            97
        }
        99 -> {
            f.bVar6 = b((0) != 0)
            98
        }
        100 -> {
            f.bVar4 = b((0) != 0)
            99
        }
        101 -> {
            37
        }
        102 -> {
            if ((b((f.dVar35) < (3.9))) != 0) 101 else 100
        }
        103 -> {
            30
        }
        104 -> {
            if ((b((((f.dVar32) + (f.dVar46))) < (3.5))) != 0) 103 else 102
        }
        105 -> {
            f.dVar32 = ((f.dVar57) * (0.25))
            104
        }
        106 -> {
            63
        }
        107 -> {
            if ((b(((b((((f.dVar31) + (f.dVar46))) < (3.5))) != 0) || ((run { run { f.dVar31 = ((f.dVar57) * (0.5)); ((f.dVar57) * (0.5)) }; b((((f.dVar31) + (f.dVar46))) < (3.5)) }) != 0))) != 0) 106 else 105
        }
        108 -> {
            f.dVar31 = ((f.dVar57) * (0.75))
            107
        }
        109 -> {
            if ((b(((b(((b((f.param_16) <= (f.param_5))) != 0) || ((b((f.param_16) <= (f.param_3))) != 0))) != 0) || ((b((f.param_16) <= (f.param_4))) != 0))) != 0) 108 else 92
        }
        110 -> {
            30
        }
        111 -> {
            62
        }
        112 -> {
            30
        }
        113 -> {
            62
        }
        114 -> {
            if ((b(((b((f.param_4) < (3.0))) != 0) || ((b(((b((f.param_5) < (3.0))) != 0) && ((b((DAT_0012ee78) < (f.dVar57))) != 0))) != 0))) != 0) 113 else 112
        }
        115 -> {
            62
        }
        116 -> {
            if ((b((DAT_0012ee78) <= (f.dVar57))) != 0) 115 else 112
        }
        117 -> {
            if ((b((3.9) <= (f.dVar35))) != 0) 114 else 116
        }
        118 -> {
            if ((b(((b((DAT_0012f030) <= (((f.dVar48) + (f.dVar46))))) != 0) || ((b(((b(((b((3.5) <= (((f.dVar48) + (f.dVar38))))) != 0) && ((b((DAT_0012f030) <= (((f.dVar48) + (f.dVar53))))) != 0))) != 0) && ((b((3.0) <= (((f.dVar48) + (f.dVar46))))) != 0))) != 0))) != 0) 117 else 111
        }
        119 -> {
            f.dVar48 = ((f.dVar57) * (0.25))
            118
        }
        120 -> {
            30
        }
        121 -> {
            if ((b(((b((f.dVar31) < (DAT_0012f030))) != 0) && ((b(((b(((b((((f.dVar32) + (f.dVar38))) < (3.5))) != 0) || ((b((((f.dVar32) + (f.dVar53))) < (DAT_0012f030))) != 0))) != 0) || ((b((f.dVar31) < (3.0))) != 0))) != 0))) != 0) 120 else 119
        }
        122 -> {
            f.result = f32(f32(f.dVar42))
            C_DONE
        }
        123 -> {
            if ((b(((b(((b(((b((f.fVar28) <= (DAT_0012ee78))) != 0) && ((b((f.fVar27) <= (DAT_0012ee78))) != 0))) != 0) && ((b(((b((f.fVar23) <= (DAT_0012ee78))) != 0) || ((b(((b((f.fVar22) <= (2.0))) != 0) || ((b((3.9) <= (f.dVar48))) != 0))) != 0))) != 0))) != 0) || ((b(((b((f.dVar50) < (DAT_0012f030))) != 0) && ((b(((b(((b((((f.dVar42) + (f.dVar38))) < (3.5))) != 0) || ((b((((f.dVar42) + (f.dVar53))) < (DAT_0012f030))) != 0))) != 0) || ((b((f.dVar50) < (3.0))) != 0))) != 0))) != 0))) != 0) 122 else 121
        }
        124 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        125 -> {
            if ((b(((b((f.dVar50) < (f.dVar48))) != 0) && ((b((((f.dVar42) + (f.dVar53))) < (f.dVar48))) != 0))) != 0) 124 else 123
        }
        126 -> {
            f.dVar50 = ((f.dVar42) + (f.dVar46))
            125
        }
        127 -> {
            f.dVar42 = ((f.dVar57) * (0.75))
            126
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep4(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        128 -> {
            if ((b(((b((f.dVar31) < (f.dVar48))) != 0) || ((b((((f.dVar32) + (f.dVar53))) < (f.dVar48))) != 0))) != 0) 127 else 110
        }
        129 -> {
            f.dVar31 = ((f.dVar32) + (f.dVar46))
            128
        }
        130 -> {
            f.dVar32 = ((f.dVar57) * (0.5))
            129
        }
        131 -> {
            59
        }
        132 -> {
            if ((b(((b(((b((2.5) <= (f.param_3))) != 0) && ((b((2.5) <= (f.param_4))) != 0))) != 0) && ((b((2.5) <= (f.param_5))) != 0))) != 0) 131 else 130
        }
        133 -> {
            30
        }
        134 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        135 -> {
            if ((b((f.dVar57) < (DAT_0012ef38))) != 0) 134 else 133
        }
        136 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        137 -> {
            if ((b((((f.dVar32) + (f.dVar46))) < (3.0))) != 0) 136 else 133
        }
        138 -> {
            f.dVar32 = ((f.dVar57) * (0.75))
            137
        }
        139 -> {
            63
        }
        140 -> {
            if ((b((3.0) <= (((f.dVar31) + (f.dVar46))))) != 0) 139 else 138
        }
        141 -> {
            f.dVar31 = ((f.dVar57) * (0.5))
            140
        }
        142 -> {
            if ((b((DAT_0012f030) <= (((f.dVar32) + (f.dVar46))))) != 0) 135 else 141
        }
        143 -> {
            f.dVar32 = ((f.dVar57) * (0.25))
            142
        }
        144 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        145 -> {
            if ((b(((b(((b((f.fVar28) <= (0.7))) != 0) && ((b((f.fVar27) <= (0.7))) != 0))) != 0) && ((b((f.fVar23) <= (0.7))) != 0))) != 0) 144 else 143
        }
        146 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        147 -> {
            if ((b((3.9) <= (f.dVar48))) != 0) 146 else 145
        }
        148 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        149 -> {
            if ((b((f.dVar44) <= (1.2))) != 0) 148 else 147
        }
        150 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        151 -> {
            if ((b((f.dVar48) <= (2.8))) != 0) 150 else 149
        }
        152 -> {
            33
        }
        153 -> {
            if ((b(((b(((b(((b(((b((60.0) < (f.param_20))) != 0) && ((b((3.0) < (f.param_16))) != 0))) != 0) && ((b(((b((DAT_0012f058) < (f.dVar57))) != 0) && ((b(((b(((b((f.param_3) < (2.0))) != 0) || ((b((f.param_4) < (2.0))) != 0))) != 0) || ((b(((b((f.param_5) < (2.0))) != 0) && ((b((3.0) < (f.fVar36))) != 0))) != 0))) != 0))) != 0))) != 0) || ((b(((b((4.5) < (f.param_16))) != 0) && ((b(((b(((b((60.0) < (f.param_20))) != 0) && ((b(((b(((b((f.dVar46) < (2.8))) != 0) || ((b((f.dVar53) < (2.8))) != 0))) != 0) || ((b((f.dVar38) < (2.8))) != 0))) != 0))) != 0) && ((b((3.0) < (f.fVar36))) != 0))) != 0))) != 0))) != 0) || ((b(((b((3.0) < (f.param_16))) != 0) && ((b(((b(((b(((b((9.0) < (f.param_23))) != 0) || ((b(((b((DAT_0012f070) < (f.dVar44))) != 0) && ((b((7.8) < (f.dVar59))) != 0))) != 0))) != 0) && ((b((f.dVar48) < (3.8))) != 0))) != 0) && ((b((DAT_0012ee90) < (f.dVar44))) != 0))) != 0))) != 0))) != 0) 152 else 151
        }
        154 -> {
            if ((b(((b(((b((3.9) <= (f.dVar46))) != 0) || ((b((f.dVar57) <= (DAT_0012f058))) != 0))) != 0) || ((b(((b((DAT_0012f048) <= (f.dVar48))) != 0) || ((b(((b(((b((f.fVar22) <= (1.5))) != 0) || ((b(((b(((b((3.5) <= (f.param_3))) != 0) && ((b((3.5) <= (f.param_4))) != 0))) != 0) && ((b((3.5) <= (f.param_5))) != 0))) != 0))) != 0) || ((b((f.fVar36) <= (3.0))) != 0))) != 0))) != 0))) != 0) 153 else 132
        }
        155 -> {
            63
        }
        156 -> {
            32
        }
        157 -> {
            if ((b((((f.dVar31) + (f.dVar46))) <= (3.5))) != 0) 156 else 155
        }
        158 -> {
            f.dVar31 = ((f.dVar57) * (0.25))
            157
        }
        159 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep5(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        160 -> {
            if ((b((f.fVar58) <= (3.5))) != 0) 159 else 158
        }
        161 -> {
            f.result = f32(0.0)
            C_DONE
        }
        162 -> {
            if ((b(((b((3.5) <= (f.fVar58))) != 0) && ((b((3.5) <= (f.fVar24))) != 0))) != 0) 161 else 160
        }
        163 -> {
            if ((b(((b((DAT_0012f048) < (f.dVar31))) != 0) && ((b(((b((DAT_0012f058) < (f.dVar57))) != 0) && ((b(((b(((b((f.dVar46) < (3.3))) != 0) || ((b((f.dVar53) < (3.3))) != 0))) != 0) || ((b((f.dVar38) < (3.3))) != 0))) != 0))) != 0))) != 0) 162 else 154
        }
        164 -> {
            30
        }
        165 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        166 -> {
            if ((b((((f.dVar32) + (f.dVar46))) <= (3.0))) != 0) 165 else 164
        }
        167 -> {
            f.dVar32 = ((f.dVar57) * (0.75))
            166
        }
        168 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        169 -> {
            if ((b((f32((f.fVar54) + (f.param_16))) <= (DAT_0012f098))) != 0) 168 else 167
        }
        170 -> {
            if ((b(((b((0.35) < (f.dVar47))) != 0) && ((b((f.fVar36) < (4.0))) != 0))) != 0) 169 else 163
        }
        171 -> {
            if ((b(((b(((b((3.9) <= (f.dVar38))) != 0) || ((b((3.9) <= (f.dVar46))) != 0))) != 0) || ((b(((b((3.9) <= (f.dVar53))) != 0) || ((b((f.dVar31) <= (3.9))) != 0))) != 0))) != 0) 170 else 109
        }
        172 -> {
            f.result = f32(((f.fVar54) * (0.75)))
            C_DONE
        }
        173 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        174 -> {
            if ((b((f32((f.fVar54) + (f.param_16))) <= (4.8))) != 0) 173 else 59
        }
        175 -> {
            60
        }
        176 -> {
            62
        }
        177 -> {
            if ((b(((b((((f.dVar31) + (f.dVar46))) < (DAT_0012f030))) != 0) && ((b(((b(((b((((f.dVar31) + (f.dVar38))) < (DAT_0012f030))) != 0) || ((b((((f.dVar31) + (f.dVar53))) < (DAT_0012f030))) != 0))) != 0) || ((b((f.dVar48) < (2.8))) != 0))) != 0))) != 0) 176 else 175
        }
        178 -> {
            f.dVar31 = ((f.dVar57) * (0.25))
            177
        }
        179 -> {
            63
        }
        180 -> {
            if ((b(((b((f.dVar48) < (DAT_0012f030))) != 0) && ((b(((b(((b((((f.dVar31) + (f.dVar38))) < (DAT_0012f030))) != 0) || ((b((((f.dVar31) + (f.dVar53))) < (DAT_0012f030))) != 0))) != 0) || ((b((f.dVar48) < (2.8))) != 0))) != 0))) != 0) 179 else 178
        }
        181 -> {
            f.dVar48 = ((f.dVar31) + (f.dVar46))
            180
        }
        182 -> {
            f.dVar31 = ((f.dVar57) * (0.5))
            181
        }
        183 -> {
            63
        }
        184 -> {
            if ((b(((b((((f.dVar31) + (f.dVar46))) < (DAT_0012f030))) != 0) && ((b(((b(((b((((f.dVar31) + (f.dVar38))) < (DAT_0012f030))) != 0) || ((b((((f.dVar31) + (f.dVar53))) < (DAT_0012f030))) != 0))) != 0) || ((b((((f.dVar31) + (f.dVar46))) < (2.8))) != 0))) != 0))) != 0) 183 else 182
        }
        185 -> {
            f.dVar31 = ((f.dVar57) * (0.75))
            184
        }
        186 -> {
            31
        }
        187 -> {
            33
        }
        188 -> {
            32
        }
        189 -> {
            if ((b((f.dVar57) < (DAT_0012ee78))) != 0) 188 else 187
        }
        190 -> {
            if ((b((f.dVar35) < (3.9))) != 0) 189 else 186
        }
        191 -> {
            63
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep6(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        192 -> {
            if ((b(((b((((f.dVar31) + (f.dVar46))) < (3.5))) != 0) && ((b(((b(((b((((f.dVar31) + (f.dVar38))) < (3.5))) != 0) || ((b((((f.dVar31) + (f.dVar53))) < (3.5))) != 0))) != 0) || ((b((((f.dVar31) + (f.dVar46))) < (3.0))) != 0))) != 0))) != 0) 191 else 190
        }
        193 -> {
            f.dVar31 = ((f.dVar57) * (0.25))
            192
        }
        194 -> {
            63
        }
        195 -> {
            if ((b(((b((((f.dVar31) + (f.dVar46))) < (3.5))) != 0) && ((b(((b(((b((((f.dVar31) + (f.dVar38))) < (3.5))) != 0) || ((b((((f.dVar31) + (f.dVar53))) < (3.5))) != 0))) != 0) || ((b((((f.dVar31) + (f.dVar46))) < (3.0))) != 0))) != 0))) != 0) 194 else 193
        }
        196 -> {
            f.dVar31 = ((f.dVar57) * (0.5))
            195
        }
        197 -> {
            63
        }
        198 -> {
            if ((b(((b((((f.dVar31) + (f.dVar46))) < (3.5))) != 0) && ((b(((b(((b((((f.dVar31) + (f.dVar38))) < (3.5))) != 0) || ((b((((f.dVar31) + (f.dVar53))) < (3.5))) != 0))) != 0) || ((b((((f.dVar31) + (f.dVar46))) < (3.0))) != 0))) != 0))) != 0) 197 else 196
        }
        199 -> {
            f.dVar31 = ((f.dVar57) * (0.75))
            198
        }
        200 -> {
            if ((b(((b((f.dVar46) < (DAT_0012f038))) != 0) || ((b((f.param_16) < (2.5))) != 0))) != 0) 199 else 190
        }
        201 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        202 -> {
            if ((b((((((f.dVar57) * (0.75))) + (f.dVar46))) < (3.0))) != 0) 201 else 200
        }
        203 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        204 -> {
            if ((b((f.fVar30) < (3.5))) != 0) 203 else 202
        }
        205 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        206 -> {
            if ((b((f.fVar24) < (3.5))) != 0) 205 else 204
        }
        207 -> {
            if ((b(((b(((b((f.dVar46) < (DAT_0012f038))) != 0) || ((b((f.param_16) < (2.5))) != 0))) != 0) && ((b((f.fVar58) < (3.5))) != 0))) != 0) 206 else 200
        }
        208 -> {
            if ((b((6.0) < (f.param_23))) != 0) 207 else 190
        }
        209 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        210 -> {
            if ((b((f32((f.fVar54) + (f.param_16))) <= (DAT_0012f038))) != 0) 209 else 208
        }
        211 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        212 -> {
            if ((b((f.fVar58) <= (DAT_0012f030))) != 0) 211 else 210
        }
        213 -> {
            32
        }
        214 -> {
            if ((b(((b(((b(((b((2.3) < (f.param_17))) != 0) && ((b((f.dVar48) < (DAT_0012f070))) != 0))) != 0) && ((b((1.0) < (f.fVar22))) != 0))) != 0) && ((b((f.dVar47) < (0.3))) != 0))) != 0) 213 else 212
        }
        215 -> {
            if ((b(((b((f.fVar58) < (3.5))) != 0) || ((b((f.fVar30) < (3.5))) != 0))) != 0) 214 else 185
        }
        216 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        217 -> {
            if ((b((f.dVar57) <= (0.7))) != 0) 216 else 215
        }
        218 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        219 -> {
            if ((b((f.param_23) <= (7.0))) != 0) 218 else 217
        }
        220 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        221 -> {
            if ((b((DAT_0012f070) <= (f.dVar32))) != 0) 220 else 219
        }
        222 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        223 -> {
            if ((b((f.dVar44) <= (DAT_0012ef38))) != 0) 222 else 221
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep7(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        224 -> {
            if ((b((f.dVar44) <= (0.7))) != 0) 223 else 217
        }
        225 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        226 -> {
            if ((b((3.9) <= (f.dVar48))) != 0) 225 else 224
        }
        227 -> {
            if ((b(((b((f.param_20) <= (60.0))) != 0) || ((b((f.dVar47) <= (0.3))) != 0))) != 0) 226 else 58
        }
        228 -> {
            f.result = f32(f32(f.dVar31))
            C_DONE
        }
        229 -> {
            55
        }
        230 -> {
            if ((b(((b((f.param_4) < (3.0))) != 0) || ((b(((b((f.param_5) < (3.0))) != 0) && ((b((DAT_0012ee78) < (f.dVar57))) != 0))) != 0))) != 0) 229 else 56
        }
        231 -> {
            f.result = f32(f32(f.dVar48))
            C_DONE
        }
        232 -> {
            if ((b((DAT_0012ee78) <= (f.dVar57))) != 0) 55 else 56
        }
        233 -> {
            if ((b((3.9) <= (f.dVar35))) != 0) 230 else 232
        }
        234 -> {
            f.dVar31 = ((f.dVar57) * (0.5))
            233
        }
        235 -> {
            f.dVar48 = ((f.dVar57) * (0.25))
            234
        }
        236 -> {
            55
        }
        237 -> {
            if ((b(((b((f.dVar46) < (3.5))) != 0) && ((b(((b((f.dVar53) < (3.9))) != 0) || ((b((f.dVar46) < (3.3))) != 0))) != 0))) != 0) 236 else 235
        }
        238 -> {
            f.dVar48 = ((f.dVar57) * (0.25))
            237
        }
        239 -> {
            56
        }
        240 -> {
            if ((b(((b((f.dVar53) < (3.9))) != 0) || ((run { run { f.dVar46 = ((((f.dVar57) * (0.25))) + (f.dVar46)); ((((f.dVar57) * (0.25))) + (f.dVar46)) }; b((f.dVar46) < (3.3)) }) != 0))) != 0) 239 else 238
        }
        241 -> {
            f.dVar46 = ((((f.dVar57) * (0.25))) + (f.dVar46))
            238
        }
        242 -> {
            if ((b((((f.dVar31) + (f.dVar46))) < (3.5))) != 0) 240 else 241
        }
        243 -> {
            55
        }
        244 -> {
            if ((b(((b((((f.dVar48) + (f.dVar46))) < (3.5))) != 0) && ((b(((b((f.dVar53) < (3.9))) != 0) || ((b((((((f.dVar57) * (0.25))) + (f.dVar46))) < (3.3))) != 0))) != 0))) != 0) 243 else 242
        }
        245 -> {
            f.dVar53 = ((f.dVar31) + (f.dVar53))
            244
        }
        246 -> {
            f.dVar31 = ((f.dVar57) * (0.5))
            245
        }
        247 -> {
            f.dVar48 = ((f.dVar57) * (0.75))
            246
        }
        248 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        249 -> {
            if ((b((f.fVar58) < (3.3))) != 0) 248 else 247
        }
        250 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        251 -> {
            if ((b((f.fVar30) < (3.9))) != 0) 250 else 249
        }
        252 -> {
            if ((b((f.fVar58) < (3.5))) != 0) 251 else 247
        }
        253 -> {
            52
        }
        254 -> {
            56
        }
        255 -> {
            52
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep8(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        256 -> {
            if ((b((DAT_0012ee78) <= (f.dVar57))) != 0) 255 else 254
        }
        257 -> {
            52
        }
        258 -> {
            56
        }
        259 -> {
            if ((b(((b((3.0) <= (f.param_4))) != 0) && ((b(((b((3.0) <= (f.param_5))) != 0) || ((b((f.dVar57) <= (DAT_0012ee78))) != 0))) != 0))) != 0) 258 else 257
        }
        260 -> {
            if ((b((3.9) <= (f.dVar35))) != 0) 259 else 256
        }
        261 -> {
            if ((b(((b((DAT_0012f050) <= (f.dVar38))) != 0) || ((b((3.9) <= (((f.dVar32) + (f.dVar53))))) != 0))) != 0) 260 else 253
        }
        262 -> {
            f.dVar32 = ((f.dVar57) * (0.25))
            261
        }
        263 -> {
            56
        }
        264 -> {
            if ((b(((b(((b((f.dVar48) < (DAT_0012f050))) != 0) || ((run { run { f.dVar38 = ((((f.dVar57) * (0.25))) + (f.dVar46)); ((((f.dVar57) * (0.25))) + (f.dVar46)) }; b((f.dVar38) < (DAT_0012f030)) }) != 0))) != 0) && ((b(((b((((f.dVar31) + (f.dVar53))) < (3.9))) != 0) || ((run { run { f.dVar38 = ((((f.dVar57) * (0.25))) + (f.dVar46)); ((((f.dVar57) * (0.25))) + (f.dVar46)) }; b((f.dVar38) < (3.0)) }) != 0))) != 0))) != 0) 263 else 262
        }
        265 -> {
            52
        }
        266 -> {
            if ((b(((b(((b((f.dVar38) < (DAT_0012f050))) != 0) || ((b((f.dVar48) < (DAT_0012f030))) != 0))) != 0) && ((b(((b((((f.dVar31) + (f.dVar53))) < (3.9))) != 0) || ((b((f.dVar48) < (3.0))) != 0))) != 0))) != 0) 265 else 264
        }
        267 -> {
            f.dVar48 = ((f.dVar31) + (f.dVar46))
            266
        }
        268 -> {
            f.dVar31 = ((f.dVar57) * (0.5))
            267
        }
        269 -> {
            f.dVar32 = ((f.dVar57) * (0.75))
            268
        }
        270 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        271 -> {
            if ((b((f.dVar38) < (3.0))) != 0) 270 else 269
        }
        272 -> {
            f.dVar38 = ((((f.dVar57) * (0.75))) + (f.dVar46))
            271
        }
        273 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        274 -> {
            if ((b((((((f.dVar57) * (0.5))) + (f.dVar53))) < (3.9))) != 0) 273 else 272
        }
        275 -> {
            if ((b(((b((f.fVar58) < (DAT_0012f050))) != 0) || ((run { run { f.dVar38 = ((((f.dVar57) * (0.75))) + (f.dVar46)); ((((f.dVar57) * (0.75))) + (f.dVar46)) }; b((f.dVar38) < (DAT_0012f030)) }) != 0))) != 0) 274 else 269
        }
        276 -> {
            if ((b(((b(((b((f.param_5) < (f.param_16))) != 0) && ((b((f.param_3) < (f.param_16))) != 0))) != 0) && ((b((f.param_4) < (f.param_16))) != 0))) != 0) 275 else 252
        }
        277 -> {
            45
        }
        278 -> {
            f.result = f32(f32(f.dVar57))
            C_DONE
        }
        279 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        280 -> {
            if ((f.bVar2) != 0) 279 else 278
        }
        281 -> {
            f.bVar2 = b((b((f.fVar58) < (3.5))) != 0)
            280
        }
        282 -> {
            if ((b(((b((f.fVar30) < (3.5))) != 0) && ((run { run { f.bVar2 = b((0) != 0); b((0) != 0) }; b(!((b((f.fVar58).isNaN())) != 0)) }) != 0))) != 0) 281 else 280
        }
        283 -> {
            f.bVar2 = b((0) != 0)
            282
        }
        284 -> {
            if ((b(((b((f.dVar48) <= (2.9))) != 0) || ((b(((b((f.dVar45) <= (DAT_0012f058))) != 0) && ((b(((b((f.dVar50) <= (DAT_0012f058))) != 0) && ((b((f.dVar11) <= (DAT_0012f058))) != 0))) != 0))) != 0))) != 0) 283 else 277
        }
        285 -> {
            46
        }
        286 -> {
            if ((b(((b(((b(((b((2.5) <= (f.param_3))) != 0) && ((b((2.5) <= (f.param_4))) != 0))) != 0) && ((b((2.5) <= (f.param_5))) != 0))) != 0) || ((run { run { f.dVar57 = ((f.dVar57) * (0.75)); ((f.dVar57) * (0.75)) }; b(((b((3.5) <= (((f.dVar57) + (f.dVar46))))) != 0) || ((b((4.0) <= (((f.dVar57) + (f.dVar53))))) != 0)) }) != 0))) != 0) 285 else 284
        }
        287 -> {
            if ((b(((b((f.dVar48) <= (4.1))) != 0) || ((b(((b(((b((3.4) <= (f.dVar53))) != 0) && ((b((3.4) <= (f.dVar38))) != 0))) != 0) && ((b((3.4) <= (f.dVar48))) != 0))) != 0))) != 0) 286 else 277
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep9(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        288 -> {
            46
        }
        289 -> {
            if ((b((f.fVar58) < (DAT_0012f050))) != 0) 288 else 277
        }
        290 -> {
            f.result = f32(((f.fVar54) * (0.5)))
            C_DONE
        }
        291 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        292 -> {
            if ((b(((b((f.dVar44) <= (1.2))) != 0) || ((b((f.dVar48) >= (3.9))) != 0))) != 0) 291 else 290
        }
        293 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        294 -> {
            if ((b(((b((f.fVar23) <= (DAT_0012f058))) != 0) && ((b((f.fVar12) <= (DAT_0012f058))) != 0))) != 0) 293 else 292
        }
        295 -> {
            if ((b(((b(((b(((b((2.5) <= (f.param_3))) != 0) || ((b((f.dVar57) <= (DAT_0012ee78))) != 0))) != 0) && ((b(((b((2.5) <= (f.param_4))) != 0) || ((run { run { f.fVar58 = f32(f.fVar30); f32(f.fVar30) }; b((f.dVar57) <= (DAT_0012ee78)) }) != 0))) != 0))) != 0) && ((b(((b((2.5) <= (f.param_5))) != 0) || ((run { run { f.fVar58 = f32(f.fVar24); f32(f.fVar24) }; b((f.dVar57) <= (DAT_0012ee78)) }) != 0))) != 0))) != 0) 294 else 289
        }
        296 -> {
            if ((b(((b((2.8) <= (f.dVar46))) != 0) || ((b(((b(((b(((b((f.param_4) <= (f.param_3))) != 0) || ((b((f.param_5) <= (f.param_4))) != 0))) != 0) || ((b((3.5) <= (f.param_31))) != 0))) != 0) || ((b(((b((3.5) <= (f.fVar58))) != 0) || ((b((f32((f.param_18) - (f.param_17))) <= (DAT_0012f040))) != 0))) != 0))) != 0))) != 0) 287 else 295
        }
        297 -> {
            if ((b(((b((3.9) <= (f.dVar46))) != 0) || ((b(((b((3.9) <= (f.dVar53))) != 0) || ((b((3.9) <= (f.dVar38))) != 0))) != 0))) != 0) 296 else 276
        }
        298 -> {
            f.result = f32(((f.fVar54) * (0.25)))
            C_DONE
        }
        299 -> {
            f.result = f32(f32(f.dVar32))
            C_DONE
        }
        300 -> {
            if ((b(((b(((b((f.dVar38) < (3.9))) != 0) && ((b((f.param_16) < (4.5))) != 0))) != 0) && ((b(((b((3.0) <= (f.param_5))) != 0) || ((b((f.dVar42) <= (6.3))) != 0))) != 0))) != 0) 52 else 53
        }
        301 -> {
            43
        }
        302 -> {
            f.fVar49 = f32(f32(f.dVar31))
            301
        }
        303 -> {
            f.bVar3 = b((0) != 0)
            302
        }
        304 -> {
            f.bVar6 = b((b((f.param_16) == (3.0))) != 0)
            303
        }
        305 -> {
            f.bVar2 = b((b((f.param_16) < (3.0))) != 0)
            304
        }
        306 -> {
            if ((b(!((b((f.param_16).isNaN())) != 0))) != 0) 305 else 302
        }
        307 -> {
            f.bVar3 = b((1) != 0)
            306
        }
        308 -> {
            f.bVar6 = b((0) != 0)
            307
        }
        309 -> {
            f.bVar2 = b((0) != 0)
            308
        }
        310 -> {
            if ((b(((b(!((f.bVar5) != 0))) != 0) && ((b((f.bVar4) == (f.bVar7))) != 0))) != 0) 309 else 302
        }
        311 -> {
            f.bVar3 = b((0) != 0)
            310
        }
        312 -> {
            f.bVar6 = b((1) != 0)
            311
        }
        313 -> {
            f.bVar2 = b((0) != 0)
            312
        }
        314 -> {
            f.bVar7 = b((0) != 0)
            313
        }
        315 -> {
            f.bVar5 = b((b((f.fVar22) == (1.5))) != 0)
            314
        }
        316 -> {
            f.bVar4 = b((b((f.fVar22) < (1.5))) != 0)
            315
        }
        317 -> {
            if ((b(!((b((f.fVar22).isNaN())) != 0))) != 0) 316 else 313
        }
        318 -> {
            f.bVar7 = b((1) != 0)
            317
        }
        319 -> {
            f.bVar5 = b((0) != 0)
            318
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep10(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        320 -> {
            f.bVar4 = b((0) != 0)
            319
        }
        321 -> {
            if ((b((f.param_20) < (42.0))) != 0) 320 else 313
        }
        322 -> {
            f.bVar7 = b((0) != 0)
            321
        }
        323 -> {
            f.bVar5 = b((1) != 0)
            322
        }
        324 -> {
            f.bVar4 = b((0) != 0)
            323
        }
        325 -> {
            51
        }
        326 -> {
            if ((b(((b(((b(((b((3.5) < (f.param_3))) != 0) && ((b((3.5) < (f.param_4))) != 0))) != 0) && ((b(((b((f.param_5) < (3.0))) != 0) && ((b((0.5) < (((kotlin.math.abs(f.fVar39)) - (kotlin.math.abs(f.fVar13)))))) != 0))) != 0))) != 0) || ((b(((b(((b((f.param_5) < (3.0))) != 0) && ((b((0.5) < (f.fVar49))) != 0))) != 0) && ((b(((b(((b((f.fVar12) < (0.3))) != 0) && ((b(((b((f.param_16) < (3.0))) != 0) && ((b((DAT_0012ef38) < (f.fVar18))) != 0))) != 0))) != 0) || ((b(((b(((b((3.0) < (f.param_3))) != 0) && ((b((2.3) < (f.dVar48))) != 0))) != 0) && ((b(((b(((b((1.2) < (f.dVar44))) != 0) || ((b((0.35) < (f.fVar18))) != 0))) != 0) || ((b((8.5) < (f.param_22))) != 0))) != 0))) != 0))) != 0))) != 0))) != 0) 325 else 324
        }
        327 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        328 -> {
            if ((b((-(0.5)) <= (f.fVar39))) != 0) 327 else 326
        }
        329 -> {
            49
        }
        330 -> {
            f.result = f32(0.0)
            C_DONE
        }
        331 -> {
            if ((b(((b((3.5) < (f.param_16))) != 0) && ((b((2.0) < (f.fVar22))) != 0))) != 0) 330 else 329
        }
        332 -> {
            52
        }
        333 -> {
            if ((b(((b(((b((2.4) <= (f.dVar53))) != 0) && ((b(((b((2.4) <= (f.dVar46))) != 0) && ((b((2.4) <= (f.dVar38))) != 0))) != 0))) != 0) || ((b((f.dVar48) <= (2.9))) != 0))) != 0) 332 else 331
        }
        334 -> {
            if ((b(((b(((b(((b(((b((f.dVar48) < (3.9))) != 0) && ((b((10.0) < (f.param_19))) != 0))) != 0) && ((b((DAT_0012ee90) < (f.dVar44))) != 0))) != 0) && ((b((7.5) < (f.param_23))) != 0))) != 0) && ((b(((b(((b((f.param_4) < (3.0))) != 0) || ((b((f.param_3) < (3.0))) != 0))) != 0) || ((b((f.param_5) < (3.0))) != 0))) != 0))) != 0) 333 else 324
        }
        335 -> {
            52
        }
        336 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        337 -> {
            if ((b((f.param_19) < (10.0))) != 0) 336 else 335
        }
        338 -> {
            51
        }
        339 -> {
            if ((b(((b(((b((f.param_4) <= (f.param_3))) != 0) || ((b((f.param_5) <= (f.param_4))) != 0))) != 0) || ((b((7.5) <= (f.param_22))) != 0))) != 0) 338 else 337
        }
        340 -> {
            if ((b(((b(((b((f.dVar53) < (2.8))) != 0) && ((b((0.5) < (f.fVar39))) != 0))) != 0) && ((b(((b((0.6) < (f.fVar39))) != 0) && ((b(((b(((b((60.0) < (f.param_20))) != 0) && ((b((f.param_19) < (11.0))) != 0))) != 0) && ((b(((b((3.9) < (f.dVar48))) != 0) && ((b((6.0) < (f.param_22))) != 0))) != 0))) != 0))) != 0))) != 0) 339 else 334
        }
        341 -> {
            51
        }
        342 -> {
            if ((b(((b(((b(((b((0.6) < (f.fVar39))) != 0) && ((b((f.param_16) < (3.0))) != 0))) != 0) && ((b((11.0) < (f.param_19))) != 0))) != 0) && ((b((8.6) < (f.dVar42))) != 0))) != 0) 341 else 340
        }
        343 -> {
            52
        }
        344 -> {
            if ((b(((b(((b((f.param_19) < (9.0))) != 0) && ((b((0.6) < (f.fVar13))) != 0))) != 0) && ((b(((b((f.param_16) < (3.0))) != 0) && ((b((6.0) < (f.param_22))) != 0))) != 0))) != 0) 343 else 342
        }
        345 -> {
            if ((b((0.5) < (f.fVar39))) != 0) 344 else 340
        }
        346 -> {
            52
        }
        347 -> {
            51
        }
        348 -> {
            if ((b(((b((11.0) <= (f.param_19))) != 0) || ((b((7.5) <= (f.param_22))) != 0))) != 0) 347 else 346
        }
        349 -> {
            if ((b(((b(((b((DAT_0012f058) < (f.fVar39))) != 0) && ((b((0.6) < (f.fVar13))) != 0))) != 0) && ((b((3.0) < (f.param_16))) != 0))) != 0) 348 else 345
        }
        350 -> {
            if ((b((f.param_4) < (2.5))) != 0) 349 else 340
        }
        351 -> {
            52
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep11(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        352 -> {
            51
        }
        353 -> {
            if ((b((10.5) <= (f.param_19))) != 0) 352 else 351
        }
        354 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        355 -> {
            if ((b((f.fVar49) <= (1.0))) != 0) 354 else 351
        }
        356 -> {
            if ((b(((b((f.param_5) <= (f.param_4))) != 0) || ((b((2.4) <= (f.dVar38))) != 0))) != 0) 353 else 355
        }
        357 -> {
            if ((b(((b(((b((f.param_4) < (3.0))) != 0) && ((b((f.param_5) < (3.0))) != 0))) != 0) && ((b(((b((0.5) < (f.fVar49))) != 0) && ((b(((b((f.param_16) < (3.0))) != 0) && ((b((DAT_0012ef38) < (f.fVar18))) != 0))) != 0))) != 0))) != 0) 356 else 350
        }
        358 -> {
            51
        }
        359 -> {
            if ((b(((b(((b(((b(((b((3.5) < (f.param_3))) != 0) && ((b((3.5) < (f.param_5))) != 0))) != 0) && ((b((f.param_4) < (3.0))) != 0))) != 0) && ((b((0.5) < (f32((f.fVar49) - (f.fVar27))))) != 0))) != 0) || ((b(((b(((b((DAT_0012ef60) < (f.fVar49))) != 0) && ((b((3.5) < (f.param_3))) != 0))) != 0) && ((b(((b((3.5) < (f.param_5))) != 0) && ((b(((b(((b((f.dVar53) < (DAT_0012f080))) != 0) && ((b((DAT_0012ee88) < (f.dVar44))) != 0))) != 0) && ((b((8.5) < (f.param_23))) != 0))) != 0))) != 0))) != 0))) != 0) 358 else 357
        }
        360 -> {
            if ((b((-(0.5)) <= (f.fVar14))) != 0) 328 else 359
        }
        361 -> {
            f.fVar49 = f32(kotlin.math.abs(f.fVar14))
            360
        }
        362 -> {
            f.result = f32(f32(f.dVar31))
            C_DONE
        }
        363 -> {
            f.result = f32(f32(f.dVar32))
            C_DONE
        }
        364 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        365 -> {
            if ((f.bVar2) != 0) 364 else 363
        }
        366 -> {
            f.bVar2 = b((b((f.param_5) < (2.5))) != 0)
            365
        }
        367 -> {
            if ((b(((b((f.param_20) <= (60.0))) != 0) && ((run { run { f.bVar2 = b((0) != 0); b((0) != 0) }; b(!((b((f.param_5).isNaN())) != 0)) }) != 0))) != 0) 366 else 365
        }
        368 -> {
            f.bVar2 = b((1) != 0)
            367
        }
        369 -> {
            if ((b(((b((f.param_3) < (f.param_4))) != 0) && ((b(((b((f.param_4) < (f.param_5))) != 0) && ((b(((b((f.param_5) < (2.5))) != 0) || ((b((f.param_22) < (7.5))) != 0))) != 0))) != 0))) != 0) 50 else 51
        }
        370 -> {
            52
        }
        371 -> {
            50
        }
        372 -> {
            52
        }
        373 -> {
            51
        }
        374 -> {
            if ((b(((b((2.8) <= (f.dVar48))) != 0) || ((b((DAT_0012f030) <= (f.dVar33))) != 0))) != 0) 373 else 372
        }
        375 -> {
            if ((b(((b(((b((f.param_4) <= (f.param_3))) != 0) || ((b((f.param_5) <= (f.param_4))) != 0))) != 0) || ((b(((b((2.5) <= (f.param_5))) != 0) && ((b((7.5) <= (f.param_22))) != 0))) != 0))) != 0) 374 else 371
        }
        376 -> {
            f.result = f32(0.0)
            C_DONE
        }
        377 -> {
            if ((b(((b((3.5) < (f.param_16))) != 0) && ((b((2.0) < (f.fVar22))) != 0))) != 0) 376 else 375
        }
        378 -> {
            if ((b(((b(((b((f.dVar53) < (2.4))) != 0) || ((b((f.dVar46) < (2.4))) != 0))) != 0) || ((b((f.dVar38) < (2.4))) != 0))) != 0) 377 else 370
        }
        379 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        380 -> {
            if ((b(((b(((b((DAT_0012f038) <= (f.dVar53))) != 0) && ((b((DAT_0012f038) <= (f.dVar46))) != 0))) != 0) && ((b((DAT_0012f038) <= (f.dVar38))) != 0))) != 0) 379 else 378
        }
        381 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        382 -> {
            if ((b((f.param_23) <= (7.5))) != 0) 381 else 380
        }
        383 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep12(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        384 -> {
            if ((b((f.dVar44) <= (DAT_0012ef70))) != 0) 383 else 382
        }
        385 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        386 -> {
            if ((b((f.param_19) <= (10.0))) != 0) 385 else 384
        }
        387 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        388 -> {
            if ((b((3.9) <= (f.dVar48))) != 0) 387 else 386
        }
        389 -> {
            51
        }
        390 -> {
            if ((b(((b(((b(((b(((b(((b((DAT_0012f098) < (f.dVar53))) != 0) && ((b((f.dVar46) < (3.9))) != 0))) != 0) && ((b((DAT_0012f098) < (f.dVar38))) != 0))) != 0) && ((b((3.9) < (f.dVar48))) != 0))) != 0) || ((b(((b(((b((3.9) < (f.dVar53))) != 0) && ((b((f.dVar46) < (DAT_0012f050))) != 0))) != 0) && ((b(((b((3.9) < (f.dVar38))) != 0) && ((b((3.9) < (f.dVar48))) != 0))) != 0))) != 0))) != 0) || ((b(((b(((b((3.0) < (f.param_16))) != 0) && ((b((1.5) < (f.fVar22))) != 0))) != 0) && ((b((f.param_20) < (42.0))) != 0))) != 0))) != 0) 389 else 388
        }
        391 -> {
            if ((b(((b(((b((f.param_4) <= (3.5))) != 0) || ((b((f.param_5) <= (3.5))) != 0))) != 0) || ((b(((b((3.0) <= (f.param_3))) != 0) || ((b((((kotlin.math.abs(f.fVar13)) - (f.fVar23))) <= (0.5))) != 0))) != 0))) != 0) 390 else 49
        }
        392 -> {
            if ((b((f.fVar13) < (-(0.5)))) != 0) 391 else 361
        }
        393 -> {
            51
        }
        394 -> {
            52
        }
        395 -> {
            if ((b(((b(((b((2.0) < (f.fVar22))) != 0) && ((b((f.dVar48) < (2.8))) != 0))) != 0) && ((b((42.0) < (f.param_20))) != 0))) != 0) 394 else 393
        }
        396 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        397 -> {
            if ((b(((b(((b((f.param_16) < (3.5))) != 0) && ((b(((b(((b((f.param_3) < (2.5))) != 0) && ((b((f.param_4) < (2.5))) != 0))) != 0) && ((b((f.param_19) < (12.0))) != 0))) != 0))) != 0) && ((b(((b((54.0) < (f.param_20))) != 0) || ((b((((f.dVar31) + (f.dVar35))) < (3.0))) != 0))) != 0))) != 0) 396 else 395
        }
        398 -> {
            53
        }
        399 -> {
            if ((b(((b(((b((f.param_20) <= (42.0))) != 0) || ((b((DAT_0012f030) <= (f.dVar48))) != 0))) != 0) || ((b((f.param_19) <= (11.0))) != 0))) != 0) 398 else 393
        }
        400 -> {
            if ((b(((b((f.dVar46) <= (2.4))) != 0) || ((b((f.param_21) <= (11.0))) != 0))) != 0) 397 else 399
        }
        401 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        402 -> {
            if ((b((f.dVar57) <= (DAT_0012f058))) != 0) 401 else 400
        }
        403 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        404 -> {
            if ((b((48.0) < (f.param_20))) != 0) 403 else 402
        }
        405 -> {
            if ((b(((b((60.0) < (f.param_20))) != 0) || ((b((f.dVar57) <= (DAT_0012ee78))) != 0))) != 0) 404 else 400
        }
        406 -> {
            if ((b((f.param_20) <= (60.0))) != 0) 405 else 393
        }
        407 -> {
            if ((b(((b(((b(((b((DAT_0012f058) < (f.dVar45))) != 0) || ((b((DAT_0012f058) < (f.dVar50))) != 0))) != 0) || ((b((DAT_0012f058) < (f.dVar11))) != 0))) != 0) && ((b(((b(((b((f.dVar46) < (DAT_0012f070))) != 0) || ((b((f.dVar53) < (DAT_0012f070))) != 0))) != 0) || ((b(((b((f.dVar38) < (DAT_0012f070))) != 0) && ((b((2.4) < (f.dVar48))) != 0))) != 0))) != 0))) != 0) 406 else 392
        }
        408 -> {
            53
        }
        409 -> {
            f.result = f32(((f.fVar54) * (0.0)))
            C_DONE
        }
        410 -> {
            if ((b(((b((1.2) < (f.dVar50))) != 0) && ((b((7.0) < (f.param_22))) != 0))) != 0) 48 else 408
        }
        411 -> {
            51
        }
        412 -> {
            if ((b(((b((f.dVar48) <= (4.3))) != 0) || ((b((f.param_19) <= (8.0))) != 0))) != 0) 411 else 410
        }
        413 -> {
            if ((b(((b(((b(((b((5.0) < (f.param_29))) != 0) && ((b(((b(((b((0.6) < (f.dVar45))) != 0) || ((b((0.6) < (f.dVar50))) != 0))) != 0) || ((b((0.6) < (f.dVar11))) != 0))) != 0))) != 0) && ((b(((b(((b((f.dVar46) < (3.9))) != 0) || ((b((f.dVar53) < (3.9))) != 0))) != 0) || ((b((f.dVar38) < (3.9))) != 0))) != 0))) != 0) && ((b(((b(((b((4.1) < (f.dVar48))) != 0) || ((b(((b((DAT_0012f050) < (f.dVar48))) != 0) && ((b((8.0) < (f.param_23))) != 0))) != 0))) != 0) && ((b((60.0) < (f.param_20))) != 0))) != 0))) != 0) 412 else 407
        }
        414 -> {
            47
        }
        415 -> {
            if ((b(((b(((b(((b((f.dVar53) < (2.8))) != 0) && ((b((15.0) < (f.param_21))) != 0))) != 0) && ((b((DAT_0012ee90) < (f.dVar44))) != 0))) != 0) && ((b((8.0) < (f.param_22))) != 0))) != 0) 414 else 413
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep13(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        416 -> {
            52
        }
        417 -> {
            53
        }
        418 -> {
            51
        }
        419 -> {
            if ((b(((b(((b(((b((f.dVar48) < (4.3))) != 0) && ((b((f.dVar46) < (2.8))) != 0))) != 0) && ((b((f.param_19) < (11.0))) != 0))) != 0) || ((b(((b((f.fVar30) < (3.8))) != 0) && ((b((f.fVar58) < (3.8))) != 0))) != 0))) != 0) 418 else 417
        }
        420 -> {
            if ((b((3.5) < (f.param_16))) != 0) 419 else 416
        }
        421 -> {
            if ((b((f.dVar53) < (2.8))) != 0) 47 else 413
        }
        422 -> {
            if ((b((f.dVar48) <= (3.3))) != 0) 415 else 421
        }
        423 -> {
            if ((b((48.0) < (f.param_20))) != 0) 422 else 413
        }
        424 -> {
            51
        }
        425 -> {
            if ((b(((b((8.5) < (f.param_21))) != 0) && ((b(((b((f.dVar53) < (DAT_0012f030))) != 0) && ((b(((b((7.0) < (f.param_22))) != 0) || ((b((7.0) < (f.param_23))) != 0))) != 0))) != 0))) != 0) 424 else 423
        }
        426 -> {
            51
        }
        427 -> {
            53
        }
        428 -> {
            if ((b(((b((3.0) <= (f.param_3))) != 0) || ((b((3.0) <= (f.param_5))) != 0))) != 0) 427 else 426
        }
        429 -> {
            if ((b(((b((8.5) < (f.param_21))) != 0) && ((b(((b(((b(((b((6.0) < (f.param_22))) != 0) && ((b((f.dVar53) < (3.3))) != 0))) != 0) && ((b((6.0) < (f.param_23))) != 0))) != 0) && ((b(((b((2.0) < (f32((f.fVar26) / (f.fVar22))))) != 0) || ((b((DAT_0012ef60) < (f.dVar44))) != 0))) != 0))) != 0))) != 0) 428 else 425
        }
        430 -> {
            if ((b(((b((3.0) < (f.param_16))) != 0) && ((b((72.0) < (f.param_20))) != 0))) != 0) 429 else 423
        }
        431 -> {
            if ((b(((b(((b(((b((f.dVar48) <= (DAT_0012f048))) != 0) || ((b((f.param_20) <= (60.0))) != 0))) != 0) || ((b(((b(((b((3.5) <= (f.param_3))) != 0) && ((b((3.5) <= (f.param_4))) != 0))) != 0) && ((b((3.5) <= (f.param_5))) != 0))) != 0))) != 0) || ((b(((b(((b((0.25) <= (f.fVar18))) != 0) || ((b((10.0) <= (f.param_19))) != 0))) != 0) || ((b(((b((f.dVar59) <= (6.8))) != 0) || ((b((f.dVar42) <= (6.8))) != 0))) != 0))) != 0))) != 0) 430 else 300
        }
        432 -> {
            if ((b(((b((f.dVar48) <= (3.9))) != 0) || ((b(((b(((b((f.param_20) <= (60.0))) != 0) || ((b(((b(((b((DAT_0012f030) <= (f.dVar46))) != 0) && ((b((DAT_0012f030) <= (f.dVar53))) != 0))) != 0) && ((b((DAT_0012f030) <= (f.dVar38))) != 0))) != 0))) != 0) || ((b((0.25) <= (f.fVar18))) != 0))) != 0))) != 0) 431 else 300
        }
        433 -> {
            52
        }
        434 -> {
            51
        }
        435 -> {
            if ((b(((b((DAT_0012f070) <= (f.dVar46))) != 0) || ((b((3.5) <= (f.fVar58))) != 0))) != 0) 434 else 433
        }
        436 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        437 -> {
            if ((b((f.fVar18) <= (0.35))) != 0) 436 else 435
        }
        438 -> {
            if ((b(((b((f.dVar48) < (DAT_0012f030))) != 0) && ((b(((b(((b(((b((f.dVar38) < (DAT_0012f030))) != 0) && ((b((f.dVar46) < (DAT_0012f030))) != 0))) != 0) && ((b((f.dVar53) < (DAT_0012f030))) != 0))) != 0) && ((b(((b((f.param_19) < (11.0))) != 0) && ((b(((b((54.0) < (f.param_20))) != 0) || ((b((((f.dVar31) + (f.dVar35))) < (3.9))) != 0))) != 0))) != 0))) != 0))) != 0) 437 else 432
        }
        439 -> {
            f.dVar31 = ((f.dVar57) * (0.5))
            438
        }
        440 -> {
            45
        }
        441 -> {
            f.result = f32(((f.fVar54) * (0.5)))
            C_DONE
        }
        442 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        443 -> {
            if ((f.bVar2) != 0) 442 else 441
        }
        444 -> {
            f.bVar2 = b((b((f.fVar58) < (3.5))) != 0)
            443
        }
        445 -> {
            if ((b(((b((f.fVar30) < (3.5))) != 0) && ((run { run { f.bVar2 = b((0) != 0); b((0) != 0) }; b(!((b((f.fVar58).isNaN())) != 0)) }) != 0))) != 0) 444 else 443
        }
        446 -> {
            f.bVar2 = b((0) != 0)
            445
        }
        447 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep14(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        448 -> {
            if ((b(((b((f.fVar22) <= (2.0))) != 0) && ((b((f.param_23) <= (9.0))) != 0))) != 0) 447 else 446
        }
        449 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        450 -> {
            if ((b((DAT_0012f030) <= (f.dVar48))) != 0) 449 else 448
        }
        451 -> {
            if ((b((f.fVar58) < (3.9))) != 0) 450 else 440
        }
        452 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        453 -> {
            if ((b(((b(((b((f.param_23) < (8.5))) != 0) && ((b(((b((f.param_19) < (8.0))) != 0) || ((b((f.param_30) < (54.0))) != 0))) != 0))) != 0) && ((b(((b((72.0) < (f.param_20))) != 0) || ((b((f.fVar58) < (4.5))) != 0))) != 0))) != 0) 452 else 451
        }
        454 -> {
            if ((b(((b((f.dVar46) < (DAT_0012f070))) != 0) && ((b(((b((f.dVar53) < (DAT_0012f070))) != 0) && ((b((f.dVar38) < (DAT_0012f070))) != 0))) != 0))) != 0) 453 else 439
        }
        455 -> {
            53
        }
        456 -> {
            45
        }
        457 -> {
            52
        }
        458 -> {
            if ((b(((b((12.0) < (f.param_19))) != 0) && ((b((f.param_23) < (8.0))) != 0))) != 0) 457 else 456
        }
        459 -> {
            if ((b(((b(((b((f.dVar53) < (DAT_0012ee90))) != 0) || ((b((f.dVar46) < (DAT_0012ee90))) != 0))) != 0) || ((b(((b((f.dVar38) < (DAT_0012ee90))) != 0) || ((b((f.dVar48) < (2.8))) != 0))) != 0))) != 0) 458 else 455
        }
        460 -> {
            if ((b(((b(((b((f.param_20) < (42.0))) != 0) && ((b((2.0) < (f.fVar22))) != 0))) != 0) && ((b(((b((0.5) < (f.fVar54))) != 0) && ((b(((b((3.0) < (f.param_16))) != 0) || ((b(((b((2.4) < (f.dVar48))) != 0) && ((b((3.0) < (f.fVar22))) != 0))) != 0))) != 0))) != 0))) != 0) 459 else 454
        }
        461 -> {
            f.fVar49 = f32(f.fVar43)
            460
        }
        462 -> {
            46
        }
        463 -> {
            if ((b(((b(((b(((b(((b((7.0) < (f.param_22))) != 0) && ((b((f.param_16) < (3.5))) != 0))) != 0) && ((b(((b((f.param_19) < (12.0))) != 0) && ((b(((b((3.0) < (f.param_16))) != 0) && ((b((1.0) < (f.fVar22))) != 0))) != 0))) != 0))) != 0) && ((b((kotlin.math.abs(f32((f.param_23) - (f.param_22)))) < (0.3))) != 0))) != 0) || ((b(((b(((b((5.0) < (f.fVar58))) != 0) && ((b((f.dVar46) < (4.1))) != 0))) != 0) && ((b((DAT_0012f058) < (f.dVar57))) != 0))) != 0))) != 0) 462 else 461
        }
        464 -> {
            52
        }
        465 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        466 -> {
            if ((b(((b((f.fVar58) < (3.5))) != 0) && ((b(((b(((b((f.dVar53) < (DAT_0012f070))) != 0) && ((b((f.dVar46) < (DAT_0012f070))) != 0))) != 0) && ((b((f.fVar30) < (3.9))) != 0))) != 0))) != 0) 465 else 464
        }
        467 -> {
            if ((b(((b((f.param_16) < (3.5))) != 0) && ((b((((f.dVar32) + (f.dVar46))) < (3.5))) != 0))) != 0) 466 else 463
        }
        468 -> {
            f.dVar32 = ((f.dVar57) * (0.75))
            467
        }
        469 -> {
            f.result = f32(((f.fVar54) * (0.75)))
            C_DONE
        }
        470 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        471 -> {
            if ((f.bVar2) != 0) 470 else 469
        }
        472 -> {
            f.bVar2 = b((b((f.dVar53) < (DAT_0012f070))) != 0)
            471
        }
        473 -> {
            if ((b(((f.bVar4) != 0) && ((run { run { f.bVar2 = b((0) != 0); b((0) != 0) }; b(((b(!((b((f.dVar53).isNaN())) != 0))) != 0) && ((b(!((b((DAT_0012f070).isNaN())) != 0))) != 0)) }) != 0))) != 0) 472 else 471
        }
        474 -> {
            f.bVar2 = b((0) != 0)
            473
        }
        475 -> {
            f.bVar4 = b((b((f.dVar46) < (DAT_0012f070))) != 0)
            474
        }
        476 -> {
            if ((b(((f.bVar2) != 0) && ((run { run { f.bVar4 = b((0) != 0); b((0) != 0) }; b(((b(!((b((f.dVar46).isNaN())) != 0))) != 0) && ((b(!((b((DAT_0012f070).isNaN())) != 0))) != 0)) }) != 0))) != 0) 475 else 474
        }
        477 -> {
            f.bVar4 = b((0) != 0)
            476
        }
        478 -> {
            f.bVar2 = b((b((f.fVar58) < (3.5))) != 0)
            477
        }
        479 -> {
            if ((b(((b((f.fVar30) < (3.5))) != 0) && ((run { run { f.bVar2 = b((0) != 0); b((0) != 0) }; b(!((b((f.fVar58).isNaN())) != 0)) }) != 0))) != 0) 478 else 477
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep15(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        480 -> {
            f.bVar2 = b((0) != 0)
            479
        }
        481 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        482 -> {
            if ((b((f.dVar48) < (2.8))) != 0) 481 else 480
        }
        483 -> {
            if ((b(((b(((b((f.fVar58) < (3.9))) != 0) && ((b((f.fVar30) < (3.9))) != 0))) != 0) && ((b((f.fVar24) < (3.9))) != 0))) != 0) 482 else 468
        }
        484 -> {
            56
        }
        485 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        486 -> {
            f.result = f32(f32(f.dVar57))
            C_DONE
        }
        487 -> {
            if ((f.bVar2) != 0) 486 else 485
        }
        488 -> {
            f.bVar2 = b((b((f.dVar46) < (3.0))) != 0)
            487
        }
        489 -> {
            if ((b(((b((DAT_0012f030) <= (((f.dVar57) + (f.dVar53))))) != 0) && ((run { run { f.bVar2 = b((0) != 0); b((0) != 0) }; b(!((b((f.dVar46).isNaN())) != 0)) }) != 0))) != 0) 488 else 487
        }
        490 -> {
            f.bVar2 = b((1) != 0)
            489
        }
        491 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        492 -> {
            if ((b((f.dVar46) <= (DAT_0012f030))) != 0) 491 else 490
        }
        493 -> {
            f.dVar46 = ((f.dVar57) + (f.dVar46))
            492
        }
        494 -> {
            f.dVar57 = ((f.dVar57) * (0.25))
            493
        }
        495 -> {
            if ((b(((b((((f.dVar31) + (f.dVar46))) <= (DAT_0012f030))) != 0) || ((b(((b((3.0) <= (((f.dVar31) + (f.dVar46))))) != 0) && ((b((DAT_0012f030) <= (((f.dVar31) + (f.dVar53))))) != 0))) != 0))) != 0) 494 else 484
        }
        496 -> {
            f.dVar31 = ((f.dVar57) * (0.5))
            495
        }
        497 -> {
            if ((b(((b((((f.dVar31) + (f.dVar46))) <= (DAT_0012f030))) != 0) || ((b(((b((3.0) <= (((f.dVar31) + (f.dVar46))))) != 0) && ((b((DAT_0012f030) <= (((f.dVar31) + (f.dVar53))))) != 0))) != 0))) != 0) 496 else 484
        }
        498 -> {
            f.dVar31 = ((f.dVar57) * (0.75))
            497
        }
        499 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        500 -> {
            if ((b((f.fVar30) < (DAT_0012f030))) != 0) 499 else 498
        }
        501 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        502 -> {
            if ((b((f.fVar58) < (3.0))) != 0) 501 else 500
        }
        503 -> {
            if ((b((DAT_0012f030) < (f.fVar58))) != 0) 502 else 498
        }
        504 -> {
            if ((b(((b(((b(((b((f.dVar38) < (DAT_0012ee90))) != 0) && ((b((f.dVar46) < (DAT_0012ee90))) != 0))) != 0) && ((b((7.5) < (f.param_22))) != 0))) != 0) && ((b(((b(((b((7.5) < (f.param_23))) != 0) && ((b((f.dVar53) < (DAT_0012ee90))) != 0))) != 0) && ((b((2.0) < (f.fVar54))) != 0))) != 0))) != 0) 503 else 483
        }
        505 -> {
            45
        }
        506 -> {
            46
        }
        507 -> {
            if ((b((f.fVar58) < (4.5))) != 0) 506 else 505
        }
        508 -> {
            if ((b(((b(((b(((b(((b((f.dVar46) < (3.9))) != 0) && ((b((f.dVar38) < (2.8))) != 0))) != 0) && ((b(((b((DAT_0012f058) < (f.fVar10))) != 0) && ((b((f.param_16) < (3.5))) != 0))) != 0))) != 0) && ((b((7.0) < (f.param_23))) != 0))) != 0) && ((b((3.8) < (f.fVar58))) != 0))) != 0) 507 else 504
        }
        509 -> {
            45
        }
        510 -> {
            46
        }
        511 -> {
            if ((b(((b((f.fVar58) < (4.5))) != 0) && ((b((3.3) <= (f.dVar46))) != 0))) != 0) 510 else 509
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep16(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        512 -> {
            if ((b(((b(((b(((b(((b((f.dVar46) < (3.9))) != 0) && ((b((f.dVar53) < (2.8))) != 0))) != 0) && ((b((DAT_0012f058) < (f.fVar13))) != 0))) != 0) && ((b((f.param_16) < (3.5))) != 0))) != 0) && ((b(((b((7.0) < (f.param_23))) != 0) && ((b((3.8) < (f.fVar58))) != 0))) != 0))) != 0) 511 else 508
        }
        513 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        514 -> {
            if ((b((1) < (f.bVar9))) != 0) 513 else 512
        }
        515 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        516 -> {
            if ((b((((((f.dVar57) + (0.3))) - (f.param_15))) <= (0.5))) != 0) 515 else 514
        }
        517 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        518 -> {
            if ((b((f.param_14) < (0x241))) != 0) 517 else 516
        }
        519 -> {
            46
        }
        520 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        521 -> {
            if ((b(((b((f.param_17) < (2.5))) != 0) && ((b((f.fVar58) < (3.9))) != 0))) != 0) 520 else 519
        }
        522 -> {
            if ((b(((b(((b(((b(((b((f.dVar46) < (DAT_0012ee90))) != 0) && ((b((f.dVar48) < (DAT_0012f070))) != 0))) != 0) && ((b((6.5) < (f.param_22))) != 0))) != 0) && ((b(((b((60.0) <= (f.param_20))) != 0) && ((b((6.5) < (f.param_23))) != 0))) != 0))) != 0) && ((b((DAT_0012ee78) < (f.dVar57))) != 0))) != 0) 521 else 518
        }
        523 -> {
            if ((b(((b(((b(((b(((b((f.param_20) < (48.0))) != 0) || ((b(((b(((b((DAT_0012f070) <= (f.dVar53))) != 0) && ((b((DAT_0012f070) <= (f.dVar46))) != 0))) != 0) && ((b((f.param_16) <= (3.0))) != 0))) != 0))) != 0) || ((b(((b(((b((3.9) <= (f.dVar46))) != 0) && ((b((3.9) <= (f.dVar53))) != 0))) != 0) && ((b((3.9) <= (f.dVar38))) != 0))) != 0))) != 0) || ((b(((b((f.param_21) <= (8.5))) != 0) || ((b(((b((f.dVar42) <= (5.8))) != 0) && ((b((f.dVar59) <= (5.8))) != 0))) != 0))) != 0))) != 0) || ((b(((b((f.fVar23) <= (DAT_0012ef38))) != 0) && ((b((f.fVar12) <= (DAT_0012ef38))) != 0))) != 0))) != 0) 522 else 297
        }
        524 -> {
            44
        }
        525 -> {
            if ((b(((b(((b(((b((f.param_20) < (45.0))) != 0) && ((b((f.param_16) < (2.5))) != 0))) != 0) && ((b(((b((2.0) < (f.param_16))) != 0) && ((b(((b((0.5) < (f.fVar22))) != 0) && ((b((1.0) < (f.fVar54))) != 0))) != 0))) != 0))) != 0) && ((b(((b((9.0) < (f.param_22))) != 0) || ((b((9.0) < (f.param_23))) != 0))) != 0))) != 0) 524 else 523
        }
        526 -> {
            48
        }
        527 -> {
            46
        }
        528 -> {
            if ((b((1.5) <= (f.param_3))) != 0) 527 else 526
        }
        529 -> {
            if ((b(((b(((b(((b((f.param_20) < (42.0))) != 0) && ((b(((b((0.85) < (f.dVar44))) != 0) && ((b((10.0) < (f.param_23))) != 0))) != 0))) != 0) && ((b((f.param_16) < (3.0))) != 0))) != 0) && ((b(((b(((b((10.0) < (f.param_22))) != 0) && ((b((2.0) < (f.param_16))) != 0))) != 0) && ((b((0.5) < (f.fVar54))) != 0))) != 0))) != 0) 528 else 525
        }
        530 -> {
            f.result = f32(((f.fVar54) * (0.5)))
            C_DONE
        }
        531 -> {
            f.result = f32(f32((f.fVar54) * (f.fVar49)))
            C_DONE
        }
        532 -> {
            if ((b((1.5) <= (f.param_3))) != 0) 45 else 46
        }
        533 -> {
            if ((b(((b(((b(((b(((b((DAT_0012f038) < (f.dVar48))) != 0) && ((b((2.5) < (f.fVar22))) != 0))) != 0) && ((b((f.param_20) < (42.0))) != 0))) != 0) && ((b(((b((0.3) < (f.dVar57))) != 0) && ((b(((b((9.0) < (f.param_22))) != 0) || ((b((9.0) < (f.param_23))) != 0))) != 0))) != 0))) != 0) || ((b(((b(((b((f.param_20) < (39.0))) != 0) && ((b(((b(((b((DAT_0012ee78) < (f.dVar44))) != 0) && ((b((0.3) < (f.dVar57))) != 0))) != 0) && ((b((f.dVar48) < (DAT_0012f050))) != 0))) != 0))) != 0) && ((b(((b((DAT_0012f038) < (f.dVar48))) != 0) && ((b((7.0) < (f.param_22))) != 0))) != 0))) != 0))) != 0) 44 else 529
        }
        534 -> {
            46
        }
        535 -> {
            if ((b(((b(((b(((b(((b((f.param_20) < (48.0))) != 0) && ((b((f.param_16) < (4.5))) != 0))) != 0) && ((b((7.0) < (f.param_23))) != 0))) != 0) && ((b(((b((f.param_30) < (60.0))) != 0) && ((b((f.param_29) < (4.6))) != 0))) != 0))) != 0) && ((b(((b((3.0) < (f.param_16))) != 0) && ((b((DAT_0012f058) < (f.dVar57))) != 0))) != 0))) != 0) 534 else 533
        }
        536 -> {
            38
        }
        537 -> {
            f.dVar46 = ((f.dVar48) + (f.dVar53))
            536
        }
        538 -> {
            f.dVar38 = 3.9
            537
        }
        539 -> {
            46
        }
        540 -> {
            if ((b(((b((3.9) <= (((f.dVar48) + (f.dVar38))))) != 0) || ((b((3.9) <= (((f.dVar48) + (f.dVar46))))) != 0))) != 0) 539 else 538
        }
        541 -> {
            f.dVar48 = ((f.dVar57) * (0.75))
            540
        }
        542 -> {
            45
        }
        543 -> {
            if ((b(((b((f.dVar48) < (DAT_0012f030))) != 0) && ((b(((b((2.4) < (f.dVar46))) != 0) && ((b((1.2) < (f.dVar44))) != 0))) != 0))) != 0) 542 else 541
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep17(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        544 -> {
            56
        }
        545 -> {
            55
        }
        546 -> {
            if ((b(((b(((b((3.0) <= (((f.dVar31) + (f.dVar46))))) != 0) || ((b((3.9) <= (f.dVar53))) != 0))) != 0) && ((b(((b((3.9) <= (((f.dVar48) + (f.dVar38))))) != 0) || ((b(((b((3.5) <= (((f.dVar48) + (f.dVar46))))) != 0) || ((b((3.9) <= (f.dVar53))) != 0))) != 0))) != 0))) != 0) 545 else 544
        }
        547 -> {
            f.dVar31 = ((f.dVar57) * (0.75))
            546
        }
        548 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        549 -> {
            if ((b(((b(((b((((f.dVar48) + (f.dVar38))) < (DAT_0012f030))) != 0) && ((b((((f.dVar48) + (f.dVar46))) < (3.0))) != 0))) != 0) && ((b((f.dVar53) < (DAT_0012f030))) != 0))) != 0) 548 else 547
        }
        550 -> {
            f.dVar53 = ((f.dVar48) + (f.dVar53))
            549
        }
        551 -> {
            f.dVar48 = ((f.dVar57) * (0.5))
            550
        }
        552 -> {
            if ((b(((b(((b((f.param_3) < (2.5))) != 0) || ((b((f.param_4) < (2.5))) != 0))) != 0) || ((b((f.param_5) < (2.5))) != 0))) != 0) 551 else 543
        }
        553 -> {
            if ((b(((b(((b((f.param_30) < (60.0))) != 0) && ((b(((b((f.param_19) < (10.0))) != 0) || ((b((f.param_30) < (54.0))) != 0))) != 0))) != 0) && ((b(((b((DAT_0012f068) < (f.dVar48))) != 0) && ((b((DAT_0012ef60) < (f.dVar57))) != 0))) != 0))) != 0) 552 else 535
        }
        554 -> {
            if ((b(((b(((b((f.dVar48) < (3.9))) != 0) && ((b((f.param_20) < (60.0))) != 0))) != 0) && ((b((6.5) < (f.param_23))) != 0))) != 0) 553 else 535
        }
        555 -> {
            42
        }
        556 -> {
            f.bVar3 = b((0) != 0)
            555
        }
        557 -> {
            f.bVar6 = b((b((f.dVar44) == (DAT_0012ee80))) != 0)
            556
        }
        558 -> {
            f.bVar2 = b((b((f.dVar44) < (DAT_0012ee80))) != 0)
            557
        }
        559 -> {
            if ((b(((b(!((b((f.dVar44).isNaN())) != 0))) != 0) && ((b(!((b((DAT_0012ee80).isNaN())) != 0))) != 0))) != 0) 558 else 555
        }
        560 -> {
            f.bVar3 = b((1) != 0)
            559
        }
        561 -> {
            f.bVar6 = b((0) != 0)
            560
        }
        562 -> {
            f.bVar2 = b((0) != 0)
            561
        }
        563 -> {
            if ((b((f.param_20) < (42.0))) != 0) 562 else 555
        }
        564 -> {
            f.bVar3 = b((0) != 0)
            563
        }
        565 -> {
            f.bVar6 = b((1) != 0)
            564
        }
        566 -> {
            f.bVar2 = b((0) != 0)
            565
        }
        567 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        568 -> {
            if ((b((f.fVar58) <= (3.5))) != 0) 567 else 566
        }
        569 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        570 -> {
            if ((b(((b((f.param_22) <= (7.0))) != 0) && ((b((f.param_23) <= (7.0))) != 0))) != 0) 569 else 568
        }
        571 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        572 -> {
            if ((b(((b((3.9) <= (f.dVar53))) != 0) && ((b(((b(((b((3.9) <= (f.dVar46))) != 0) && ((b((DAT_0012f030) <= (f.dVar48))) != 0))) != 0) && ((b((DAT_0012f048) <= (f.dVar48))) != 0))) != 0))) != 0) 571 else 570
        }
        573 -> {
            46
        }
        574 -> {
            56
        }
        575 -> {
            if ((b(((b((48.0) < (f.param_20))) != 0) && ((run { run { f.dVar31 = ((f.dVar57) * (0.75)); ((f.dVar57) * (0.75)) }; b((((f.dVar31) + (f.dVar46))) < (3.9)) }) != 0))) != 0) 574 else 573
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep18(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        576 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        577 -> {
            if ((b((f.fVar58) <= (3.5))) != 0) 576 else 575
        }
        578 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        579 -> {
            if ((b(((b((f.param_22) <= (7.0))) != 0) && ((b((f.param_23) <= (7.0))) != 0))) != 0) 578 else 577
        }
        580 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        581 -> {
            if ((b((f.dVar44) <= (DAT_0012ee80))) != 0) 580 else 579
        }
        582 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        583 -> {
            if ((b(((b(((b((3.9) <= (f.dVar53))) != 0) && ((b(((b((3.9) <= (f.dVar46))) != 0) && ((b((DAT_0012f030) <= (f.dVar48))) != 0))) != 0))) != 0) && ((b((DAT_0012f048) <= (f.dVar48))) != 0))) != 0) 582 else 581
        }
        584 -> {
            if ((b(((b((0x59f) < (f.param_14))) != 0) || ((b(((b(((b(((b(((b((3.9) <= (f.dVar53))) != 0) && ((b((3.9) <= (f.dVar46))) != 0))) != 0) && ((b((DAT_0012f030) <= (f.dVar48))) != 0))) != 0) && ((b((DAT_0012f048) <= (f.dVar48))) != 0))) != 0) || ((b(((b(((b((f.param_22) <= (7.0))) != 0) && ((b((f.param_23) <= (7.0))) != 0))) != 0) || ((b((f.fVar58) <= (3.0))) != 0))) != 0))) != 0))) != 0) 583 else 573
        }
        585 -> {
            if ((b(((b(((b((f32((f.param_11) - (f.param_5))) <= (f.dVar38))) != 0) && ((b((f.fVar26) <= (f.dVar38))) != 0))) != 0) && ((b((f32((f.param_9) - (f.param_3))) <= (f.dVar38))) != 0))) != 0) 584 else 572
        }
        586 -> {
            f.dVar38 = ((f.dVar44) + (0.75))
            585
        }
        587 -> {
            if ((b(((b(((b(((b(((b(((b((f.param_16) < (3.5))) != 0) && ((b((f.param_20) < (60.0))) != 0))) != 0) && ((b((DAT_0012f058) < (f.dVar57))) != 0))) != 0) && ((b(((b((0x360) < (f.param_14))) != 0) && ((b((1.5) < (f.fVar22))) != 0))) != 0))) != 0) && ((b(((b((f.param_3) < (3.5))) != 0) || ((b((f.param_4) < (3.5))) != 0))) != 0))) != 0) && ((b((3.9) < (f.fVar58))) != 0))) != 0) 586 else 554
        }
        588 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        589 -> {
            f.result = f32(f.fVar49)
            C_DONE
        }
        590 -> {
            if ((b(((b(!((f.bVar6) != 0))) != 0) && ((b((f.bVar2) == (f.bVar3))) != 0))) != 0) 589 else 588
        }
        591 -> {
            f.fVar49 = f32(((f.fVar54) * (0.5)))
            43
        }
        592 -> {
            f.bVar3 = b((0) != 0)
            42
        }
        593 -> {
            f.bVar6 = b((b((f.fVar22) == (0.5))) != 0)
            592
        }
        594 -> {
            f.bVar2 = b((b((f.fVar22) < (0.5))) != 0)
            593
        }
        595 -> {
            if ((b(!((b((f.fVar22).isNaN())) != 0))) != 0) 594 else 42
        }
        596 -> {
            f.bVar3 = b((1) != 0)
            595
        }
        597 -> {
            f.bVar6 = b((0) != 0)
            596
        }
        598 -> {
            f.bVar2 = b((0) != 0)
            597
        }
        599 -> {
            if ((f.bVar4) != 0) 598 else 42
        }
        600 -> {
            f.bVar3 = b((0) != 0)
            599
        }
        601 -> {
            f.bVar6 = b((1) != 0)
            600
        }
        602 -> {
            f.bVar2 = b((0) != 0)
            601
        }
        603 -> {
            f.bVar4 = b((b((f.dVar46) < (3.3))) != 0)
            602
        }
        604 -> {
            if ((b(((b(!((f.bVar2) != 0))) != 0) && ((run { run { f.bVar4 = b((0) != 0); b((0) != 0) }; b(!((b((f.dVar46).isNaN())) != 0)) }) != 0))) != 0) 603 else 602
        }
        605 -> {
            f.bVar4 = b((1) != 0)
            604
        }
        606 -> {
            f.bVar2 = b((b((f.dVar53) < (3.3))) != 0)
            605
        }
        607 -> {
            if ((b(((b((3.3) <= (f.dVar38))) != 0) && ((run { run { f.bVar2 = b((0) != 0); b((0) != 0) }; b(!((b((f.dVar53).isNaN())) != 0)) }) != 0))) != 0) 606 else 605
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep19(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        608 -> {
            f.bVar2 = b((1) != 0)
            607
        }
        609 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        610 -> {
            if ((b(((b(((b((f.fVar12) <= (DAT_0012f058))) != 0) && ((b((kotlin.math.abs(f32((f.param_5) - (f.param_3)))) <= (DAT_0012f058))) != 0))) != 0) && ((b((f.fVar25) <= (DAT_0012f058))) != 0))) != 0) 609 else 608
        }
        611 -> {
            46
        }
        612 -> {
            if ((b(((b(((b((f.fVar17) < (0.0))) != 0) || ((b((f.fVar15) < (0.0))) != 0))) != 0) || ((b((f.fVar16) < (0.0))) != 0))) != 0) 611 else 610
        }
        613 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        614 -> {
            if ((b(((b(((b((f.param_6) < (f.param_7))) != 0) && ((b((f.param_7) < (f.param_8))) != 0))) != 0) && ((b(((b((0.0) < (f.fVar19))) != 0) && ((b(((b((0.0) < (f.fVar20))) != 0) && ((b((0.0) < (f.fVar21))) != 0))) != 0))) != 0))) != 0) 613 else 612
        }
        615 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        616 -> {
            if ((b(((b(((b((6.0) < (f.param_3))) != 0) && ((b((6.0) < (f.param_4))) != 0))) != 0) && ((b((6.0) < (f.param_5))) != 0))) != 0) 615 else 614
        }
        617 -> {
            46
        }
        618 -> {
            if ((b(((b(((b((f.fVar17) <= (0.0))) != 0) || ((b((f.fVar15) <= (0.0))) != 0))) != 0) || ((b((f.fVar16) <= (0.0))) != 0))) != 0) 617 else 616
        }
        619 -> {
            if ((b(((b(((b(((b((1.0) < (f.fVar54))) != 0) && ((b((f.dVar46) < (3.9))) != 0))) != 0) && ((b((f.param_20) < (48.0))) != 0))) != 0) && ((b(((b(((b((4.5) < (f.param_16))) != 0) && ((b(((b((DAT_0012f058) < (f.dVar45))) != 0) || ((b(((b((DAT_0012f058) < (f.dVar50))) != 0) || ((b((DAT_0012f058) < (f.dVar11))) != 0))) != 0))) != 0))) != 0) && ((b(((b((0x240) < (f.param_14))) != 0) && ((b((3.5) < (f.fVar36))) != 0))) != 0))) != 0))) != 0) 618 else 587
        }
        620 -> {
            f.result = f32(((f.fVar54) * (0.75)))
            C_DONE
        }
        621 -> {
            56
        }
        622 -> {
            if ((b((3.9) <= (((f.dVar31) + (f.dVar46))))) != 0) 621 else 41
        }
        623 -> {
            45
        }
        624 -> {
            if ((b(((b((DAT_0012f070) <= (f.dVar48))) != 0) || ((b((f.param_20) <= (60.0))) != 0))) != 0) 623 else 41
        }
        625 -> {
            if ((b(((b((f.fVar58) < (4.5))) != 0) || ((b((((f.dVar31) + (f.dVar46))) < (3.9))) != 0))) != 0) 622 else 624
        }
        626 -> {
            f.dVar31 = ((f.dVar57) * (0.5))
            625
        }
        627 -> {
            if ((b(((b(((b(((b((f.dVar46) < (3.9))) != 0) && ((b((f.dVar38) < (2.8))) != 0))) != 0) && ((b(((b(((b((0.7) < (f.fVar10))) != 0) && ((b((f.param_16) < (3.5))) != 0))) != 0) && ((b((6.5) < (f.param_23))) != 0))) != 0))) != 0) && ((b(((b((3.8) < (f.fVar58))) != 0) || ((b(((b((1.0) < (f.fVar22))) != 0) && ((b((3.5) < (f.fVar58))) != 0))) != 0))) != 0))) != 0) 626 else 619
        }
        628 -> {
            45
        }
        629 -> {
            46
        }
        630 -> {
            if ((b(((b(((b((f.fVar58) < (4.5))) != 0) || ((b((((((f.dVar57) * (0.5))) + (f.dVar46))) < (3.9))) != 0))) != 0) && ((b(((b((3.3) <= (f.dVar46))) != 0) || ((b((((((f.dVar57) * (0.5))) + (f.dVar46))) <= (3.9))) != 0))) != 0))) != 0) 629 else 628
        }
        631 -> {
            if ((b(((b(((b(((b(((b((f.dVar46) < (3.9))) != 0) && ((b((f.dVar53) < (2.8))) != 0))) != 0) && ((b(((b((DAT_0012f058) < (f.fVar13))) != 0) && ((b((f.param_16) < (3.5))) != 0))) != 0))) != 0) && ((b((7.0) < (f.param_23))) != 0))) != 0) && ((b(((b((3.8) < (f.fVar58))) != 0) || ((b(((b((1.5) < (f.fVar22))) != 0) && ((b((3.5) < (f.fVar58))) != 0))) != 0))) != 0))) != 0) 630 else 627
        }
        632 -> {
            54
        }
        633 -> {
            56
        }
        634 -> {
            if ((b(((b(((b(((b((((f.dVar31) + (f.dVar46))) < (DAT_0012f030))) != 0) || ((b((((f.dVar31) + (f.dVar53))) < (DAT_0012f030))) != 0))) != 0) || ((run { run { f.dVar31 = ((f.dVar57) * (0.5)); ((f.dVar57) * (0.5)) }; b((((f.dVar31) + (f.dVar46))) < (DAT_0012f030)) }) != 0))) != 0) || ((b((((f.dVar31) + (f.dVar53))) < (DAT_0012f030))) != 0))) != 0) 633 else 632
        }
        635 -> {
            f.dVar31 = ((f.dVar57) * (0.75))
            634
        }
        636 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        637 -> {
            f.result = f32(((f.fVar54) * (0.5)))
            C_DONE
        }
        638 -> {
            if ((f.bVar2) != 0) 637 else 636
        }
        639 -> {
            f.bVar2 = b((b((f.dVar48) < (DAT_0012f070))) != 0)
            40
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep20(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        640 -> {
            if ((b(((b(((b(!((f.bVar6) != 0))) != 0) && ((b((f.bVar4) == (f.bVar3))) != 0))) != 0) && ((run { run { f.bVar2 = b((0) != 0); b((0) != 0) }; b(((b(!((b((f.dVar48).isNaN())) != 0))) != 0) && ((b(!((b((DAT_0012f070).isNaN())) != 0))) != 0)) }) != 0))) != 0) 639 else 40
        }
        641 -> {
            f.bVar2 = b((0) != 0)
            640
        }
        642 -> {
            f.bVar3 = b((0) != 0)
            641
        }
        643 -> {
            f.bVar6 = b((b((f.dVar44) == (DAT_0012ef60))) != 0)
            642
        }
        644 -> {
            f.bVar4 = b((b((f.dVar44) < (DAT_0012ef60))) != 0)
            643
        }
        645 -> {
            if ((b(((b(!((b((f.dVar44).isNaN())) != 0))) != 0) && ((b(!((b((DAT_0012ef60).isNaN())) != 0))) != 0))) != 0) 644 else 641
        }
        646 -> {
            f.bVar3 = b((1) != 0)
            645
        }
        647 -> {
            f.bVar6 = b((0) != 0)
            646
        }
        648 -> {
            f.bVar4 = b((0) != 0)
            647
        }
        649 -> {
            if ((b((f.dVar47) < (0.3))) != 0) 648 else 641
        }
        650 -> {
            f.bVar3 = b((0) != 0)
            649
        }
        651 -> {
            f.bVar6 = b((1) != 0)
            650
        }
        652 -> {
            f.bVar4 = b((0) != 0)
            651
        }
        653 -> {
            if ((b(((b((f.fVar58) < (3.5))) != 0) || ((b((f.fVar30) < (3.5))) != 0))) != 0) 39 else 635
        }
        654 -> {
            58
        }
        655 -> {
            if ((b(((b((60.0) < (f.param_20))) != 0) && ((b((0.3) < (f.dVar47))) != 0))) != 0) 654 else 653
        }
        656 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        657 -> {
            if ((b((f.dVar57) <= (0.7))) != 0) 656 else 655
        }
        658 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        659 -> {
            if ((b((f.dVar44) <= (0.7))) != 0) 658 else 657
        }
        660 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        661 -> {
            if ((b((3.9) <= (f.dVar48))) != 0) 660 else 659
        }
        662 -> {
            if ((b(((b(((b(((b((3.5) < (f.param_3))) != 0) && ((b((f.param_19) < (9.0))) != 0))) != 0) && ((b((f.fVar51) < (0.5))) != 0))) != 0) && ((b(((b((3.5) < (f.param_4))) != 0) && ((b((3.5) < (f.param_5))) != 0))) != 0))) != 0) 661 else 631
        }
        663 -> {
            55
        }
        664 -> {
            if ((b(((b((((f.dVar48) + (f.dVar46))) < (DAT_0012f030))) != 0) || ((b((((f.dVar48) + (f.dVar53))) < (DAT_0012f030))) != 0))) != 0) 663 else 235
        }
        665 -> {
            f.dVar48 = ((f.dVar57) * (0.25))
            664
        }
        666 -> {
            63
        }
        667 -> {
            if ((b(((b((((f.dVar31) + (f.dVar46))) < (DAT_0012f030))) != 0) || ((b(((b(((b((((f.dVar31) + (f.dVar53))) < (DAT_0012f030))) != 0) || ((run { run { f.dVar31 = ((f.dVar57) * (0.5)); ((f.dVar57) * (0.5)) }; b((((f.dVar31) + (f.dVar46))) < (DAT_0012f030)) }) != 0))) != 0) || ((b((((f.dVar31) + (f.dVar53))) < (DAT_0012f030))) != 0))) != 0))) != 0) 666 else 54
        }
        668 -> {
            f.dVar31 = ((f.dVar57) * (0.75))
            667
        }
        669 -> {
            39
        }
        670 -> {
            if ((b(((b((f.fVar58) < (3.5))) != 0) || ((b((f.fVar30) < (3.5))) != 0))) != 0) 669 else 668
        }
        671 -> {
            57
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep21(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        672 -> {
            f.bVar2 = b((b((f.dVar46) < (3.9))) != 0)
            671
        }
        673 -> {
            if ((b(((f.bVar4) != 0) && ((run { run { f.bVar2 = b((0) != 0); b((0) != 0) }; b(!((b((f.dVar46).isNaN())) != 0)) }) != 0))) != 0) 672 else 671
        }
        674 -> {
            f.bVar2 = b((0) != 0)
            673
        }
        675 -> {
            f.bVar4 = b((b((f.dVar53) < (3.9))) != 0)
            674
        }
        676 -> {
            if ((b(((f.bVar2) != 0) && ((run { run { f.bVar4 = b((0) != 0); b((0) != 0) }; b(!((b((f.dVar53).isNaN())) != 0)) }) != 0))) != 0) 675 else 674
        }
        677 -> {
            f.bVar4 = b((0) != 0)
            676
        }
        678 -> {
            f.bVar2 = b((b((f.dVar38) < (3.9))) != 0)
            677
        }
        679 -> {
            if ((b(((b((((((f.dVar57) * (0.75))) + (f.dVar46))) < (f.dVar31))) != 0) && ((run { run { f.bVar2 = b((0) != 0); b((0) != 0) }; b(!((b((f.dVar38).isNaN())) != 0)) }) != 0))) != 0) 678 else 677
        }
        680 -> {
            f.bVar2 = b((0) != 0)
            679
        }
        681 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        682 -> {
            if ((b((f32((f.fVar54) + (f.param_16))) <= (4.8))) != 0) 681 else 680
        }
        683 -> {
            if ((b(((b((60.0) < (f.param_20))) != 0) && ((b((0.3) < (f.dVar47))) != 0))) != 0) 682 else 670
        }
        684 -> {
            40
        }
        685 -> {
            f.bVar2 = b((b((f.fVar15) < (0.5))) != 0)
            684
        }
        686 -> {
            if ((b(((b((0.5) <= (f.fVar16))) != 0) && ((run { run { f.bVar2 = b((0) != 0); b((0) != 0) }; b(!((b((f.fVar15).isNaN())) != 0)) }) != 0))) != 0) 685 else 684
        }
        687 -> {
            f.bVar2 = b((1) != 0)
            686
        }
        688 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        689 -> {
            if ((b((f.dVar57) <= (0.7))) != 0) 688 else 687
        }
        690 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        691 -> {
            if ((b((0.3) <= (f.dVar44))) != 0) 690 else 689
        }
        692 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        693 -> {
            if ((b((f.dVar48) < (3.9))) != 0) 692 else 691
        }
        694 -> {
            if ((b(((b(((b((3.9) <= (f.dVar48))) != 0) || ((b((f.dVar44) <= (0.7))) != 0))) != 0) || ((b((f.dVar57) <= (0.7))) != 0))) != 0) 693 else 683
        }
        695 -> {
            if ((b(((b(((b(((b((f.fVar36) <= (f.param_31))) != 0) || ((b(((b((4.0) <= (f.fVar36))) != 0) && ((b((DAT_0012f058) <= (f32((f.fVar36) - (f.param_31))))) != 0))) != 0))) != 0) || ((b((9.0) <= (f.param_19))) != 0))) != 0) || ((b((f.dVar31) <= (3.3))) != 0))) != 0) 662 else 694
        }
        696 -> {
            46
        }
        697 -> {
            56
        }
        698 -> {
            if ((b((f.dVar46) < (f.dVar38))) != 0) 697 else 696
        }
        699 -> {
            f.dVar31 = ((f.dVar57) * (0.75))
            698
        }
        700 -> {
            f.dVar46 = ((((f.dVar57) * (0.75))) + (f.dVar46))
            38
        }
        701 -> {
            f.dVar38 = 3.3
            700
        }
        702 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        703 -> {
            f.result = f32(((f.fVar54) * (0.75)))
            C_DONE
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep22(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        704 -> {
            if ((f.bVar3) != 0) 703 else 702
        }
        705 -> {
            f.bVar3 = b((b((f.dVar48) < (DAT_0012f068))) != 0)
            704
        }
        706 -> {
            if ((b(((b(((b(!((f.bVar4) != 0))) != 0) && ((b((f.bVar2) == (f.bVar6))) != 0))) != 0) && ((run { run { f.bVar3 = b((0) != 0); b((0) != 0) }; b(((b(!((b((f.dVar48).isNaN())) != 0))) != 0) && ((b(!((b((DAT_0012f068).isNaN())) != 0))) != 0)) }) != 0))) != 0) 705 else 704
        }
        707 -> {
            f.bVar3 = b((0) != 0)
            706
        }
        708 -> {
            f.bVar6 = b((0) != 0)
            707
        }
        709 -> {
            f.bVar4 = b((b((f.dVar44) == (1.2))) != 0)
            708
        }
        710 -> {
            f.bVar2 = b((b((f.dVar44) < (1.2))) != 0)
            709
        }
        711 -> {
            if ((b(!((b((f.dVar44).isNaN())) != 0))) != 0) 710 else 707
        }
        712 -> {
            f.bVar6 = b((1) != 0)
            711
        }
        713 -> {
            f.bVar4 = b((0) != 0)
            712
        }
        714 -> {
            f.bVar2 = b((0) != 0)
            713
        }
        715 -> {
            if ((b((DAT_0012f030) < (f.dVar31))) != 0) 714 else 707
        }
        716 -> {
            f.bVar6 = b((0) != 0)
            715
        }
        717 -> {
            f.bVar4 = b((1) != 0)
            716
        }
        718 -> {
            f.bVar2 = b((0) != 0)
            717
        }
        719 -> {
            if ((b((f.dVar31) < (3.3))) != 0) 718 else 701
        }
        720 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        721 -> {
            if ((b((f.dVar57) <= (DAT_0012f058))) != 0) 720 else 719
        }
        722 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        723 -> {
            if ((b((f.param_23) <= (6.5))) != 0) 722 else 721
        }
        724 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        725 -> {
            if ((b(((b((2.5) <= (f.param_16))) != 0) && ((b((f.dVar44) <= (DAT_0012f058))) != 0))) != 0) 724 else 723
        }
        726 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        727 -> {
            if ((b((f.param_22) <= (6.5))) != 0) 726 else 725
        }
        728 -> {
            56
        }
        729 -> {
            45
        }
        730 -> {
            if ((b(((b(((b(((b(((b((3.5) <= (((f.dVar31) + (f.dVar38))))) != 0) && ((b((3.5) <= (((f.dVar31) + (f.dVar53))))) != 0))) != 0) && ((b((DAT_0012f030) <= (((f.dVar31) + (f.dVar46))))) != 0))) != 0) || ((b((3.5) <= (((f.dVar31) + (f.dVar46))))) != 0))) != 0) && ((b(((b(((run { run { f.dVar31 = ((f.dVar57) * (0.5)); ((f.dVar57) * (0.5)) }; b(((b((3.5) <= (((f.dVar31) + (f.dVar38))))) != 0) && ((b((3.5) <= (((f.dVar31) + (f.dVar53))))) != 0)) }) != 0) && ((b((DAT_0012f030) <= (((f.dVar31) + (f.dVar46))))) != 0))) != 0) || ((b((3.5) <= (((f.dVar31) + (f.dVar46))))) != 0))) != 0))) != 0) 729 else 728
        }
        731 -> {
            f.dVar31 = ((f.dVar57) * (0.75))
            730
        }
        732 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        733 -> {
            if ((b(((b((f.fVar58) < (3.5))) != 0) && ((b(((b((f.dVar31) < (DAT_0012f030))) != 0) || ((b(((b((f.fVar24) < (3.5))) != 0) || ((b((f.fVar30) < (3.5))) != 0))) != 0))) != 0))) != 0) 732 else 731
        }
        734 -> {
            if ((b(((b((f.fVar58) >= (3.5))) != 0) || ((b(((b((3.0) <= (f.fVar58))) != 0) && ((b(((b((f.fVar24) >= (3.5))) != 0) && ((b((f.fVar30) >= (3.5))) != 0))) != 0))) != 0))) != 0) 733 else 727
        }
        735 -> {
            f.dVar31 = f.fVar58
            734
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep23(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        736 -> {
            f.result = f32(f32(((f.dVar57) * (0.75))))
            C_DONE
        }
        737 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        738 -> {
            if ((f.bVar4) != 0) 737 else 736
        }
        739 -> {
            f.bVar4 = b((b((f.dVar46) < (3.0))) != 0)
            738
        }
        740 -> {
            if ((b(((b(!((f.bVar2) != 0))) != 0) && ((run { run { f.bVar4 = b((0) != 0); b((0) != 0) }; b(!((b((f.dVar46).isNaN())) != 0)) }) != 0))) != 0) 739 else 738
        }
        741 -> {
            f.bVar4 = b((1) != 0)
            740
        }
        742 -> {
            f.bVar2 = b((b((f.param_19) < (10.0))) != 0)
            741
        }
        743 -> {
            if ((b(((b((f.dVar46) < (DAT_0012f030))) != 0) && ((run { run { f.bVar2 = b((0) != 0); b((0) != 0) }; b(!((b((f.param_19).isNaN())) != 0)) }) != 0))) != 0) 742 else 741
        }
        744 -> {
            f.bVar2 = b((0) != 0)
            743
        }
        745 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        746 -> {
            if ((b((f.dVar46) <= (DAT_0012f068))) != 0) 745 else 744
        }
        747 -> {
            f.dVar46 = ((((f.dVar57) * (0.75))) + (f.dVar46))
            746
        }
        748 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        749 -> {
            if ((b((f.fVar18) <= (0.35))) != 0) 748 else 747
        }
        750 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        751 -> {
            if ((b((DAT_0012f030) <= (f.param_17))) != 0) 750 else 749
        }
        752 -> {
            f.result = f32(f32(((f.dVar57) * (0.25))))
            C_DONE
        }
        753 -> {
            if ((b(((b(((b((DAT_0012f038) < (f.param_17))) != 0) && ((b((DAT_0012f040) < (f.fVar18))) != 0))) != 0) && ((b((DAT_0012f038) < (((((f.dVar57) * (0.25))) + (f.dVar46))))) != 0))) != 0) 752 else 751
        }
        754 -> {
            if ((b(((b(((b((f.dVar44) <= (DAT_0012ef60))) != 0) || ((b(((b((DAT_0012f070) <= (f.dVar48))) != 0) && ((b((f.dVar44) <= (DAT_0012ee90))) != 0))) != 0))) != 0) || ((b((0.35) <= (f.dVar47))) != 0))) != 0) 753 else 735
        }
        755 -> {
            55
        }
        756 -> {
            f.result = f32(f32(f.dVar31))
            C_DONE
        }
        757 -> {
            55
        }
        758 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        759 -> {
            if ((b(((b((f.fVar30) <= (DAT_0012f030))) != 0) && ((b((f.fVar24) <= (DAT_0012f030))) != 0))) != 0) 758 else 757
        }
        760 -> {
            if ((b(((b((DAT_0012f030) <= (((f.dVar31) + (f.dVar46))))) != 0) || ((b(((b(((b((3.5) <= (((f.dVar31) + (f.dVar38))))) != 0) && ((b((DAT_0012f030) <= (((f.dVar31) + (f.dVar53))))) != 0))) != 0) && ((b((3.0) <= (((f.dVar31) + (f.dVar46))))) != 0))) != 0))) != 0) 759 else 756
        }
        761 -> {
            f.dVar31 = ((f.dVar57) * (0.25))
            760
        }
        762 -> {
            if ((b(((b((DAT_0012f030) <= (((f.dVar31) + (f.dVar46))))) != 0) || ((b(((b(((b((3.5) <= (((f.dVar31) + (f.dVar38))))) != 0) && ((b((DAT_0012f030) <= (((f.dVar31) + (f.dVar53))))) != 0))) != 0) && ((b((3.0) <= (((f.dVar31) + (f.dVar46))))) != 0))) != 0))) != 0) 761 else 756
        }
        763 -> {
            f.dVar31 = ((f.dVar57) * (0.5))
            762
        }
        764 -> {
            if ((b(((b((DAT_0012f030) <= (((f.dVar48) + (f.dVar46))))) != 0) || ((b(((b(((b((3.5) <= (((f.dVar48) + (f.dVar38))))) != 0) && ((b((DAT_0012f030) <= (((f.dVar48) + (f.dVar53))))) != 0))) != 0) && ((b((3.0) <= (((f.dVar48) + (f.dVar46))))) != 0))) != 0))) != 0) 763 else 755
        }
        765 -> {
            f.dVar48 = ((f.dVar57) * (0.75))
            764
        }
        766 -> {
            if ((b((3.5) <= (f.fVar30))) != 0) 765 else 754
        }
        767 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep24(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        768 -> {
            if ((b(((b(((b((f.dVar44) < (1.2))) != 0) && ((b((f.fVar30) < (3.5))) != 0))) != 0) && ((b((f.fVar58) < (3.5))) != 0))) != 0) 767 else 754
        }
        769 -> {
            if ((b((3.5) <= (f.fVar58))) != 0) 766 else 768
        }
        770 -> {
            41
        }
        771 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        772 -> {
            if ((b((f32((f.fVar54) + (f.param_16))) <= (4.8))) != 0) 771 else 770
        }
        773 -> {
            if ((b(((b((60.0) < (f.param_20))) != 0) && ((b((0.35) < (f.dVar47))) != 0))) != 0) 772 else 769
        }
        774 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        775 -> {
            if ((b((f.fVar54) <= (0.5))) != 0) 774 else 773
        }
        776 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        777 -> {
            if ((b((f.dVar44) <= (0.7))) != 0) 776 else 775
        }
        778 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        779 -> {
            if ((b((3.9) <= (f.dVar48))) != 0) 778 else 777
        }
        780 -> {
            if ((b(((b(((b((f.dVar33) <= (DAT_0012f030))) != 0) && ((b((f.param_31) < (f.fVar36))) != 0))) != 0) && ((b(((b((f.dVar31) < (2.8))) != 0) || ((b(((b((f.dVar31) < (DAT_0012f030))) != 0) && ((b(((b(((b((f.dVar53) < (DAT_0012f070))) != 0) || ((b((f.dVar46) < (DAT_0012f070))) != 0))) != 0) || ((b((f.dVar38) < (DAT_0012f070))) != 0))) != 0))) != 0))) != 0))) != 0) 779 else 695
        }
        781 -> {
            if ((b(((b(((b((f.fVar36) <= (f.param_31))) != 0) || ((b((3.9) <= (f.dVar33))) != 0))) != 0) || ((b(((b((9.0) <= (f.param_19))) != 0) || ((b((2.8) <= (f.dVar31))) != 0))) != 0))) != 0) 780 else 227
        }
        782 -> {
            37
        }
        783 -> {
            36
        }
        784 -> {
            f.bVar4 = b((b((f.dVar57) < (DAT_0012ee78))) != 0)
            783
        }
        785 -> {
            f.bVar6 = b((b((f.dVar57) == (DAT_0012ee78))) != 0)
            784
        }
        786 -> {
            f.bVar2 = b((b(((b((f.dVar57).isNaN())) != 0) || ((b((DAT_0012ee78).isNaN())) != 0))) != 0)
            785
        }
        787 -> {
            if ((b((3.9) <= (f.dVar35))) != 0) 786 else 782
        }
        788 -> {
            30
        }
        789 -> {
            if ((b(((b((f.dVar48) < (3.5))) != 0) && ((b(((b(((b((((f.dVar32) + (f.dVar38))) < (3.5))) != 0) || ((b((((f.dVar32) + (f.dVar53))) < (3.5))) != 0))) != 0) || ((b((f.dVar48) < (3.3))) != 0))) != 0))) != 0) 788 else 787
        }
        790 -> {
            f.dVar32 = ((f.dVar57) * (0.25))
            789
        }
        791 -> {
            63
        }
        792 -> {
            if ((b(((b(((b((f.dVar42) < (3.5))) != 0) || ((run { run { f.dVar48 = ((((f.dVar57) * (0.25))) + (f.dVar46)); ((((f.dVar57) * (0.25))) + (f.dVar46)) }; b((f.dVar48) < (3.0)) }) != 0))) != 0) && ((b(((b((((f.dVar31) + (f.dVar38))) < (3.5))) != 0) || ((b(((b(((b((((f.dVar31) + (f.dVar53))) < (3.5))) != 0) || ((b((f.dVar42) < (3.3))) != 0))) != 0) || ((run { run { f.dVar48 = ((((f.dVar57) * (0.25))) + (f.dVar46)); ((((f.dVar57) * (0.25))) + (f.dVar46)) }; b((f.dVar48) < (3.0)) }) != 0))) != 0))) != 0))) != 0) 791 else 790
        }
        793 -> {
            f.dVar31 = ((f.dVar57) * (0.5))
            792
        }
        794 -> {
            30
        }
        795 -> {
            if ((b(((b(((b((f.dVar48) < (3.5))) != 0) || ((run { run { f.dVar42 = ((((f.dVar57) * (0.5))) + (f.dVar46)); ((((f.dVar57) * (0.5))) + (f.dVar46)) }; b((f.dVar42) < (3.0)) }) != 0))) != 0) && ((b(((b((((f.dVar32) + (f.dVar38))) < (3.5))) != 0) || ((b(((b(((b((((f.dVar32) + (f.dVar53))) < (3.5))) != 0) || ((b((f.dVar48) < (3.3))) != 0))) != 0) || ((run { run { f.dVar42 = ((((f.dVar57) * (0.5))) + (f.dVar46)); ((((f.dVar57) * (0.5))) + (f.dVar46)) }; b((f.dVar42) < (3.0)) }) != 0))) != 0))) != 0))) != 0) 794 else 793
        }
        796 -> {
            f.dVar32 = ((f.dVar57) * (0.75))
            795
        }
        797 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        798 -> {
            if ((b((f.dVar48) < (3.0))) != 0) 797 else 796
        }
        799 -> {
            f.dVar48 = ((((f.dVar57) * (0.75))) + (f.dVar46))
            798
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep25(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        800 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        801 -> {
            if ((b((f.fVar58) < (3.3))) != 0) 800 else 799
        }
        802 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        803 -> {
            if ((b((f.fVar30) < (3.5))) != 0) 802 else 801
        }
        804 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        805 -> {
            if ((b((f.fVar24) < (3.5))) != 0) 804 else 803
        }
        806 -> {
            if ((b(((b((f.fVar58) < (3.5))) != 0) || ((run { run { f.dVar48 = ((((f.dVar57) * (0.75))) + (f.dVar46)); ((((f.dVar57) * (0.75))) + (f.dVar46)) }; b((f.dVar48) < (3.0)) }) != 0))) != 0) 805 else 796
        }
        807 -> {
            f.result = f32(f32(((f.dVar57) * (0.75))))
            C_DONE
        }
        808 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        809 -> {
            if ((f.bVar2) != 0) 808 else 807
        }
        810 -> {
            f.bVar2 = b((b((f.dVar48) < (3.9))) != 0)
            57
        }
        811 -> {
            if ((b(((b((((f.dVar31) + (f.dVar46))) < (f.dVar48))) != 0) && ((run { run { f.bVar2 = b((0) != 0); b((0) != 0) }; b(!((b((f.dVar48).isNaN())) != 0)) }) != 0))) != 0) 810 else 57
        }
        812 -> {
            f.bVar2 = b((0) != 0)
            811
        }
        813 -> {
            if ((b(((b(((b(((b(((b((f.dVar38) < (3.9))) != 0) && ((b((f.dVar46) < (3.9))) != 0))) != 0) && ((b((f.dVar53) < (3.9))) != 0))) != 0) && ((run { run { f.dVar31 = ((f.dVar57) * (0.75)); ((f.dVar57) * (0.75)) }; b(((b((((f.dVar31) + (f.dVar38))) < (4.0))) != 0) && ((b((((f.dVar31) + (f.dVar46))) < (3.5))) != 0)) }) != 0))) != 0) && ((b((((f.dVar31) + (f.dVar53))) < (3.9))) != 0))) != 0) 812 else 806
        }
        814 -> {
            f.result = f32(((f.fVar54) * (0.75)))
            C_DONE
        }
        815 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        816 -> {
            if ((f.bVar4) != 0) 815 else 814
        }
        817 -> {
            f.bVar4 = b((b((f.fVar58) < (3.0))) != 0)
            816
        }
        818 -> {
            if ((b(((b(!((f.bVar2) != 0))) != 0) && ((run { run { f.bVar4 = b((0) != 0); b((0) != 0) }; b(!((b((f.fVar58).isNaN())) != 0)) }) != 0))) != 0) 817 else 816
        }
        819 -> {
            f.bVar4 = b((1) != 0)
            818
        }
        820 -> {
            f.bVar2 = b((b((f.dVar44) < (0.6))) != 0)
            819
        }
        821 -> {
            if ((b(((b((60.0) < (f.param_20))) != 0) && ((run { run { f.bVar2 = b((0) != 0); b((0) != 0) }; b(!((b((f.dVar44).isNaN())) != 0)) }) != 0))) != 0) 820 else 819
        }
        822 -> {
            f.bVar2 = b((0) != 0)
            821
        }
        823 -> {
            if ((b(((b(((b((f.dVar53) < (3.9))) != 0) && ((b(((b(((b((f.dVar38) < (3.9))) != 0) && ((b((f.param_5) < (f.param_31))) != 0))) != 0) && ((b((f.param_4) < (f.param_31))) != 0))) != 0))) != 0) && ((b(((b((f.param_3) < (f.param_31))) != 0) && ((b((f.dVar47) < (DAT_0012ef38))) != 0))) != 0))) != 0) 822 else 813
        }
        824 -> {
            if ((b(((b((f.dVar47) <= (0.35))) != 0) || ((b((4.0) <= (f.fVar36))) != 0))) != 0) 823 else 58
        }
        825 -> {
            if ((b(((b(((b(((b((f.param_20) <= (48.0))) != 0) || ((b((f.dVar48) <= (2.8))) != 0))) != 0) || ((b(((b((f.dVar57) <= (0.6))) != 0) || ((b(((b(((b((f.fVar28) <= (0.6))) != 0) && ((b((f.fVar27) <= (0.6))) != 0))) != 0) && ((b((f.fVar23) <= (0.6))) != 0))) != 0))) != 0))) != 0) || ((b((f.fVar36) <= (3.0))) != 0))) != 0) 781 else 824
        }
        826 -> {
            if ((b(((b(((b((f.param_31) < (f.fVar36))) != 0) || ((b((3.9) <= (f.dVar33))) != 0))) != 0) || ((b((f.fVar54) <= (0.5))) != 0))) != 0) 825 else 171
        }
        827 -> {
            f.bVar4 = b((b((f.dVar57) < (DAT_0012ee78))) != 0)
            61
        }
        828 -> {
            f.bVar6 = b((b((f.dVar57) == (DAT_0012ee78))) != 0)
            827
        }
        829 -> {
            f.bVar2 = b((b(((b((f.dVar57).isNaN())) != 0) || ((b((DAT_0012ee78).isNaN())) != 0))) != 0)
            828
        }
        830 -> {
            35
        }
        831 -> {
            if ((b((f.dVar35) < (3.9))) != 0) 830 else 829
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep26(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        832 -> {
            62
        }
        833 -> {
            if ((b(((b((((f.dVar48) + (f.dVar46))) < (DAT_0012f030))) != 0) && ((b(((b(((b((((f.dVar48) + (f.dVar38))) < (3.5))) != 0) || ((b((((f.dVar48) + (f.dVar53))) < (3.5))) != 0))) != 0) || ((b((((f.dVar48) + (f.dVar46))) < (2.8))) != 0))) != 0))) != 0) 832 else 831
        }
        834 -> {
            f.dVar48 = ((f.dVar57) * (0.25))
            833
        }
        835 -> {
            63
        }
        836 -> {
            if ((b(((b((((f.dVar31) + (f.dVar46))) < (DAT_0012f030))) != 0) && ((b(((b(((b((((f.dVar31) + (f.dVar38))) < (3.5))) != 0) || ((b((((f.dVar31) + (f.dVar53))) < (3.5))) != 0))) != 0) || ((b((((f.dVar31) + (f.dVar46))) < (2.8))) != 0))) != 0))) != 0) 835 else 834
        }
        837 -> {
            f.dVar31 = ((f.dVar57) * (0.5))
            836
        }
        838 -> {
            63
        }
        839 -> {
            if ((b(((b((((f.dVar31) + (f.dVar46))) < (DAT_0012f030))) != 0) && ((b(((b(((b((((f.dVar31) + (f.dVar38))) < (3.5))) != 0) || ((b((((f.dVar31) + (f.dVar53))) < (3.5))) != 0))) != 0) || ((b((((f.dVar31) + (f.dVar46))) < (2.8))) != 0))) != 0))) != 0) 838 else 837
        }
        840 -> {
            f.dVar31 = ((f.dVar57) * (0.75))
            839
        }
        841 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        842 -> {
            if ((b((f.fVar58) < (2.8))) != 0) 841 else 840
        }
        843 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        844 -> {
            if ((b((f.fVar30) < (3.5))) != 0) 843 else 842
        }
        845 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        846 -> {
            if ((b((f.fVar24) < (3.5))) != 0) 845 else 844
        }
        847 -> {
            if ((b((f.fVar58) < (DAT_0012f030))) != 0) 846 else 840
        }
        848 -> {
            32
        }
        849 -> {
            63
        }
        850 -> {
            if ((b((((f.dVar31) + (f.dVar48))) <= (2.8))) != 0) 849 else 848
        }
        851 -> {
            f.dVar31 = ((f.dVar57) * (0.75))
            850
        }
        852 -> {
            if ((b(((b(((b((DAT_0012ef60) < (f.dVar44))) != 0) && ((b((8.0) < (f.param_21))) != 0))) != 0) && ((b(((b((6.0) < (f.param_22))) != 0) && ((b(((b(((b((6.0) < (f.param_23))) != 0) && ((b((DAT_0012f030) < (f.dVar33))) != 0))) != 0) && ((b((DAT_0012ee78) < (f.dVar57))) != 0))) != 0))) != 0))) != 0) 851 else 847
        }
        853 -> {
            if ((b(((b(((b(((b((2.5) <= (f.param_31))) != 0) || ((b(((b((7.8) <= (f.param_19))) != 0) || ((b((11.0) <= (f.param_21))) != 0))) != 0))) != 0) || ((b((7.0) <= (f.param_22))) != 0))) != 0) || ((b(((b(((b((7.0) <= (f.param_23))) != 0) || ((b((f.param_20) <= (60.0))) != 0))) != 0) || ((b((3.9) <= (f.dVar33))) != 0))) != 0))) != 0) 826 else 852
        }
        854 -> {
            f.fVar24 = f32(f32((f.fVar54) + (f.param_5)))
            853
        }
        855 -> {
            f.dVar33 = f.fVar36
            854
        }
        856 -> {
            33
        }
        857 -> {
            if ((b(((b((DAT_0012f098) < (f.dVar48))) != 0) && ((b(((b(((b(((b((DAT_0012f098) < (f.dVar31))) != 0) && ((b(((b(((b((f.dVar46) < (DAT_0012f050))) != 0) || ((b((f.dVar53) < (DAT_0012f050))) != 0))) != 0) || ((b((f.dVar38) < (DAT_0012f050))) != 0))) != 0))) != 0) && ((b((DAT_0012f058) < (f.dVar57))) != 0))) != 0) && ((b(((b((7.0) < (f.param_22))) != 0) || ((b((7.0) < (f.param_23))) != 0))) != 0))) != 0))) != 0) 856 else 855
        }
        858 -> {
            30
        }
        859 -> {
            63
        }
        860 -> {
            if ((b((f.dVar57) < (DAT_0012ee78))) != 0) 859 else 858
        }
        861 -> {
            f.dVar31 = ((f.dVar57) * (0.5))
            860
        }
        862 -> {
            f.dVar32 = ((f.dVar57) * (0.25))
            861
        }
        863 -> {
            29
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep27(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        864 -> {
            f.bVar2 = b((b(((b(!((f.bVar6) != 0))) != 0) && ((b((f.bVar4) == (f.bVar2))) != 0))) != 0)
            863
        }
        865 -> {
            f.bVar4 = b((b((f.dVar57) < (DAT_0012ee78))) != 0)
            36
        }
        866 -> {
            f.bVar6 = b((b((f.dVar57) == (DAT_0012ee78))) != 0)
            865
        }
        867 -> {
            f.bVar2 = b((b(((b((f.dVar57).isNaN())) != 0) || ((b((DAT_0012ee78).isNaN())) != 0))) != 0)
            866
        }
        868 -> {
            if ((b((3.9) <= (f.dVar35))) != 0) 867 else 37
        }
        869 -> {
            30
        }
        870 -> {
            if ((b(((b((((f.dVar32) + (f.dVar46))) < (3.5))) != 0) && ((b(((b(((b((((f.dVar32) + (f.dVar38))) < (3.9))) != 0) || ((b((((f.dVar32) + (f.dVar53))) < (3.9))) != 0))) != 0) || ((b((((f.dVar32) + (f.dVar46))) < (DAT_0012f030))) != 0))) != 0))) != 0) 869 else 868
        }
        871 -> {
            f.dVar32 = ((f.dVar57) * (0.25))
            870
        }
        872 -> {
            63
        }
        873 -> {
            if ((b(((b((((f.dVar31) + (f.dVar46))) < (3.5))) != 0) && ((b(((b(((b((((f.dVar31) + (f.dVar38))) < (3.9))) != 0) || ((b((((f.dVar31) + (f.dVar53))) < (3.9))) != 0))) != 0) || ((b((((f.dVar31) + (f.dVar46))) < (DAT_0012f030))) != 0))) != 0))) != 0) 872 else 871
        }
        874 -> {
            f.dVar31 = ((f.dVar57) * (0.5))
            873
        }
        875 -> {
            63
        }
        876 -> {
            if ((b(((b((f.dVar48) < (3.5))) != 0) && ((b(((b(((b((((f.dVar31) + (f.dVar38))) < (3.9))) != 0) || ((b((((f.dVar31) + (f.dVar53))) < (3.9))) != 0))) != 0) || ((b((f.dVar48) < (DAT_0012f030))) != 0))) != 0))) != 0) 875 else 874
        }
        877 -> {
            63
        }
        878 -> {
            62
        }
        879 -> {
            if ((b((DAT_0012ee78) <= (f.dVar57))) != 0) 878 else 877
        }
        880 -> {
            f.dVar31 = ((f.dVar57) * (0.5))
            879
        }
        881 -> {
            61
        }
        882 -> {
            f.bVar4 = b((b((f.dVar57) < (DAT_0012ee78))) != 0)
            881
        }
        883 -> {
            f.bVar6 = b((b((f.dVar57) == (DAT_0012ee78))) != 0)
            882
        }
        884 -> {
            f.bVar2 = b((b(((b((f.dVar57).isNaN())) != 0) || ((b((DAT_0012ee78).isNaN())) != 0))) != 0)
            883
        }
        885 -> {
            if ((b((3.9) <= (f.dVar35))) != 0) 884 else 35
        }
        886 -> {
            62
        }
        887 -> {
            if ((b(((b((f.dVar46) < (3.0))) != 0) && ((b(((b(((b((((((f.dVar57) * (0.25))) + (f.dVar38))) < (3.5))) != 0) || ((b((f.fVar30) < (3.9))) != 0))) != 0) || ((b((f.dVar46) < (2.8))) != 0))) != 0))) != 0) 886 else 885
        }
        888 -> {
            f.dVar46 = ((((f.dVar57) * (0.25))) + (f.dVar46))
            887
        }
        889 -> {
            63
        }
        890 -> {
            if ((b(((b((((f.dVar31) + (f.dVar46))) < (3.0))) != 0) && ((b(((b(((b((((f.dVar31) + (f.dVar38))) < (3.5))) != 0) || ((b((f.fVar30) < (3.9))) != 0))) != 0) || ((b((((f.dVar31) + (f.dVar46))) < (2.8))) != 0))) != 0))) != 0) 889 else 888
        }
        891 -> {
            f.dVar31 = ((f.dVar57) * (0.5))
            890
        }
        892 -> {
            63
        }
        893 -> {
            if ((b(((b((f.dVar48) < (3.0))) != 0) && ((b(((b(((b((((f.dVar31) + (f.dVar38))) < (3.5))) != 0) || ((b((f.fVar30) < (3.9))) != 0))) != 0) || ((b((f.dVar48) < (2.8))) != 0))) != 0))) != 0) 892 else 891
        }
        894 -> {
            if ((b((f.param_16) <= (3.5))) != 0) 893 else 876
        }
        895 -> {
            f.dVar48 = ((f.dVar31) + (f.dVar46))
            894
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep28(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        896 -> {
            f.dVar31 = ((f.dVar57) * (0.75))
            895
        }
        897 -> {
            30
        }
        898 -> {
            if ((b((((f.dVar32) + (f.dVar46))) < (f.dVar48))) != 0) 897 else 868
        }
        899 -> {
            f.dVar32 = ((f.dVar57) * (0.25))
            898
        }
        900 -> {
            63
        }
        901 -> {
            if ((b(((b((((f.dVar31) + (f.dVar46))) < (f.dVar48))) != 0) || ((run { run { f.dVar31 = ((f.dVar57) * (0.5)); ((f.dVar57) * (0.5)) }; b((((f.dVar31) + (f.dVar46))) < (f.dVar48)) }) != 0))) != 0) 900 else 899
        }
        902 -> {
            f.dVar31 = ((f.dVar57) * (0.75))
            901
        }
        903 -> {
            if ((b(((b(((b((3.9) <= (f.dVar46))) != 0) || ((b((f.param_20) <= (48.0))) != 0))) != 0) || ((b(((b((3.9) <= (f.dVar53))) != 0) || ((b(((b((3.9) <= (f.dVar38))) != 0) || ((b((0.6) <= (f.fVar24))) != 0))) != 0))) != 0))) != 0) 896 else 902
        }
        904 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        905 -> {
            if ((b((f.fVar58) < (2.8))) != 0) 904 else 903
        }
        906 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        907 -> {
            if ((b((f.fVar30) < (3.9))) != 0) 906 else 905
        }
        908 -> {
            if ((b((f.fVar58) < (3.0))) != 0) 907 else 903
        }
        909 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        910 -> {
            if ((b((f.fVar36) <= (3.0))) != 0) 909 else 908
        }
        911 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        912 -> {
            if ((b(((b(((b((f.fVar28) <= (0.7))) != 0) && ((b((f.fVar27) <= (0.7))) != 0))) != 0) && ((b((f.fVar23) <= (0.7))) != 0))) != 0) 911 else 910
        }
        913 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        914 -> {
            if ((b((f.dVar57) <= (DAT_0012f040))) != 0) 913 else 912
        }
        915 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        916 -> {
            if ((b((f.param_16) <= (3.0))) != 0) 915 else 914
        }
        917 -> {
            f.result = f32(f32(((f.dVar57) * (0.75))))
            C_DONE
        }
        918 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        919 -> {
            if ((f.bVar2) != 0) 918 else 917
        }
        920 -> {
            f.bVar2 = b((b((f.dVar44) < (DAT_0012ef60))) != 0)
            919
        }
        921 -> {
            if ((b(((b((f.dVar48) <= (((((f.dVar57) * (0.75))) + (f.dVar46))))) != 0) && ((run { run { f.bVar2 = b((0) != 0); b((0) != 0) }; b(((b(!((b((f.dVar44).isNaN())) != 0))) != 0) && ((b(!((b((DAT_0012ef60).isNaN())) != 0))) != 0)) }) != 0))) != 0) 920 else 919
        }
        922 -> {
            f.bVar2 = b((1) != 0)
            921
        }
        923 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        924 -> {
            if ((b((f32((f.fVar54) + (f.param_16))) <= (DAT_0012f098))) != 0) 923 else 922
        }
        925 -> {
            if ((b(((b((0.35) < (f.dVar47))) != 0) && ((b((f.fVar36) < (4.0))) != 0))) != 0) 924 else 916
        }
        926 -> {
            36
        }
        927 -> {
            f.bVar4 = b((b((f.dVar57) < (DAT_0012ee78))) != 0)
            926
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep29(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        928 -> {
            f.bVar6 = b((b((f.dVar57) == (DAT_0012ee78))) != 0)
            927
        }
        929 -> {
            f.bVar2 = b((b(((b((f.dVar57).isNaN())) != 0) || ((b((DAT_0012ee78).isNaN())) != 0))) != 0)
            928
        }
        930 -> {
            if ((b((3.9) <= (f.dVar35))) != 0) 929 else 37
        }
        931 -> {
            30
        }
        932 -> {
            if ((b(((b((((f.dVar32) + (f.dVar46))) < (3.5))) != 0) && ((b(((b(((b((((f.dVar32) + (f.dVar38))) < (3.9))) != 0) || ((b((f.fVar30) < (3.9))) != 0))) != 0) || ((b((((f.dVar32) + (f.dVar46))) < (DAT_0012f030))) != 0))) != 0))) != 0) 931 else 930
        }
        933 -> {
            f.dVar32 = ((f.dVar57) * (0.25))
            932
        }
        934 -> {
            63
        }
        935 -> {
            if ((b(((b((((f.dVar31) + (f.dVar46))) < (3.5))) != 0) && ((b(((b(((b((((f.dVar31) + (f.dVar38))) < (3.9))) != 0) || ((b((f.fVar30) < (3.9))) != 0))) != 0) || ((b((((f.dVar31) + (f.dVar46))) < (DAT_0012f030))) != 0))) != 0))) != 0) 934 else 933
        }
        936 -> {
            f.dVar31 = ((f.dVar57) * (0.5))
            935
        }
        937 -> {
            63
        }
        938 -> {
            if ((b(((b((((f.dVar31) + (f.dVar46))) < (3.5))) != 0) && ((b(((b(((b((((f.dVar31) + (f.dVar38))) < (3.9))) != 0) || ((b((f.fVar30) < (3.9))) != 0))) != 0) || ((b((((f.dVar31) + (f.dVar46))) < (DAT_0012f030))) != 0))) != 0))) != 0) 937 else 936
        }
        939 -> {
            f.dVar31 = ((f.dVar57) * (0.75))
            938
        }
        940 -> {
            33
        }
        941 -> {
            if ((b((f.param_16) <= (3.5))) != 0) 940 else 939
        }
        942 -> {
            59
        }
        943 -> {
            if ((b(((b(((b(((b(((b((f.param_19) < (9.0))) != 0) && ((b((48.0) < (f.param_20))) != 0))) != 0) && ((b((0.3) < (f.dVar50))) != 0))) != 0) && ((b(((b((0.3) < (f.dVar11))) != 0) && ((b((0.3) < (f.dVar45))) != 0))) != 0))) != 0) && ((b(((b((f.dVar46) < (4.1))) != 0) || ((b(((b((f.dVar53) < (4.1))) != 0) || ((b((f.dVar38) < (4.1))) != 0))) != 0))) != 0))) != 0) 942 else 941
        }
        944 -> {
            if ((b(((b(((b(((b((f.dVar48) <= (DAT_0012f048))) != 0) || ((b((f.dVar31) <= (DAT_0012f048))) != 0))) != 0) || ((b(((b(((b((DAT_0012f050) <= (f.dVar46))) != 0) && ((b(((b((DAT_0012f050) <= (f.dVar53))) != 0) && ((b((DAT_0012f050) <= (f.dVar38))) != 0))) != 0))) != 0) || ((b((f.dVar57) <= (0.7))) != 0))) != 0))) != 0) || ((b(((b((f.param_22) <= (6.5))) != 0) && ((b((f.param_23) <= (6.5))) != 0))) != 0))) != 0) 925 else 943
        }
        945 -> {
            if ((b(((b((f.fVar51) < (DAT_0012ee78))) != 0) && ((b(((b((0.0) <= (f.fVar51))) != 0) && ((b((DAT_0012f060) < (f.dVar31))) != 0))) != 0))) != 0) 944 else 857
        }
        946 -> {
            f.fVar30 = f32(f32((f.fVar54) + (f.param_4)))
            945
        }
        947 -> {
            f.fVar51 = f32(f32((f.param_31) - (f.fVar36)))
            946
        }
        948 -> {
            f.result = f32(((f.fVar54) * (0.25)))
            C_DONE
        }
        949 -> {
            f.result = f32(((f.fVar54) * (0.5)))
            C_DONE
        }
        950 -> {
            if ((b(((b((3.0) <= (f.param_4))) != 0) && ((b(((b((3.0) <= (f.param_5))) != 0) || ((b((f.dVar57) <= (DAT_0012ee78))) != 0))) != 0))) != 0) 32 else 33
        }
        951 -> {
            32
        }
        952 -> {
            33
        }
        953 -> {
            if ((b(((b((DAT_0012ee78) <= (f.dVar57))) != 0) && ((b((3.9) <= (((((f.dVar57) * (0.5))) + (f.dVar35))))) != 0))) != 0) 952 else 951
        }
        954 -> {
            if ((b((f.dVar35) < (3.9))) != 0) 953 else 31
        }
        955 -> {
            59
        }
        956 -> {
            if ((b((f.dVar44) < (0.6))) != 0) 955 else 954
        }
        957 -> {
            63
        }
        958 -> {
            if ((b(((b(((b((((f.dVar31) + (f.dVar48))) < (3.9))) != 0) || ((run { run { f.dVar31 = ((f.dVar57) * (0.5)); ((f.dVar57) * (0.5)) }; b((((f.dVar31) + (f.dVar48))) < (3.9)) }) != 0))) != 0) || ((run { run { f.dVar31 = ((f.dVar57) * (0.25)); ((f.dVar57) * (0.25)) }; b((((f.dVar31) + (f.dVar48))) < (3.9)) }) != 0))) != 0) 957 else 956
        }
        959 -> {
            f.dVar31 = ((f.dVar57) * (0.75))
            958
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep30(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        960 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        961 -> {
            if ((b((f32((f.fVar54) + (f.param_16))) < (3.9))) != 0) 960 else 959
        }
        962 -> {
            if ((b(((b((f.dVar48) < (DAT_0012f060))) != 0) && ((b((DAT_0012ef60) < (f.dVar44))) != 0))) != 0) 961 else 956
        }
        963 -> {
            32
        }
        964 -> {
            if ((b(((b((3.5) <= (f.param_3))) != 0) && ((b(((b((3.5) <= (f.param_4))) != 0) && ((b((3.5) <= (f.param_5))) != 0))) != 0))) != 0) 963 else 962
        }
        965 -> {
            34
        }
        966 -> {
            if ((b(((b((DAT_0012f030) <= (f.dVar53))) != 0) || ((b(((b((f.param_21) <= (8.5))) != 0) || ((b(((b((f.param_22) <= (7.0))) != 0) && ((b((f.param_23) <= (7.0))) != 0))) != 0))) != 0))) != 0) 965 else 964
        }
        967 -> {
            32
        }
        968 -> {
            33
        }
        969 -> {
            if ((b(((b((3.0) <= (f.param_3))) != 0) || ((b((3.0) <= (f.param_5))) != 0))) != 0) 968 else 967
        }
        970 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        971 -> {
            if ((b(((b((f.dVar46) < (3.9))) != 0) && ((b(((b((f.dVar53) < (3.9))) != 0) && ((b((f.dVar38) < (3.9))) != 0))) != 0))) != 0) 970 else 969
        }
        972 -> {
            if ((b(((b(((b((8.5) < (f.param_21))) != 0) && ((b((6.0) < (f.param_22))) != 0))) != 0) && ((b(((b((f.dVar53) < (3.3))) != 0) && ((b(((b((6.0) < (f.param_23))) != 0) && ((b(((b((2.0) < (f32((f.fVar26) / (f.fVar22))))) != 0) || ((b((DAT_0012ef60) < (f.dVar44))) != 0))) != 0))) != 0))) != 0))) != 0) 971 else 966
        }
        973 -> {
            if ((b(((b(((b((3.0) < (f.param_16))) != 0) && ((b((72.0) < (f.param_20))) != 0))) != 0) && ((b((f.dVar47) < (0.35))) != 0))) != 0) 972 else 34
        }
        974 -> {
            f.fVar26 = f32(f32((f.param_10) - (f.param_4)))
            973
        }
        975 -> {
            59
        }
        976 -> {
            33
        }
        977 -> {
            if ((b(((b(((b((3.9) <= (f.dVar38))) != 0) || ((b((4.5) <= (f.param_16))) != 0))) != 0) || ((b(((b((f.param_5) < (3.0))) != 0) && ((b((6.3) < (f.dVar42))) != 0))) != 0))) != 0) 976 else 975
        }
        978 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        979 -> {
            if ((b(((b(((b((f.dVar46) < (3.9))) != 0) && ((b((f.dVar53) < (3.9))) != 0))) != 0) && ((b((f.dVar38) < (3.9))) != 0))) != 0) 978 else 977
        }
        980 -> {
            if ((b(((b(((b(((b((DAT_0012f048) < (f.dVar48))) != 0) && ((b(((b((60.0) < (f.param_20))) != 0) && ((b((f.dVar47) < (0.35))) != 0))) != 0))) != 0) && ((b(((b(((b((f.param_3) < (3.5))) != 0) || ((b((f.param_4) < (3.5))) != 0))) != 0) || ((b((f.param_5) < (3.5))) != 0))) != 0))) != 0) && ((b(((b((f.fVar18) < (0.25))) != 0) && ((b(((b(((b((f.param_19) < (10.0))) != 0) && ((b((6.8) < (f.dVar59))) != 0))) != 0) && ((b((6.8) < (f.dVar42))) != 0))) != 0))) != 0))) != 0) 979 else 974
        }
        981 -> {
            33
        }
        982 -> {
            63
        }
        983 -> {
            32
        }
        984 -> {
            if ((b((((f.dVar31) + (f.dVar46))) < (DAT_0012f030))) != 0) 983 else 982
        }
        985 -> {
            f.dVar31 = ((f.dVar57) * (0.25))
            984
        }
        986 -> {
            59
        }
        987 -> {
            if ((b(((b(((b((3.5) <= (f.param_3))) != 0) && ((b(((b((3.5) <= (f.param_4))) != 0) && ((b((3.5) <= (f.param_5))) != 0))) != 0))) != 0) || ((b(((b((f.param_22) <= (6.0))) != 0) && ((b((f.param_23) <= (6.0))) != 0))) != 0))) != 0) 986 else 985
        }
        988 -> {
            if ((b(((b(((b((f.dVar53) < (3.9))) != 0) || ((b((f.dVar38) < (3.9))) != 0))) != 0) && ((b((f.param_16) < (4.5))) != 0))) != 0) 987 else 981
        }
        989 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        990 -> {
            if ((b(((b(((b((f.dVar46) < (3.9))) != 0) && ((b((f.dVar53) < (3.9))) != 0))) != 0) && ((b((f.dVar38) < (3.9))) != 0))) != 0) 989 else 988
        }
        991 -> {
            if ((b(((b(((b((3.9) < (f.dVar48))) != 0) && ((b(((b((60.0) < (f.param_20))) != 0) && ((b((f.dVar47) < (0.35))) != 0))) != 0))) != 0) && ((b(((b(((b((f.param_3) < (3.5))) != 0) || ((b((f.param_4) < (3.5))) != 0))) != 0) || ((b(((b((f.param_5) < (3.5))) != 0) && ((b((f.fVar18) < (0.25))) != 0))) != 0))) != 0))) != 0) 990 else 980
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep31(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        992 -> {
            f.dVar47 = f.fVar26
            991
        }
        993 -> {
            63
        }
        994 -> {
            30
        }
        995 -> {
            if ((b(((b((f.param_5) < (3.0))).and(f.bVar2)) != 0)) != 0) 994 else 993
        }
        996 -> {
            f.dVar31 = ((f.dVar57) * (0.5))
            995
        }
        997 -> {
            f.dVar32 = ((f.dVar57) * (0.25))
            996
        }
        998 -> {
            f.result = f32(f32(f.dVar32))
            C_DONE
        }
        999 -> {
            if ((b((f.param_4) < (3.0))) != 0) 30 else 997
        }
        1000 -> {
            f.dVar32 = ((f.dVar57) * (0.25))
            999
        }
        1001 -> {
            f.bVar2 = b((b((DAT_0012ee78) < (f.dVar57))) != 0)
            29
        }
        1002 -> {
            37
        }
        1003 -> {
            if ((b((f.dVar35) < (3.9))) != 0) 1002 else 1001
        }
        1004 -> {
            30
        }
        1005 -> {
            if ((b((((f.dVar32) + (f.dVar46))) < (3.0))) != 0) 1004 else 1003
        }
        1006 -> {
            f.dVar32 = ((f.dVar57) * (0.25))
            1005
        }
        1007 -> {
            63
        }
        1008 -> {
            if ((b(((b((((f.dVar31) + (f.dVar46))) < (3.0))) != 0) || ((run { run { f.dVar31 = ((f.dVar57) * (0.5)); ((f.dVar57) * (0.5)) }; b((((f.dVar31) + (f.dVar46))) < (3.0)) }) != 0))) != 0) 1007 else 1006
        }
        1009 -> {
            f.dVar31 = ((f.dVar57) * (0.75))
            1008
        }
        1010 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        1011 -> {
            if ((b((f.fVar58) < (3.0))) != 0) 1010 else 1009
        }
        1012 -> {
            if ((b(((b((3.0) < (f.param_16))) != 0) && ((b(((b(((b(((b(((b((9.0) < (f.param_23))) != 0) || ((b(((b((DAT_0012f070) < (f.dVar44))) != 0) && ((b((7.8) < (f.dVar59))) != 0))) != 0))) != 0) && ((b((DAT_0012ee90) < (f.dVar44))) != 0))) != 0) && ((b(((b(((b((f.dVar48) < (3.8))) != 0) && ((b((f.param_20) < (42.0))) != 0))) != 0) && ((b((13.0) < (f.param_21))) != 0))) != 0))) != 0) && ((b((0.5) < (f.fVar54))) != 0))) != 0))) != 0) 1011 else 992
        }
        1013 -> {
            f.fVar58 = f32(f32((f.fVar54) + (f.param_3)))
            1012
        }
        1014 -> {
            63
        }
        1015 -> {
            32
        }
        1016 -> {
            if ((b((3.9) <= (((f.dVar31) + (f.dVar35))))) != 0) 1015 else 1014
        }
        1017 -> {
            f.dVar31 = ((f.dVar57) * (0.75))
            1016
        }
        1018 -> {
            if ((b(((b(((b(((b(((b((f.dVar48) < (2.8))) != 0) && ((b((DAT_0012f058) < (f.dVar44))) != 0))) != 0) && ((b((10.0) < (f.param_21))) != 0))) != 0) && ((b(((b(((b((6.0) < (f.param_22))) != 0) || ((b(((b((6.0) < (f.param_23))) != 0) && ((b((f.fVar26) < (0.35))) != 0))) != 0))) != 0) && ((b((0.6) < (f.dVar57))) != 0))) != 0))) != 0) && ((b(((b(((b((f.dVar35) < (3.9))) != 0) || ((b(((b((f.param_2) < (4.5))) != 0) && ((b((f.param_16) < (2.5))) != 0))) != 0))) != 0) && ((b((3.9) < (f.fVar58))) != 0))) != 0))) != 0) 1017 else 1013
        }
        1019 -> {
            63
        }
        1020 -> {
            33
        }
        1021 -> {
            if ((b(((b((3.9) <= (((f.dVar31) + (f.dVar35))))) != 0) && ((run { run { f.dVar31 = ((f.dVar57) * (0.5)); ((f.dVar57) * (0.5)) }; b((3.9) <= (((f.dVar31) + (f.dVar35)))) }) != 0))) != 0) 1020 else 1019
        }
        1022 -> {
            f.dVar31 = ((f.dVar57) * (0.75))
            1021
        }
        1023 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep32(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        1024 -> {
            if ((b((f.fVar58) < (3.9))) != 0) 1023 else 1022
        }
        1025 -> {
            if ((b(((b(((b(((b(((b(((b(((b((f.dVar48) < (3.9))) != 0) && ((b((DAT_0012ef60) < (f.dVar44))) != 0))) != 0) && ((b((8.0) < (f.param_21))) != 0))) != 0) && ((b(((b((6.0) < (f.param_22))) != 0) || ((b(((b((6.0) < (f.param_23))) != 0) && ((b((f.fVar26) < (DAT_0012ef38))) != 0))) != 0))) != 0))) != 0) && ((b(((b((1.5) < (f.fVar54))) != 0) || ((b(((b((f.dVar48) < (DAT_0012f030))) != 0) && ((b((DAT_0012f058) < (f.dVar57))) != 0))) != 0))) != 0))) != 0) && ((b(((b((f.dVar35) < (DAT_0012f050))) != 0) || ((b(((b((f.param_2) < (4.5))) != 0) && ((b((DAT_0012ee78) < (f.dVar44))) != 0))) != 0))) != 0))) != 0) && ((b((3.9) < (f.fVar58))) != 0))) != 0) 1024 else 1018
        }
        1026 -> {
            f.fVar58 = f32(f32((f.fVar54) + (f.param_2)))
            1025
        }
        1027 -> {
            f.dVar35 = f.param_2
            1026
        }
        1028 -> {
            f.dVar57 = f.fVar54
            1027
        }
        1029 -> {
            f.dVar44 = f.fVar22
            1028
        }
        1030 -> {
            f.result = f32(f.fVar54)
            C_DONE
        }
        1031 -> {
            if ((b((f.param_14) < (0x241))) != 0) 1030 else 1029
        }
        1032 -> {
            f.bVar9 = 1
            28
        }
        1033 -> {
            f.bVar9 = 1
            28
        }
        1034 -> {
            if ((b(((b(!((f.bVar5) != 0))) != 0) && ((b((f.bVar3) == (f.bVar7))) != 0))) != 0) 1033 else 28
        }
        1035 -> {
            f.bVar7 = b((0) != 0)
            1034
        }
        1036 -> {
            f.bVar5 = b((b((f.fVar22) == (1.0))) != 0)
            1035
        }
        1037 -> {
            f.bVar3 = b((b((f.fVar22) < (1.0))) != 0)
            1036
        }
        1038 -> {
            if ((b(!((b((f.fVar22).isNaN())) != 0))) != 0) 1037 else 1034
        }
        1039 -> {
            f.bVar7 = b((1) != 0)
            1038
        }
        1040 -> {
            f.bVar5 = b((0) != 0)
            1039
        }
        1041 -> {
            f.bVar3 = b((0) != 0)
            1040
        }
        1042 -> {
            if ((b(((b(!((f.bVar4) != 0))) != 0) && ((b((f.bVar2) == (f.bVar6))) != 0))) != 0) 1041 else 1034
        }
        1043 -> {
            f.bVar7 = b((0) != 0)
            1042
        }
        1044 -> {
            f.bVar5 = b((1) != 0)
            1043
        }
        1045 -> {
            f.bVar3 = b((0) != 0)
            1044
        }
        1046 -> {
            f.bVar6 = b((0) != 0)
            1045
        }
        1047 -> {
            f.bVar4 = b((b((f.param_19) == (10.0))) != 0)
            1046
        }
        1048 -> {
            f.bVar2 = b((b((f.param_19) < (10.0))) != 0)
            1047
        }
        1049 -> {
            if ((b(!((b((f.param_19).isNaN())) != 0))) != 0) 1048 else 1045
        }
        1050 -> {
            f.bVar6 = b((1) != 0)
            1049
        }
        1051 -> {
            f.bVar4 = b((0) != 0)
            1050
        }
        1052 -> {
            f.bVar2 = b((0) != 0)
            1051
        }
        1053 -> {
            if ((b((6.5) < (f.param_23))) != 0) 1052 else 1045
        }
        1054 -> {
            f.bVar6 = b((0) != 0)
            1053
        }
        1055 -> {
            f.bVar4 = b((1) != 0)
            1054
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep33(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        1056 -> {
            f.bVar2 = b((0) != 0)
            1055
        }
        1057 -> {
            if ((b(((b(((b(((b(((b((f.param_3) < (3.5))) != 0) && ((b((3.9) < (f.dVar48))) != 0))) != 0) && ((b(((b((0.7) < (f.fVar12))) != 0) || ((b((0.7) < (f.fVar23))) != 0))) != 0))) != 0) && ((b(((b((0.35) < (f.fVar18))) != 0) && ((b((f.param_20) < (48.0))) != 0))) != 0))) != 0) && ((b((6.5) < (f.param_22))) != 0))) != 0) 1056 else 28
        }
        1058 -> {
            28
        }
        1059 -> {
            if ((b((f.bVar9) < (2))) != 0) 1058 else 1057
        }
        1060 -> {
            27
        }
        1061 -> {
            if ((b(((b(((b((2.5) < (f.param_3))) != 0) && ((b((DAT_0012f090) < (f.dVar42))) != 0))) != 0) && ((b((6.0) < (f.param_23))) != 0))) != 0) 1060 else 1057
        }
        1062 -> {
            if ((b(((b(((b(((b((f.param_16) <= (4.0))) != 0) || ((b((f.bVar9) < (2))) != 0))) != 0) || ((b(((b((DAT_0012f030) <= (f.dVar46))) != 0) && ((b(((b((DAT_0012f030) <= (f.dVar53))) != 0) && ((b((DAT_0012f030) <= (f.dVar38))) != 0))) != 0))) != 0))) != 0) || ((b(((b(((b((f.fVar12) <= (DAT_0012f058))) != 0) && ((b((f.fVar23) <= (DAT_0012f058))) != 0))) != 0) || ((b(((b((DAT_0012f040) <= (f.fVar18))) != 0) || ((b((f.param_20) <= (60.0))) != 0))) != 0))) != 0))) != 0) 1059 else 1061
        }
        1063 -> {
            if ((b(((b(((b(((b((f.dVar46) < (3.9))) != 0) && ((b((1) < (f.bVar9))) != 0))) != 0) && ((b(((b(((b((0.7) < (f.fVar13))) != 0) && ((b(((b(((b((f.param_4) < (2.5))) != 0) && ((b((0.7) < (f.fVar39))) != 0))) != 0) && ((b((f.dVar48) < (DAT_0012f050))) != 0))) != 0))) != 0) || ((b(((b(((b((0.7) < (f.fVar14))) != 0) && ((b((f.param_5) < (2.5))) != 0))) != 0) && ((b((0.7) < (f.fVar10))) != 0))) != 0))) != 0))) != 0) || ((b(((b(((b((f.param_3) < (3.0))) != 0) && ((b((1) < (f.bVar9))) != 0))) != 0) && ((b(((b((DAT_0012f058) < (f.fVar24))) != 0) && ((b(((b(((b((f.param_4) < (2.5))) != 0) && ((b((DAT_0012f058) < (f32((f.param_5) - (f.param_3))))) != 0))) != 0) && ((b((f.fVar25) < (0.7))) != 0))) != 0))) != 0))) != 0))) != 0) 27 else 1062
        }
        1064 -> {
            f.bVar9 = ((f.bVar9) + (b(((b((f.fVar22) < (1.0))) != 0) && ((b(((b((f.dVar48) < (3.3))) != 0) && ((b(((b((60.0) < (f.param_20))) != 0) && ((b((f.param_21) < (12.0))) != 0))) != 0))) != 0))))
            1063
        }
        1065 -> {
            f.bVar9 = 0
            26
        }
        1066 -> {
            f.bVar9 = 0
            26
        }
        1067 -> {
            if ((b(!((f.bVar2) != 0))) != 0) 1066 else 26
        }
        1068 -> {
            f.bVar2 = b((b((f.fVar18) < (0.25))) != 0)
            1067
        }
        1069 -> {
            if ((b(((b((f.param_19) < (9.0))) != 0) && ((run { run { f.bVar2 = b((0) != 0); b((0) != 0) }; b(!((b((f.fVar18).isNaN())) != 0)) }) != 0))) != 0) 1068 else 1067
        }
        1070 -> {
            f.bVar2 = b((0) != 0)
            1069
        }
        1071 -> {
            if ((b(((b(((b((DAT_0012f080) < (f.dVar48))) != 0) && ((b(((b(((b((f.dVar48) < (DAT_0012f050))) != 0) && ((b((4.0) < (f.fVar36))) != 0))) != 0) && ((b(((b(((b((f.param_3) < (2.5))) != 0) || ((b((f.param_4) < (2.5))) != 0))) != 0) || ((b((f.param_5) < (2.5))) != 0))) != 0))) != 0))) != 0) && ((b(((b(((b((60.0) < (f.param_20))) != 0) && ((b((f.fVar22) < (1.2))) != 0))) != 0) && ((b((6.3) < (f.dVar59))) != 0))) != 0))) != 0) 1070 else 26
        }
        1072 -> {
            f.bVar9 = f.bVar8
            1071
        }
        1073 -> {
            25
        }
        1074 -> {
            if ((b(((b(((b((f.param_16) < (3.0))) != 0) && ((b((f.dVar48) < (2.8))) != 0))) != 0) && ((b((1.2) < (f.fVar22))) != 0))) != 0) 1073 else 1072
        }
        1075 -> {
            26
        }
        1076 -> {
            if ((b(((b((f.dVar46) < (2.8))) != 0) || ((b((f.dVar53) < (2.8))) != 0))) != 0) 1075 else 1072
        }
        1077 -> {
            f.bVar9 = 0
            1076
        }
        1078 -> {
            if ((b((f.param_16) < (3.0))) != 0) 25 else 1072
        }
        1079 -> {
            if ((b((f.fVar22) <= (1.5))) != 0) 1074 else 1078
        }
        1080 -> {
            if ((b(((b(((b((60.0) < (f.param_20))) != 0) && ((b((6.5) < (f.param_22))) != 0))) != 0) && ((b((f.param_30) < (48.0))) != 0))) != 0) 1079 else 1072
        }
        1081 -> {
            if ((b(((b(((b((f.param_4) < (2.5))) != 0) && ((b((((f.fVar27) + (DAT_0012f088))) < (f.fVar23))) != 0))) != 0) || ((b(((b(((b((f.param_5) < (2.5))) != 0) && ((b((((f.fVar12) + (DAT_0012f088))) < (f.fVar25))) != 0))) != 0) || ((b(((b((f.param_3) < (2.5))) != 0) && ((b((((f.fVar23) + (DAT_0012f088))) < (f.fVar28))) != 0))) != 0))) != 0))) != 0) 1065 else 1080
        }
        1082 -> {
            if ((b((1) < (f.bVar8))) != 0) 1081 else 26
        }
        1083 -> {
            f.bVar9 = f.bVar8
            1082
        }
        1084 -> {
            f.bVar8 = ((f.bVar8) + (1))
            1083
        }
        1085 -> {
            if ((b(((b(((b(((b(((b((f.param_5) < (3.5))) != 0) && ((b((0.3) < (f.dVar45))) != 0))) != 0) && ((b(((b((f.fVar22) <= (1.5))) != 0) || ((b(((b(((b((f.param_16) <= (2.5))) != 0) || ((b((2.8) <= (f.dVar38))) != 0))) != 0) || ((b((f.param_30) <= (60.0))) != 0))) != 0))) != 0))) != 0) && ((b(((b((f.dVar42) <= (DAT_0012ef68))) != 0) || ((b(((b(((b(((b((3.0) <= (f.param_16))) != 0) || ((b((f.dVar59) <= (DAT_0012ef68))) != 0))) != 0) || ((b(((b((2.8) <= (f.dVar46))) != 0) || ((b((f.param_30) <= (60.0))) != 0))) != 0))) != 0) && ((b(((b(((b(((b(((b((DAT_0012f060) <= (f.param_16))) != 0) || ((b((f.dVar59) <= (DAT_0012ef68))) != 0))) != 0) || ((b((2.4) <= (f.dVar38))) != 0))) != 0) || ((b((72.0) <= (f.param_20))) != 0))) != 0) || ((b(((b((f.param_30) <= (60.0))) != 0) && ((b(((b((DAT_0012f070) <= (f.dVar38))) != 0) || ((b((f.param_22) <= (7.0))) != 0))) != 0))) != 0))) != 0))) != 0))) != 0))) != 0) && ((b(((b(((b((f.param_16) <= (3.3))) != 0) || ((b((f.param_23) <= (9.0))) != 0))) != 0) && ((b(((b(((b(((b(((b((f.param_16) <= (DAT_0012f060))) != 0) || ((b((f.param_20) <= (54.0))) != 0))) != 0) || ((b((1.2) <= (f.fVar22))) != 0))) != 0) || ((b(((b((f.param_23) <= (7.0))) != 0) || ((b((DAT_0012f080) <= (f.dVar38))) != 0))) != 0))) != 0) || ((b((f.param_30) <= (56.0))) != 0))) != 0))) != 0))) != 0) 1084 else 1083
        }
        1086 -> {
            f.dVar45 = f.fVar17
            1085
        }
        1087 -> {
            f.bVar8 = ((f.bVar8) + (1))
            1086
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep34(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        1088 -> {
            if ((b(((b(((b(((b(((b((f.param_4) < (3.5))) != 0) && ((b((0.3) < (f.dVar11))) != 0))) != 0) && ((b(((b((f.fVar22) <= (1.5))) != 0) || ((b(((b(((b((f.param_16) <= (2.5))) != 0) || ((b((2.8) <= (f.dVar53))) != 0))) != 0) || ((b((f.param_30) <= (60.0))) != 0))) != 0))) != 0))) != 0) && ((b(((b((f.dVar42) <= (DAT_0012ef68))) != 0) || ((b(((b(((b(((b((3.0) < (f.param_16))) != 0) || ((b((f.dVar59) <= (DAT_0012ef68))) != 0))) != 0) || ((b(((b((2.8) <= (f.dVar46))) != 0) || ((b((f.param_30) <= (60.0))) != 0))) != 0))) != 0) && ((b(((b(((b((f.dVar59) <= (DAT_0012ef68))) != 0) || ((b((f.param_16) <= (3.0))) != 0))) != 0) || ((b(((b((DAT_0012f060) <= (f.param_16))) != 0) || ((b(((b(((b((2.4) <= (f.dVar53))) != 0) || ((b((72.0) <= (f.param_20))) != 0))) != 0) || ((b(((b((f.param_30) <= (60.0))) != 0) && ((b(((b((DAT_0012f070) <= (f.dVar53))) != 0) || ((b((f.param_22) <= (7.0))) != 0))) != 0))) != 0))) != 0))) != 0))) != 0))) != 0))) != 0))) != 0) && ((b(((b(((b((f.param_16) <= (3.3))) != 0) || ((b((f.param_23) <= (9.0))) != 0))) != 0) && ((b(((b(((b(((b(((b((f.param_16) <= (DAT_0012f060))) != 0) || ((b((f.param_20) <= (54.0))) != 0))) != 0) || ((b((1.2) <= (f.fVar22))) != 0))) != 0) || ((b(((b((f.param_23) <= (7.0))) != 0) || ((b((DAT_0012f080) <= (f.dVar53))) != 0))) != 0))) != 0) || ((b((f.param_30) <= (56.0))) != 0))) != 0))) != 0))) != 0) 1087 else 1086
        }
        1089 -> {
            f.dVar11 = f.fVar16
            1088
        }
        1090 -> {
            f.bVar8 = 0
            1089
        }
        1091 -> {
            f.bVar8 = 1
            1089
        }
        1092 -> {
            if ((b(((b(((b(((b(((b((1.5) < (f.fVar22))) != 0) && ((b(((b(((b((2.5) < (f.param_16))) != 0) && ((b((f.dVar46) < (2.8))) != 0))) != 0) && ((b((60.0) < (f.param_30))) != 0))) != 0))) != 0) || ((b(((b((DAT_0012ef68) < (f.dVar42))) != 0) && ((b(((b(((b(((b((f.param_16) <= (3.0))) != 0) && ((b((DAT_0012ef68) < (f.dVar59))) != 0))) != 0) && ((b(((b((f.dVar46) < (2.8))) != 0) && ((b((60.0) < (f.param_30))) != 0))) != 0))) != 0) || ((b(((b(((b((DAT_0012ef68) < (f.dVar59))) != 0) && ((b((3.0) < (f.param_16))) != 0))) != 0) && ((b(((b((f.param_16) < (DAT_0012f060))) != 0) && ((b(((b(((b((f.dVar46) < (2.4))) != 0) && ((b((f.param_20) < (72.0))) != 0))) != 0) && ((b(((b((60.0) < (f.param_30))) != 0) || ((b(((b((f.dVar46) < (DAT_0012f070))) != 0) && ((b((7.0) < (f.param_22))) != 0))) != 0))) != 0))) != 0))) != 0))) != 0))) != 0))) != 0))) != 0) || ((b(((b((3.3) < (f.param_16))) != 0) && ((b((9.0) < (f.param_23))) != 0))) != 0))) != 0) || ((b(((b(((b(((b(((b((DAT_0012f060) < (f.param_16))) != 0) && ((b((54.0) < (f.param_20))) != 0))) != 0) && ((b((f.fVar22) < (1.2))) != 0))) != 0) && ((b(((b((7.0) < (f.param_23))) != 0) && ((b((f.dVar46) < (DAT_0012f080))) != 0))) != 0))) != 0) && ((b((56.0) < (f.param_30))) != 0))) != 0))) != 0) 1090 else 1091
        }
        1093 -> {
            if ((b(((b((f.param_3) < (3.5))) != 0) && ((b((0.3) < (f.dVar50))) != 0))) != 0) 1092 else 1089
        }
        1094 -> {
            f.dVar59 = f.param_23
            1093
        }
        1095 -> {
            f.dVar50 = f.fVar15
            1094
        }
        1096 -> {
            f.dVar42 = f.param_22
            1095
        }
        1097 -> {
            f.bVar8 = 0
            1096
        }
        1098 -> {
            f.fVar43 = f32(0.5)
            1097
        }
        1099 -> {
            f.fVar49 = f32(0.25)
            1098
        }
        1100 -> {
            13
        }
        1101 -> {
            f.fVar49 = f32(((((((((f.fVar36) * (3.0))) - (f.param_7))) - (f.param_4))) + (f.param_3)))
            1100
        }
        1102 -> {
            12
        }
        1103 -> {
            f.fVar49 = f32(f32((f32((f.fVar51) - (f.param_7))) - (f.param_4)))
            1102
        }
        1104 -> {
            if ((b((f.param_4) <= (f.param_3))) != 0) 1103 else 1101
        }
        1105 -> {
            21
        }
        1106 -> {
            if ((b(((b((0.5) < (f.fVar13))) != 0) && ((b((f.param_14) < (0x360))) != 0))) != 0) 1105 else 1104
        }
        1107 -> {
            10
        }
        1108 -> {
            if ((b((f.param_13) <= (f.fVar56))) != 0) 1107 else 1106
        }
        1109 -> {
            11
        }
        1110 -> {
            if ((b(((b((f.param_16) <= (f.param_4))) != 0) && ((b((1.0) < (f.param_16))) != 0))) != 0) 1109 else 1108
        }
        1111 -> {
            if ((b(((b((1.0) < (f.param_4))) != 0) && ((b((f.fVar34) < (0.5))) != 0))) != 0) 1110 else 24
        }
        1112 -> {
            f.fVar54 = f32(((f32((f.fVar49) - (f.param_16))) * (0.5)))
            24
        }
        1113 -> {
            24
        }
        1114 -> {
            f.fVar54 = f32(((f.fVar43) * (0.5)))
            1113
        }
        1115 -> {
            if ((b((f.param_4) <= (f.param_16))) != 0) 1114 else 1112
        }
        1116 -> {
            f.fVar49 = f32(f.fVar36)
            1115
        }
        1117 -> {
            8
        }
        1118 -> {
            if ((b(((b((f.fVar13) <= (0.5))) != 0) || ((b((0x35f) < (f.param_14))) != 0))) != 0) 1117 else 1116
        }
        1119 -> {
            f.fVar30 = f32(f.param_4)
            1118
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep35(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        1120 -> {
            f.fVar49 = f32(f.fVar43)
            1119
        }
        1121 -> {
            f.fVar49 = f32(f32((f.fVar51) - (f.param_4)))
            1112
        }
        1122 -> {
            if ((b(((b((0.5) <= (f.fVar58))) != 0) || ((b((f.fVar16) <= (DAT_0012ef70))) != 0))) != 0) 1120 else 1121
        }
        1123 -> {
            f.fVar54 = f32(f32((f.fVar36) - (f.param_16)))
            24
        }
        1124 -> {
            if ((b((f.param_16) < (f.fVar30))) != 0) 1123 else 24
        }
        1125 -> {
            f.fVar54 = f32(f.fVar49)
            1124
        }
        1126 -> {
            f.fVar54 = f32(((f32((f32((f.fVar51) - (f.param_3))) - (f.param_16))) * (0.5)))
            24
        }
        1127 -> {
            if ((b(((b((0.5) <= (f.fVar58))) != 0) || ((b((f.fVar15) <= (DAT_0012ef70))) != 0))) != 0) 8 else 1126
        }
        1128 -> {
            f.fVar30 = f32(f.param_3)
            1127
        }
        1129 -> {
            if ((b((f.param_4) < (f.param_3))) != 0) 1122 else 1128
        }
        1130 -> {
            if ((b(((b((f.param_4) <= (1.0))) != 0) || ((b((f.fVar34) < (0.5))) != 0))) != 0) 1111 else 1129
        }
        1131 -> {
            if ((b((f.fVar37) < (0.5))) != 0) 1130 else 24
        }
        1132 -> {
            9
        }
        1133 -> {
            f.fVar51 = f32(f32((f.fVar51) - (f.param_3)))
            1132
        }
        1134 -> {
            if ((b((f.param_2) < (f.fVar36))) != 0) 1133 else 24
        }
        1135 -> {
            f.fVar54 = f32(((f32((f32((f.fVar49) - (f.param_16))) - (f.param_2))) / (3.0)))
            24
        }
        1136 -> {
            23
        }
        1137 -> {
            f.fVar49 = f32(f32((f.fVar49) - (f.param_2)))
            1136
        }
        1138 -> {
            if ((b((f.param_3) < (f.fVar36))) != 0) 1137 else 1135
        }
        1139 -> {
            f.fVar49 = f32(((((f.fVar36) * (3.0))) - (f.param_3)))
            1138
        }
        1140 -> {
            16
        }
        1141 -> {
            f.fVar49 = f32(f32((f32((f.fVar51) - (f.param_3))) - (f.param_16)))
            1140
        }
        1142 -> {
            if ((b((f.fVar36) <= (f.param_2))) != 0) 1141 else 1139
        }
        1143 -> {
            if ((b(((b((f.param_16) <= (1.0))) != 0) || ((b((0.5) <= (f.fVar58))) != 0))) != 0) 1134 else 1142
        }
        1144 -> {
            if ((b(((b(((b((0.5) <= (f.fVar52))) != 0) || ((b((f.param_3) <= (1.0))) != 0))) != 0) || ((b((f.fVar40) < (0.5))) != 0))) != 0) 1131 else 1143
        }
        1145 -> {
            f.fVar54 = f32(((f32((f.fVar51) - (f.fVar30))) * (0.5)))
            24
        }
        1146 -> {
            f.fVar30 = f32(f.param_8)
            9
        }
        1147 -> {
            f.fVar51 = f32(f32((f.fVar51) - (f.param_11)))
            1146
        }
        1148 -> {
            if ((b((f32((f.param_11) - (f.fVar36))) < (0.5))) != 0) 1147 else 24
        }
        1149 -> {
            14
        }
        1150 -> {
            f.iVar1 = ((f.param_14) + (-(0x360)))
            1149
        }
        1151 -> {
            f.bVar2 = b((b(sBorrow4(f.param_14, 0x360))) != 0)
            1150
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep36(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        1152 -> {
            if ((b(((b((f.fVar29) < (f.param_13))) != 0) && ((b((f32((f.param_5) - (f.fVar36))) < (0.5))) != 0))) != 0) 1151 else 1148
        }
        1153 -> {
            if ((b(((b(((b((f.param_3) <= (f.param_5))) != 0) || ((b((f.param_4) <= (f.param_5))) != 0))) != 0) || ((b((0.5) <= (f.fVar41))) != 0))) != 0) 1144 else 1152
        }
        1154 -> {
            f.fVar54 = f32(((f.fVar49) / (3.0)))
            24
        }
        1155 -> {
            f.fVar49 = f32(f32((f.fVar49) - (f.param_16)))
            13
        }
        1156 -> {
            f.fVar49 = f32(((((((f.fVar36) * (3.0))) - (f.param_10))) - (f.param_7)))
            1155
        }
        1157 -> {
            12
        }
        1158 -> {
            f.fVar49 = f32(f32((f32((f.fVar51) - (f.param_7))) - (f.param_16)))
            1157
        }
        1159 -> {
            if ((b((0.5) <= (f.fVar55))) != 0) 1158 else 1156
        }
        1160 -> {
            f.fVar49 = f32(((((((f.fVar36) * (3.0))) - (f.param_7))) - (f.param_4)))
            1155
        }
        1161 -> {
            24
        }
        1162 -> {
            f.fVar54 = f32(((f.fVar49) * (0.5)))
            1161
        }
        1163 -> {
            f.fVar49 = f32(((f32((f32((f.fVar51) - (f.param_7))) - (f.param_4))) * (0.5)))
            12
        }
        1164 -> {
            if ((b((f.param_14) < (0x360))) != 0) 1163 else 1160
        }
        1165 -> {
            if ((b((f.param_13) <= (f.fVar56))) != 0) 1159 else 1164
        }
        1166 -> {
            24
        }
        1167 -> {
            f.fVar54 = f32(f.fVar49)
            1166
        }
        1168 -> {
            if ((b(((f.bVar4) != 0) || ((b((f.bVar2) != (f.bVar6))) != 0))) != 0) 1167 else 1166
        }
        1169 -> {
            f.fVar54 = f32(((f.fVar49) * (0.5)))
            1168
        }
        1170 -> {
            f.bVar6 = b((0) != 0)
            1169
        }
        1171 -> {
            f.bVar4 = b((b((f.fVar13) == (0.5))) != 0)
            1170
        }
        1172 -> {
            f.bVar2 = b((b((f.fVar13) < (0.5))) != 0)
            1171
        }
        1173 -> {
            if ((b(!((b((f.fVar13).isNaN())) != 0))) != 0) 1172 else 1169
        }
        1174 -> {
            f.bVar6 = b((1) != 0)
            1173
        }
        1175 -> {
            f.bVar4 = b((0) != 0)
            1174
        }
        1176 -> {
            f.bVar2 = b((0) != 0)
            1175
        }
        1177 -> {
            if ((b((f.param_14) < (0x360))) != 0) 1176 else 1169
        }
        1178 -> {
            f.bVar6 = b((0) != 0)
            1177
        }
        1179 -> {
            f.bVar4 = b((1) != 0)
            1178
        }
        1180 -> {
            f.bVar2 = b((0) != 0)
            1179
        }
        1181 -> {
            f.fVar49 = f32(((f32((f32((f.fVar51) - (f.param_7))) - (f.param_4))) * (0.5)))
            1180
        }
        1182 -> {
            f.fVar54 = f32(f.fVar49)
            1166
        }
        1183 -> {
            if ((b((0x35f) < (f.param_14))) != 0) 1182 else 1166
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep37(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        1184 -> {
            f.fVar54 = f32(((f.fVar49) * (0.5)))
            1183
        }
        1185 -> {
            f.fVar49 = f32(((f32((f32((f.fVar51) - (f.param_10))) - (f.param_7))) * (0.5)))
            1184
        }
        1186 -> {
            if ((b((f.fVar55) < (0.5))) != 0) 1185 else 1166
        }
        1187 -> {
            f.fVar54 = f32(f32((f.fVar36) - (f.param_7)))
            1186
        }
        1188 -> {
            if ((b((f.fVar56) < (f.param_13))) != 0) 1181 else 10
        }
        1189 -> {
            if ((b(((b((f.param_4) < (f.param_16))) != 0) || ((b((f.param_16) <= (1.0))) != 0))) != 0) 1188 else 11
        }
        1190 -> {
            f.fVar54 = f32(f.fVar49)
            24
        }
        1191 -> {
            if ((b((b((f.iVar1) < (0))) == (f.bVar2))) != 0) 1190 else 24
        }
        1192 -> {
            f.fVar54 = f32(((f.fVar49) * (0.5)))
            1191
        }
        1193 -> {
            f.fVar49 = f32(((f32((f32((f.fVar51) - (f.param_8))) - (f.param_5))) * (0.5)))
            1192
        }
        1194 -> {
            f.iVar1 = ((f.param_14) + (-(0x480)))
            14
        }
        1195 -> {
            f.bVar2 = b((b(sBorrow4(f.param_14, 0x480))) != 0)
            1194
        }
        1196 -> {
            if ((b(((b(((b(((b((f.param_4) <= (f.param_5))) != 0) || ((b((f.param_13) <= (f.fVar29))) != 0))) != 0) || ((b((f.param_7) <= (f.param_8))) != 0))) != 0) || ((b((0.5) <= (f.fVar41))) != 0))) != 0) 1189 else 1195
        }
        1197 -> {
            if ((b(((b(((b((f.param_3) <= (f.param_4))) != 0) || ((b((0.5) <= (f.fVar34))) != 0))) != 0) || ((b((0.5) <= (f.fVar37))) != 0))) != 0) 1153 else 1196
        }
        1198 -> {
            f.fVar54 = f32(f32((f.fVar36) - (f.param_6)))
            24
        }
        1199 -> {
            18
        }
        1200 -> {
            if ((b((0.5) < (f.fVar13))) != 0) 1199 else 24
        }
        1201 -> {
            f.fVar54 = f32(((f32((f32((f.fVar51) - (f.param_3))) - (f.param_2))) * (0.5)))
            1200
        }
        1202 -> {
            9
        }
        1203 -> {
            f.fVar51 = f32(f32((f.fVar51) - (f.param_6)))
            1202
        }
        1204 -> {
            if ((b((f.fVar36) <= (f.param_3))) != 0) 1203 else 1201
        }
        1205 -> {
            if ((b((f.fVar36) <= (f.param_2))) != 0) 1198 else 1204
        }
        1206 -> {
            f.fVar54 = f32(((f.fVar49) / (3.0)))
            24
        }
        1207 -> {
            if ((b((f.bVar2) == (f.bVar4))) != 0) 1206 else 24
        }
        1208 -> {
            f.fVar54 = f32(((((f.fVar49) / (3.0))) * (0.5)))
            1207
        }
        1209 -> {
            f.fVar49 = f32(((((((((f.fVar36) * (3.0))) - (f.param_6))) - (f.param_16))) - (f.param_2)))
            1208
        }
        1210 -> {
            f.bVar2 = b((b((((f.param_14) + (-(0x360)))) < (0))) != 0)
            1209
        }
        1211 -> {
            f.bVar4 = b((b(sBorrow4(f.param_14, 0x360))) != 0)
            1210
        }
        1212 -> {
            f.bVar2 = b((b(((b((f.param_16) < (f.param_3))) != 0) && ((b((((f.param_14) + (-(0x360)))) < (0))) != 0))) != 0)
            1208
        }
        1213 -> {
            f.bVar4 = b((b(((b((f.param_16) < (f.param_3))) != 0) && ((b(sBorrow4(f.param_14, 0x360))) != 0))) != 0)
            1212
        }
        1214 -> {
            f.fVar49 = f32(((((((((f.fVar36) * (3.0))) - (f.param_3))) - (f.param_2))) - (f.param_16)))
            1213
        }
        1215 -> {
            if ((b((f.fVar36) <= (f.param_3))) != 0) 1211 else 1214
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep38(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        1216 -> {
            20
        }
        1217 -> {
            f.iVar1 = ((f.param_14) + (-(0x360)))
            1216
        }
        1218 -> {
            f.bVar2 = b((b(sBorrow4(f.param_14, 0x360))) != 0)
            1217
        }
        1219 -> {
            f.fVar49 = f32(((f32((f32((f.fVar51) - (f.param_6))) - (f.param_16))) * (0.5)))
            1218
        }
        1220 -> {
            if ((b((f.fVar36) <= (f.param_2))) != 0) 1219 else 1215
        }
        1221 -> {
            if ((b(((b(((b((0.5) <= (f.fVar58))) != 0) || ((b((f.param_16) <= (1.0))) != 0))) != 0) || ((b((f.param_13) <= (f.fVar18))) != 0))) != 0) 1205 else 1220
        }
        1222 -> {
            f.fVar54 = f32(((f.fVar54) * (0.5)))
            24
        }
        1223 -> {
            if ((b((DAT_0012f058) < (f.fVar10))) != 0) 1222 else 24
        }
        1224 -> {
            f.fVar54 = f32(((f32((f32((f.fVar51) - (f.param_8))) - (f.param_5))) * (0.5)))
            1223
        }
        1225 -> {
            f.fVar54 = f32(((f32((f32((f.fVar51) - (f.param_8))) - (f.param_5))) * (0.5)))
            24
        }
        1226 -> {
            f.fVar54 = f32(((((((((((f.fVar36) * (3.0))) - (f.param_8))) - (f.param_5))) - (f.param_3))) / (3.0)))
            24
        }
        1227 -> {
            if ((b((f.param_5) <= (f.param_3))) != 0) 15 else 1226
        }
        1228 -> {
            if ((b((f.param_14) < (0x480))) != 0) 1224 else 1227
        }
        1229 -> {
            if ((b(((b(((b((0.5) <= (f32((f.param_5) - (f.fVar36))))) != 0) || ((b((f.param_13) <= (f.fVar29))) != 0))) != 0) || ((b(((b((f.param_6) <= (f.param_8))) != 0) || ((b((0.5) <= (f.fVar41))) != 0))) != 0))) != 0) 1221 else 1228
        }
        1230 -> {
            f.fVar54 = f32(f.fVar49)
            24
        }
        1231 -> {
            if ((b(((f.bVar4) != 0) || ((b((f.bVar2) != (f.bVar6))) != 0))) != 0) 1230 else 24
        }
        1232 -> {
            f.fVar54 = f32(((f.fVar49) * (0.5)))
            1231
        }
        1233 -> {
            f.bVar6 = b((0) != 0)
            1232
        }
        1234 -> {
            f.bVar4 = b((b((f.fVar13) == (0.5))) != 0)
            1233
        }
        1235 -> {
            f.bVar2 = b((b((f.fVar13) < (0.5))) != 0)
            1234
        }
        1236 -> {
            if ((b(!((b((f.fVar13).isNaN())) != 0))) != 0) 1235 else 1232
        }
        1237 -> {
            f.bVar6 = b((1) != 0)
            1236
        }
        1238 -> {
            f.bVar4 = b((0) != 0)
            1237
        }
        1239 -> {
            f.bVar2 = b((0) != 0)
            1238
        }
        1240 -> {
            if ((b((f.param_14) < (0x480))) != 0) 1239 else 1232
        }
        1241 -> {
            f.bVar6 = b((0) != 0)
            1240
        }
        1242 -> {
            f.bVar4 = b((1) != 0)
            1241
        }
        1243 -> {
            f.bVar2 = b((0) != 0)
            1242
        }
        1244 -> {
            f.fVar49 = f32(((f32((f32((f.fVar51) - (f.param_7))) - (f.param_4))) * (0.5)))
            1243
        }
        1245 -> {
            if ((b(((b(((b((f.param_6) <= (f.param_7))) != 0) || ((b(((b(((b((0.5) <= (f.fVar37))) != 0) || ((b((f.param_13) <= (f.fVar56))) != 0))) != 0) || ((b((f.param_8) <= (f.param_7))) != 0))) != 0))) != 0) || ((b((0.5) <= (f.fVar34))) != 0))) != 0) 1229 else 1244
        }
        1246 -> {
            f.fVar54 = f32(((f.fVar49) * (0.5)))
            24
        }
        1247 -> {
            f.fVar49 = f32(f32((f32((f.fVar51) - (f.param_6))) - (f.param_3)))
            16
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep39(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        1248 -> {
            if ((b(((b((f.param_6) <= (3.9))) != 0) || ((b(((b((f.fVar40) <= (0.0))) != 0) || ((b((0.0) <= (f.fVar52))) != 0))) != 0))) != 0) 1247 else 16
        }
        1249 -> {
            f.fVar54 = f32(f.fVar49)
            24
        }
        1250 -> {
            if ((b((0x47f) < (f.param_14))) != 0) 1249 else 24
        }
        1251 -> {
            f.fVar54 = f32(((f.fVar49) * (0.5)))
            1250
        }
        1252 -> {
            f.fVar49 = f32(((((((((((f.fVar36) * (3.0))) - (f.param_16))) - (f.param_6))) - (f.param_3))) / (3.0)))
            1251
        }
        1253 -> {
            if ((b(((b((f.param_3) <= (f.param_16))) != 0) || ((b((f.param_16) <= (1.0))) != 0))) != 0) 1248 else 1252
        }
        1254 -> {
            f.fVar54 = f32(((f.fVar49) * (0.5)))
            24
        }
        1255 -> {
            f.fVar49 = f32(f32((f32((f.fVar51) - (f.param_8))) - (f.param_5)))
            1254
        }
        1256 -> {
            f.fVar49 = f32(((f32((f32((f.fVar51) - (f.param_8))) - (f.param_5))) * (0.5)))
            1254
        }
        1257 -> {
            if ((b(((b((0x47f) < (f.param_14))) != 0) || ((b((f.fVar10) <= (0.3))) != 0))) != 0) 1255 else 1256
        }
        1258 -> {
            if ((b(((b((f.param_16) <= (f.param_5))) != 0) || ((b(((b(((b((f.param_13) <= (f.fVar29))) != 0) || ((b((f.param_3) <= (f.param_5))) != 0))) != 0) || ((b((0.5) <= (f.fVar41))) != 0))) != 0))) != 0) 1253 else 1257
        }
        1259 -> {
            f.fVar54 = f32(((f32((f32((f.fVar51) - (f.param_6))) - (f.param_3))) * (0.5)))
            24
        }
        1260 -> {
            19
        }
        1261 -> {
            f.fVar49 = f32(((((((f.fVar36) * (3.0))) - (f.param_6))) - (f.param_3)))
            1260
        }
        1262 -> {
            if ((b(((b((f.param_16) < (f.param_3))) != 0) && ((b((1.0) < (f.param_16))) != 0))) != 0) 1261 else 17
        }
        1263 -> {
            f.fVar54 = f32(((f.fVar54) * (0.5)))
            24
        }
        1264 -> {
            if ((b((0.5) <= (f32((f.param_6) - (f.param_8))))) != 0) 18 else 24
        }
        1265 -> {
            f.fVar54 = f32(((f32((f32((f.fVar51) - (f.param_8))) - (f.param_5))) * (0.5)))
            1264
        }
        1266 -> {
            15
        }
        1267 -> {
            if ((b((0x47f) < (f.param_14))) != 0) 1266 else 1265
        }
        1268 -> {
            f.fVar54 = f32(f.fVar49)
            24
        }
        1269 -> {
            if ((b((b((f.iVar1) < (0))) == (f.bVar2))) != 0) 1268 else 24
        }
        1270 -> {
            f.fVar54 = f32(((f.fVar49) * (0.5)))
            1269
        }
        1271 -> {
            f.iVar1 = ((f.param_14) + (-(0x480)))
            20
        }
        1272 -> {
            f.bVar2 = b((b(sBorrow4(f.param_14, 0x480))) != 0)
            1271
        }
        1273 -> {
            f.fVar49 = f32(((f32((f.fVar49) - (f.param_16))) / (3.0)))
            1272
        }
        1274 -> {
            f.fVar49 = f32(((((((f.fVar36) * (3.0))) - (f.param_8))) - (f.param_5)))
            19
        }
        1275 -> {
            if ((b(((b((f.param_5) <= (f.param_16))) != 0) || ((b((f.param_16) <= (1.0))) != 0))) != 0) 1267 else 1274
        }
        1276 -> {
            if ((b(((b((f.param_13) <= (f.fVar29))) != 0) || ((b(((b((f.param_4) <= (f.param_5))) != 0) || ((b((0.5) <= (f.fVar41))) != 0))) != 0))) != 0) 1262 else 1275
        }
        1277 -> {
            f.fVar54 = f32(((f.fVar54) * (0.6)))
            24
        }
        1278 -> {
            if ((b((f.param_14) < (0x360))) != 0) 1277 else 24
        }
        1279 -> {
            f.fVar54 = f32(((f32((f32((f.fVar51) - (f.param_10))) - (f.param_7))) * (0.5)))
            1278
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep40(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        1280 -> {
            f.fVar54 = f32(((((((((((f.fVar36) * (3.0))) - (f.param_6))) - (f.param_3))) - (f.param_16))) / (3.0)))
            24
        }
        1281 -> {
            17
        }
        1282 -> {
            if ((b(((b((f.param_3) <= (f.param_16))) != 0) || ((b((f.param_16) <= (0.0))) != 0))) != 0) 1281 else 1280
        }
        1283 -> {
            if ((b((f.fVar55) < (0.5))) != 0) 1279 else 1282
        }
        1284 -> {
            f.fVar54 = f32(((f.fVar49) * (0.5)))
            24
        }
        1285 -> {
            f.fVar54 = f32(((f.fVar49) * (0.75)))
            24
        }
        1286 -> {
            if ((b((0.6) <= (f.fVar13))) != 0) 1284 else 1285
        }
        1287 -> {
            f.fVar49 = f32(((f32((f32((f.fVar51) - (f.param_7))) - (f.param_4))) * (0.5)))
            1286
        }
        1288 -> {
            f.fVar54 = f32(((((f32((f32((f.fVar51) - (f.param_7))) - (f.param_4))) * (0.5))) * (0.5)))
            24
        }
        1289 -> {
            f.fVar54 = f32(((((((((((((f.fVar36) * (3.0))) - (f.param_7))) - (f.param_4))) - (f.param_16))) / (3.0))) * (0.5)))
            24
        }
        1290 -> {
            if ((b(((b((f.param_4) <= (f.param_16))) != 0) || ((b((f.param_16) <= (1.0))) != 0))) != 0) 21 else 1289
        }
        1291 -> {
            22
        }
        1292 -> {
            if ((b(((b((0x35f) < (f.param_14))) != 0) || ((b((f32((f.param_6) - (f.param_7))) <= (DAT_0012ef38))) != 0))) != 0) 1291 else 1290
        }
        1293 -> {
            if ((b((DAT_0012eef8) < (f32((f.param_6) - (f.param_7))))) != 0) 1287 else 1292
        }
        1294 -> {
            f.fVar54 = f32(((f32((f32((f.fVar51) - (f.param_7))) - (f.param_4))) * (0.5)))
            24
        }
        1295 -> {
            f.fVar54 = f32(((f32((f.fVar49) - (f.param_16))) / (3.0)))
            24
        }
        1296 -> {
            f.fVar49 = f32(((((((f.fVar36) * (3.0))) - (f.param_7))) - (f.param_4)))
            23
        }
        1297 -> {
            if ((b(((b((f.param_4) <= (f.param_16))) != 0) || ((b((f.param_16) <= (1.0))) != 0))) != 0) 1294 else 1296
        }
        1298 -> {
            if ((b((f.param_14) < (0x480))) != 0) 1293 else 22
        }
        1299 -> {
            if ((b(((b((f.param_13) <= (f.fVar56))) != 0) || ((b((0.5) <= (f.fVar37))) != 0))) != 0) 1283 else 1298
        }
        1300 -> {
            if ((b(((b((f.param_5) <= (f.param_4))) != 0) || ((b((f.param_6) <= (f.param_7))) != 0))) != 0) 1276 else 1299
        }
        1301 -> {
            if ((b(((b((0.5) <= (f.fVar34))) != 0) || ((b(((b((f.param_3) <= (f.param_4))) != 0) && ((b((f.param_6) <= (f.param_7))) != 0))) != 0))) != 0) 1258 else 1300
        }
        1302 -> {
            if ((b(((b((f.param_13) <= (f32((f.param_6) - (f.param_3))))) != 0) || ((b((0.5) <= (f.fVar52))) != 0))) != 0) 1245 else 1301
        }
        1303 -> {
            if ((b((0.5) <= (f.fVar40))) != 0) 1197 else 1302
        }
        1304 -> {
            f.fVar30 = f32(f.param_2)
            1303
        }
        1305 -> {
            f.fVar55 = f32(f32((f.param_10) - (f.fVar36)))
            1304
        }
        1306 -> {
            f.fVar51 = f32(f32((f.fVar36) + (f.fVar36)))
            1305
        }
        1307 -> {
            f.fVar29 = f32(f32((f.param_8) - (f.param_5)))
            1306
        }
        1308 -> {
            f.fVar41 = f32(f32((f.param_8) - (f.fVar36)))
            1307
        }
        1309 -> {
            f.fVar37 = f32(f32((f.param_4) - (f.fVar36)))
            1308
        }
        1310 -> {
            f.fVar56 = f32(f32((f.param_7) - (f.param_4)))
            1309
        }
        1311 -> {
            f.fVar34 = f32(f32((f.param_7) - (f.fVar36)))
            1310
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep41(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        1312 -> {
            f.fVar52 = f32(f32((f.param_3) - (f.fVar36)))
            1311
        }
        1313 -> {
            f.fVar40 = f32(f32((f.param_6) - (f.fVar36)))
            1312
        }
        1314 -> {
            24
        }
        1315 -> {
            if ((b(((b(((b((5.5) < (f.fVar36))) != 0) && ((b(((b((1.5) < (f32((f.fVar36) - (f.param_5))))) != 0) || ((b(((b((1.5) < (f.fVar49))) != 0) || ((b((1.5) < (f.fVar43))) != 0))) != 0))) != 0))) != 0) || ((run { run { f.fVar58 = f32(f32((f.param_16) - (f.fVar36))); f32(f32((f.param_16) - (f.fVar36))) }; b(((b((f.param_16) < (0.0))) != 0) && ((b((2.0) < (f.fVar58))) != 0)) }) != 0))) != 0) 1314 else 1313
        }
        1316 -> {
            f.fVar10 = f32(f32((f.param_3) - (f.param_5)))
            1315
        }
        1317 -> {
            f.fVar54 = f32(0.0)
            1316
        }
        1318 -> {
            f.fVar43 = f32(f32((f.fVar36) - (f.param_4)))
            1317
        }
        1319 -> {
            f.fVar49 = f32(f32((f.fVar36) - (f.param_3)))
            1318
        }
        1320 -> {
            f.fVar36 = f32(((f32((f.fVar49) + (f.param_31))) * (0.5)))
            1319
        }
        1321 -> {
            4
        }
        1322 -> {
            if ((b(((b(((b((f.dVar48) <= (4.1))) != 0) || ((b(((b(((b(((b(((b((4.5) <= (f.param_3))) != 0) && ((b((4.5) <= (f.param_4))) != 0))) != 0) && ((b((4.5) <= (f.param_5))) != 0))) != 0) || ((b((f.dVar31) <= (4.1))) != 0))) != 0) || ((b(((b((f.fVar28) <= (1.0))) != 0) && ((b(((b((f.fVar27) <= (1.0))) != 0) && ((b((f.fVar23) <= (1.0))) != 0))) != 0))) != 0))) != 0))) != 0) && ((run { run { f.fVar36 = f32(f.param_31); f32(f.param_31) }; b(((b((8.5) < (f.param_22))) != 0) && ((run { run { f.fVar36 = f32(f.param_31); f32(f.param_31) }; b(((b((2.0) < (f.fVar22))) != 0) && ((run { run { f.fVar36 = f32(f.param_31); f32(f.param_31) }; b((8.5) < (f.param_23)) }) != 0)) }) != 0)) }) != 0))) != 0) 1321 else 1319
        }
        1323 -> {
            if ((b(((b(((b((f.dVar48) <= (4.1))) != 0) || ((b((f.dVar31) <= (4.1))) != 0))) != 0) || ((b(((b((DAT_0012f050) <= (f.dVar46))) != 0) && ((b(((b((DAT_0012f050) <= (f.dVar53))) != 0) && ((b((DAT_0012f050) <= (f.dVar38))) != 0))) != 0))) != 0))) != 0) 1322 else 1319
        }
        1324 -> {
            if ((b((0.5) <= (f.fVar26))) != 0) 4 else 1323
        }
        1325 -> {
            f.fVar36 = f32(f.param_31)
            1319
        }
        1326 -> {
            if ((b((f.dVar31) < (DAT_0012f030))) != 0) 1325 else 1319
        }
        1327 -> {
            f.fVar36 = f32(f.fVar49)
            1319
        }
        1328 -> {
            if ((f.bVar2) != 0) 1327 else 1319
        }
        1329 -> {
            f.fVar36 = f32(f.param_31)
            1328
        }
        1330 -> {
            f.bVar2 = b((b((f.param_5) < (3.5))) != 0)
            1329
        }
        1331 -> {
            if ((b(((b((f.param_31) < (5.0))) != 0) && ((run { run { f.bVar2 = b((0) != 0); b((0) != 0) }; b(!((b((f.param_5).isNaN())) != 0)) }) != 0))) != 0) 1330 else 1329
        }
        1332 -> {
            f.bVar2 = b((1) != 0)
            1331
        }
        1333 -> {
            if ((b(((b((3.5) <= (f.param_3))) != 0) && ((b((3.5) <= (f.param_4))) != 0))) != 0) 1332 else 1319
        }
        1334 -> {
            if ((b(((b((f.dVar31) < (3.9))) != 0) || ((b((3.9) <= (f.dVar42))) != 0))) != 0) 1326 else 1333
        }
        1335 -> {
            if ((b(((b(((b((f.param_22) <= (7.0))) != 0) || ((b((54.0) <= (f.param_20))) != 0))) != 0) || ((b(((b((f.param_23) <= (7.0))) != 0) || ((b((f.fVar22) <= (DAT_0012f058))) != 0))) != 0))) != 0) 1324 else 1334
        }
        1336 -> {
            if ((b(((b((f.param_3) < (f.param_31))) != 0) && ((b(((b(((b((0x870) < (f.param_14))) != 0) && ((b((f.fVar49) < (f.param_31))) != 0))) != 0) && ((b((f.fVar26) < (DAT_0012ee78))) != 0))) != 0))) != 0) 1335 else 1319
        }
        1337 -> {
            f.fVar36 = f32(f.fVar49)
            1336
        }
        1338 -> {
            f.fVar36 = f32(3.2)
            1319
        }
        1339 -> {
            if ((b(!((f.bVar3) != 0))) != 0) 1338 else 1319
        }
        1340 -> {
            f.fVar36 = f32(f.fVar49)
            1339
        }
        1341 -> {
            f.bVar3 = b((b((f.param_30) < (48.0))) != 0)
            1340
        }
        1342 -> {
            if ((b(((b(((b(!((f.bVar4) != 0))) != 0) && ((b((f.bVar2) == (f.bVar6))) != 0))) != 0) && ((run { run { f.bVar3 = b((0) != 0); b((0) != 0) }; b(!((b((f.param_30).isNaN())) != 0)) }) != 0))) != 0) 1341 else 1340
        }
        1343 -> {
            f.bVar3 = b((0) != 0)
            1342
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep42(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        1344 -> {
            f.bVar6 = b((0) != 0)
            1343
        }
        1345 -> {
            f.bVar4 = b((b((f.param_22) == (9.0))) != 0)
            1344
        }
        1346 -> {
            f.bVar2 = b((b((f.param_22) < (9.0))) != 0)
            1345
        }
        1347 -> {
            if ((b(!((b((f.param_22).isNaN())) != 0))) != 0) 1346 else 1343
        }
        1348 -> {
            f.bVar6 = b((1) != 0)
            1347
        }
        1349 -> {
            f.bVar4 = b((0) != 0)
            1348
        }
        1350 -> {
            f.bVar2 = b((0) != 0)
            1349
        }
        1351 -> {
            if ((b((f.param_23) <= (9.0))) != 0) 1350 else 1343
        }
        1352 -> {
            f.bVar6 = b((0) != 0)
            1351
        }
        1353 -> {
            f.bVar4 = b((0) != 0)
            1352
        }
        1354 -> {
            f.bVar2 = b((0) != 0)
            1353
        }
        1355 -> {
            if ((b(((b(((b(((b((f.param_16) <= (2.5))) != 0) || ((b((f.fVar22) <= (2.0))) != 0))) != 0) || ((run { run { f.fVar36 = f32(f.fVar49); f32(f.fVar49) }; b(((b((f.param_22) <= (9.0))) != 0) && ((b((f.param_23) <= (9.0))) != 0)) }) != 0))) != 0) && ((b(((b(((b(((b((f.dVar48) <= (DAT_0012f070))) != 0) || ((b((3.0) <= (f.param_16))) != 0))) != 0) || ((b((48.0) <= (f.param_20))) != 0))) != 0) || ((b(((b((f.param_22) <= (10.0))) != 0) || ((run { run { f.fVar36 = f32(f.fVar49); f32(f.fVar49) }; b((f.param_23) <= (10.0)) }) != 0))) != 0))) != 0))) != 0) 1354 else 1319
        }
        1356 -> {
            if ((b(((b((f.param_20) <= (42.0))) != 0) || ((b((2.8) <= (f.dVar42))) != 0))) != 0) 1337 else 1355
        }
        1357 -> {
            f.fVar36 = f32(3.2)
            1319
        }
        1358 -> {
            f.fVar36 = f32(3.0)
            1319
        }
        1359 -> {
            if ((b(!((f.bVar2) != 0))) != 0) 1358 else 1319
        }
        1360 -> {
            f.fVar36 = f32(3.2)
            1359
        }
        1361 -> {
            f.bVar2 = b((b((f.dVar48) < (DAT_0012f068))) != 0)
            1360
        }
        1362 -> {
            if ((b(((b((3.9) <= (f.dVar32))) != 0) && ((run { run { f.bVar2 = b((0) != 0); b((0) != 0) }; b(((b(!((b((f.dVar48).isNaN())) != 0))) != 0) && ((b(!((b((DAT_0012f068).isNaN())) != 0))) != 0)) }) != 0))) != 0) 1361 else 1360
        }
        1363 -> {
            f.bVar2 = b((1) != 0)
            1362
        }
        1364 -> {
            f.fVar36 = f32(2.7)
            1319
        }
        1365 -> {
            if ((b(((b(((b(((b((f.dVar48) <= (DAT_0012f070))) != 0) || ((b((DAT_0012f038) <= (f.dVar48))) != 0))) != 0) || ((b((f.param_22) <= (9.0))) != 0))) != 0) || ((b(((b((f.fVar22) <= (2.0))) != 0) || ((b((f.param_23) <= (9.0))) != 0))) != 0))) != 0) 1363 else 1364
        }
        1366 -> {
            f.fVar36 = f32(2.8)
            1319
        }
        1367 -> {
            if ((b((f.param_20) <= (42.0))) != 0) 1366 else 1319
        }
        1368 -> {
            f.fVar36 = f32(3.0)
            1367
        }
        1369 -> {
            if ((b(((b((DAT_0012f070) <= (f.dVar48))) != 0) || ((b(((b(((b((f.dVar48) <= (2.4))) != 0) || ((b((f.dVar32) <= (3.9))) != 0))) != 0) && ((b(((b((f.dVar50) <= (DAT_0012ee80))) != 0) || ((b((f.param_23) <= (7.0))) != 0))) != 0))) != 0))) != 0) 1365 else 1368
        }
        1370 -> {
            if ((b((72.0) < (f.param_20))) != 0) 1357 else 1369
        }
        1371 -> {
            if ((b(((b(((b((f.param_20) <= (42.0))) != 0) || ((b((0x23f) < (f.param_14))) != 0))) != 0) || ((b((9.5) <= (f.param_19))) != 0))) != 0) 1370 else 1319
        }
        1372 -> {
            if ((b(((b(((b((2.9) <= (f.dVar53))) != 0) || ((b((f.fVar49) < (3.0))) != 0))) != 0) || ((b(((b(((b((DAT_0012f068) <= (f.dVar46))) != 0) && ((b((DAT_0012f068) <= (f.dVar38))) != 0))) != 0) || ((b(((run { run { f.dVar50 = f.fVar22; f.fVar22 }; b(((b((DAT_0012f038) <= (f.dVar48))) != 0) && ((b(((b((3.3) <= (f.dVar48))) != 0) || ((b((f.dVar50) <= (DAT_0012ee80))) != 0))) != 0)) }) != 0) || ((b(((b((f.dVar50) <= (0.85))) != 0) || ((b((f.param_23) <= (6.5))) != 0))) != 0))) != 0))) != 0))) != 0) 1356 else 1371
        }
        1373 -> {
            if ((b(((b(((b(((b(((b((f.fVar49) <= (3.5))) != 0) || ((b(((b(((b((2.9) <= (f.dVar46))) != 0) && ((b((2.9) <= (f.dVar53))) != 0))) != 0) && ((b((2.9) <= (f.dVar38))) != 0))) != 0))) != 0) || ((b(((b(((b((f.param_19) <= (10.0))) != 0) || ((b((45.0) <= (f.param_20))) != 0))) != 0) || ((b((f.param_22) <= (7.0))) != 0))) != 0))) != 0) || ((b((f.param_23) <= (7.0))) != 0))) != 0) || ((b(((b(((b((f.fVar12) <= (DAT_0012f058))) != 0) && ((b((kotlin.math.abs(f32((f.param_5) - (f.param_3)))) <= (DAT_0012f058))) != 0))) != 0) && ((b((f.fVar25) <= (DAT_0012f058))) != 0))) != 0))) != 0) 1372 else 1319
        }
        1374 -> {
            7
        }
        1375 -> {
            f.dVar42 = ((f.dVar31) + (3.5))
            1374
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep43(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        1376 -> {
            4
        }
        1377 -> {
            if ((b((f.dVar50) < (DAT_0012ef60))) != 0) 1376 else 1375
        }
        1378 -> {
            if ((b(((b(((b(((b(((b(((b((2.4) <= (f.dVar46))) != 0) && ((b((2.4) <= (f.dVar53))) != 0))) != 0) && ((b((2.4) <= (f.dVar38))) != 0))) != 0) && ((b((f.dVar48) <= (DAT_0012f050))) != 0))) != 0) || ((b(((b((f.param_20) <= (54.0))) != 0) || ((run { run { f.fVar36 = f32(f.fVar49); f32(f.fVar49) }; b((7.0) <= (f.param_23)) }) != 0))) != 0))) != 0) && ((b(((b(((b(((b(((b((f.dVar46) <= (3.4))) != 0) && ((b(((b((f.dVar53) <= (3.4))) != 0) && ((b((f.dVar38) <= (3.4))) != 0))) != 0))) != 0) || ((b(((b((f.param_20) <= (84.0))) != 0) || ((run { run { f.fVar36 = f32(f.fVar49); f32(f.fVar49) }; b((4.5) <= (f.fVar49)) }) != 0))) != 0))) != 0) && ((run { run { f.fVar36 = f32(3.5); f32(3.5) }; b((3.5) < (f.param_31)) }) != 0))) != 0) && ((b((f.dVar31) <= (DAT_0012f078))) != 0))) != 0))) != 0) 1377 else 1319
        }
        1379 -> {
            6
        }
        1380 -> {
            if ((b(((b(((b(((b(((b((3.9) <= (f.dVar48))) != 0) || ((b(((b((f.dVar48) <= (DAT_0012f030))) != 0) || ((run { run { f.fVar36 = f32(f.param_16); f32(f.param_16) }; b((6.5) <= (f.param_23)) }) != 0))) != 0))) != 0) && ((b(((b((0.5) <= (f.fVar18))) != 0) || ((b(((b((f.param_20) <= (45.0))) != 0) || ((run { run { f.fVar36 = f32(f.fVar49); f32(f.fVar49) }; b((DAT_0012f060) <= (f.dVar42)) }) != 0))) != 0))) != 0))) != 0) && ((b(((b((f.param_16) <= (3.5))) != 0) || ((b(((b((f.param_20) <= (48.0))) != 0) || ((run { run { f.fVar36 = f32(f.fVar49); f32(f.fVar49) }; b((4.3) <= (f.dVar42)) }) != 0))) != 0))) != 0))) != 0) && ((b(((b(((b(((b((3.9) <= (f.dVar38))) != 0) || ((b(((b(((b(((b((3.9) <= (f.dVar53))) != 0) || ((b((3.9) <= (f.dVar46))) != 0))) != 0) || ((b((DAT_0012f040) <= (f.dVar59))) != 0))) != 0) || ((b(((b((f.param_20) <= (60.0))) != 0) || ((run { run { f.fVar36 = f32(f.fVar49); f32(f.fVar49) }; b((DAT_0012f058) <= (f32((f.fVar49) - (f.param_16)))) }) != 0))) != 0))) != 0))) != 0) && ((b(((b((3.9) <= (f.dVar38))) != 0) || ((b(((b(((b(((b((3.9) <= (f.dVar53))) != 0) || ((b((3.9) <= (f.dVar46))) != 0))) != 0) || ((b(((b((f.param_20) <= (60.0))) != 0) || ((b(((b(((b((1.2) <= (f.dVar50))) != 0) || ((b((3.5) < (f.fVar49))) != 0))) != 0) || ((b((11.0) <= (f.param_19))) != 0))) != 0))) != 0))) != 0) || ((run { run { f.fVar36 = f32(f.fVar49); f32(f.fVar49) }; b((DAT_0012f058) <= (f32((f.fVar49) - (f.param_16)))) }) != 0))) != 0))) != 0))) != 0) && ((b(((run { run { f.fVar36 = f32(3.2); f32(3.2) }; b(((b((4.3) <= (f.dVar42))) != 0) && ((b((3.5) < (f.param_16))) != 0)) }) != 0) && ((b(((b((48.0) < (f.param_20))) != 0) && ((run { run { f.dVar59 = DAT_0012f030; DAT_0012f030 }; run { f.fVar36 = f32(f.fVar49); f32(f.fVar49) }; b((0.6) <= (f.dVar50)) }) != 0))) != 0))) != 0))) != 0))) != 0) 1379 else 1319
        }
        1381 -> {
            f.fVar36 = f32(3.5)
            1319
        }
        1382 -> {
            if ((f.bVar2) != 0) 1381 else 1319
        }
        1383 -> {
            f.fVar36 = f32(f.fVar49)
            1382
        }
        1384 -> {
            f.bVar2 = b((b((f.dVar48) < (DAT_0012f030))) != 0)
            1383
        }
        1385 -> {
            if ((b(((b((DAT_0012f010) < (f.dVar50))) != 0) && ((run { run { f.bVar2 = b((0) != 0); b((0) != 0) }; b(((b(!((b((f.dVar48).isNaN())) != 0))) != 0) && ((b(!((b((DAT_0012f030).isNaN())) != 0))) != 0)) }) != 0))) != 0) 1384 else 1383
        }
        1386 -> {
            f.bVar2 = b((0) != 0)
            1385
        }
        1387 -> {
            if ((b(((b((0.35) <= (f.dVar59))) != 0) || ((b(((b((2.8) < (f.dVar48))) != 0) && ((b((1.5) < (f.fVar22))) != 0))) != 0))) != 0) 1380 else 1386
        }
        1388 -> {
            if ((b(((b(((b((0.25) < (f.fVar18))) != 0) && ((b((f.dVar59) <= (0.35))) != 0))) != 0) || ((b(((b((f.param_16) < (3.5))) != 0) && ((b((f.param_19) < (10.0))) != 0))) != 0))) != 0) 1378 else 1387
        }
        1389 -> {
            f.dVar59 = f.fVar18
            1388
        }
        1390 -> {
            if ((b(((b(((b(((b((f.dVar42) <= (3.4))) != 0) || ((b(((b(((b(((b((f.fVar23) <= (0.6))) != 0) && ((b((f.fVar24) <= (0.6))) != 0))) != 0) || ((b(((b((3.3) <= (f.dVar46))) != 0) && ((b(((b((3.3) <= (f.dVar53))) != 0) && ((b((3.3) <= (f.dVar38))) != 0))) != 0))) != 0))) != 0) && ((b(((b((DAT_0012f060) <= (f.dVar46))) != 0) || ((b(((b((DAT_0012f060) <= (f.dVar53))) != 0) || ((b((DAT_0012f060) <= (f.dVar38))) != 0))) != 0))) != 0))) != 0))) != 0) || ((b(((b((DAT_0012f048) <= (f.dVar48))) != 0) || ((run { run { f.dVar50 = f.fVar22; f.fVar22 }; b(((b((f.dVar50) <= (DAT_0012f010))) != 0) && ((b((39.0) <= (f.param_20))) != 0)) }) != 0))) != 0))) != 0) || ((b(((b((f.param_22) < (6.0))) != 0) && ((b((f.param_23) < (6.0))) != 0))) != 0))) != 0) 1373 else 1389
        }
        1391 -> {
            f.fVar36 = f32(2.8)
            1319
        }
        1392 -> {
            5
        }
        1393 -> {
            if ((b((f.param_19) < (10.0))) != 0) 1392 else 1391
        }
        1394 -> {
            6
        }
        1395 -> {
            f.dVar59 = 2.5
            1394
        }
        1396 -> {
            if ((b(((b((10.0) <= (f.param_19))) != 0) || ((run { run { f.fVar36 = f32(f.fVar49); f32(f.fVar49) }; b((3.5) < (f.fVar49)) }) != 0))) != 0) 1395 else 1319
        }
        1397 -> {
            if ((b(((b((f.param_20) <= (38.0))) != 0) || ((b((48.0) <= (f.param_20))) != 0))) != 0) 1393 else 1396
        }
        1398 -> {
            f.fVar36 = f32(f.fVar49)
            1319
        }
        1399 -> {
            if ((b(((f.bVar4) != 0) || ((b((f.bVar2) != (f.bVar6))) != 0))) != 0) 1398 else 1319
        }
        1400 -> {
            f.fVar36 = f32(3.2)
            1399
        }
        1401 -> {
            f.bVar6 = b((0) != 0)
            1400
        }
        1402 -> {
            f.bVar4 = b((b((f.param_20) == (42.0))) != 0)
            1401
        }
        1403 -> {
            f.bVar2 = b((b((f.param_20) < (42.0))) != 0)
            1402
        }
        1404 -> {
            if ((b(!((b((f.param_20).isNaN())) != 0))) != 0) 1403 else 1400
        }
        1405 -> {
            f.bVar6 = b((1) != 0)
            1404
        }
        1406 -> {
            f.bVar4 = b((0) != 0)
            1405
        }
        1407 -> {
            f.bVar2 = b((0) != 0)
            1406
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep44(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        1408 -> {
            if ((b((f.fVar49) < (3.0))) != 0) 1407 else 1400
        }
        1409 -> {
            f.bVar6 = b((0) != 0)
            1408
        }
        1410 -> {
            f.bVar4 = b((1) != 0)
            1409
        }
        1411 -> {
            f.bVar2 = b((0) != 0)
            1410
        }
        1412 -> {
            f.fVar36 = f32(f32(((f.dVar42) * (0.5))))
            1319
        }
        1413 -> {
            f.dVar42 = ((f.dVar42) + (f.dVar59))
            7
        }
        1414 -> {
            f.dVar59 = 2.8
            6
        }
        1415 -> {
            if ((b((f.fVar49) < (3.5))) != 0) 1411 else 5
        }
        1416 -> {
            if ((b(((b((f.dVar48) <= (DAT_0012ee90))) != 0) || ((b((10.0) <= (f.param_19))) != 0))) != 0) 1397 else 1415
        }
        1417 -> {
            if ((b(((b(((b((2.4) <= (f.dVar48))) != 0) || ((b(((b(((b((72.0) <= (f.param_20))) != 0) || ((b((f.param_22) <= (7.0))) != 0))) != 0) || ((b((f.fVar22) <= (DAT_0012ef60))) != 0))) != 0))) != 0) || ((b(((b((f.param_23) <= (7.0))) != 0) || ((b((f.fVar49) <= (2.5))) != 0))) != 0))) != 0) 1390 else 1416
        }
        1418 -> {
            f.fVar36 = f32(3.5)
            1319
        }
        1419 -> {
            if ((b(((f.bVar6) != 0) || ((b((f.bVar4) != (f.bVar3))) != 0))) != 0) 1418 else 1319
        }
        1420 -> {
            f.fVar36 = f32(f.param_16)
            1419
        }
        1421 -> {
            f.bVar3 = b((0) != 0)
            1420
        }
        1422 -> {
            f.bVar6 = b((b((f.param_5) == (3.5))) != 0)
            1421
        }
        1423 -> {
            f.bVar4 = b((b((f.param_5) < (3.5))) != 0)
            1422
        }
        1424 -> {
            if ((b(!((b((f.param_5).isNaN())) != 0))) != 0) 1423 else 1420
        }
        1425 -> {
            f.bVar3 = b((1) != 0)
            1424
        }
        1426 -> {
            f.bVar6 = b((0) != 0)
            1425
        }
        1427 -> {
            f.bVar4 = b((0) != 0)
            1426
        }
        1428 -> {
            if ((b(((b(!((f.bVar5) != 0))) != 0) && ((b((f.bVar2) == (f.bVar7))) != 0))) != 0) 1427 else 1420
        }
        1429 -> {
            f.bVar3 = b((0) != 0)
            1428
        }
        1430 -> {
            f.bVar6 = b((1) != 0)
            1429
        }
        1431 -> {
            f.bVar4 = b((0) != 0)
            1430
        }
        1432 -> {
            f.bVar7 = b((0) != 0)
            1431
        }
        1433 -> {
            f.bVar5 = b((b((f.param_4) == (3.5))) != 0)
            1432
        }
        1434 -> {
            f.bVar2 = b((b((f.param_4) < (3.5))) != 0)
            1433
        }
        1435 -> {
            if ((b(!((b((f.param_4).isNaN())) != 0))) != 0) 1434 else 1431
        }
        1436 -> {
            f.bVar7 = b((1) != 0)
            1435
        }
        1437 -> {
            f.bVar5 = b((0) != 0)
            1436
        }
        1438 -> {
            f.bVar2 = b((0) != 0)
            1437
        }
        1439 -> {
            if ((b(((b(!((f.bVar6) != 0))) != 0) && ((b((f.bVar4) == (f.bVar3))) != 0))) != 0) 1438 else 1431
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep45(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        1440 -> {
            f.bVar7 = b((0) != 0)
            1439
        }
        1441 -> {
            f.bVar5 = b((1) != 0)
            1440
        }
        1442 -> {
            f.bVar2 = b((0) != 0)
            1441
        }
        1443 -> {
            f.bVar3 = b((0) != 0)
            1442
        }
        1444 -> {
            f.bVar6 = b((b((f.param_3) == (3.5))) != 0)
            1443
        }
        1445 -> {
            f.bVar4 = b((b((f.param_3) < (3.5))) != 0)
            1444
        }
        1446 -> {
            if ((b(!((b((f.param_3).isNaN())) != 0))) != 0) 1445 else 1442
        }
        1447 -> {
            f.bVar3 = b((1) != 0)
            1446
        }
        1448 -> {
            f.bVar6 = b((0) != 0)
            1447
        }
        1449 -> {
            f.bVar4 = b((0) != 0)
            1448
        }
        1450 -> {
            if ((f.bVar2) != 0) 1449 else 1442
        }
        1451 -> {
            f.bVar3 = b((0) != 0)
            1450
        }
        1452 -> {
            f.bVar6 = b((1) != 0)
            1451
        }
        1453 -> {
            f.bVar4 = b((0) != 0)
            1452
        }
        1454 -> {
            f.bVar2 = b((b((f.param_16) < (4.5))) != 0)
            1453
        }
        1455 -> {
            if ((b(((b((3.5) < (f.param_16))) != 0) && ((run { run { f.bVar2 = b((0) != 0); b((0) != 0) }; b(!((b((f.param_16).isNaN())) != 0)) }) != 0))) != 0) 1454 else 1453
        }
        1456 -> {
            f.bVar2 = b((0) != 0)
            1455
        }
        1457 -> {
            if ((b(((b((4.0) <= (f.param_16))) != 0) || ((run { run { f.fVar36 = f32(f.param_16); f32(f.param_16) }; b((f.param_16) <= (3.5)) }) != 0))) != 0) 1456 else 1319
        }
        1458 -> {
            f.fVar36 = f32(4.2)
            1319
        }
        1459 -> {
            if ((b(((b(((b(((b((f.param_5) <= (3.5))) != 0) || ((b((f.param_4) <= (3.5))) != 0))) != 0) || ((b((f.param_3) <= (3.5))) != 0))) != 0) || ((b((0.25) <= (f.fVar18))) != 0))) != 0) 1457 else 1458
        }
        1460 -> {
            if ((b(((b(((b(((b(((b(((b((f.dVar46) <= (2.9))) != 0) || ((b((f.dVar53) <= (2.9))) != 0))) != 0) || ((b((f.dVar38) <= (2.9))) != 0))) != 0) || ((b((7.5) <= (f.param_22))) != 0))) != 0) && ((b(((b(((b((f.dVar46) <= (3.3))) != 0) || ((b((f.dVar53) <= (3.3))) != 0))) != 0) || ((b((f.dVar38) <= (3.3))) != 0))) != 0))) != 0) || ((b(((b((f.param_20) <= (42.0))) != 0) || ((b((3.9) <= (f.dVar42))) != 0))) != 0))) != 0) 1417 else 1459
        }
        1461 -> {
            f.dVar42 = f.fVar49
            1460
        }
        1462 -> {
            f.fVar36 = f32(4.2)
            1319
        }
        1463 -> {
            if ((b((0.6) <= (f.fVar22))) != 0) 1462 else 1319
        }
        1464 -> {
            f.fVar36 = f32(4.7)
            1463
        }
        1465 -> {
            if ((b(((b(((b(((b(((b((DAT_0012f048) <= (f.dVar42))) != 0) || ((run { run { f.fVar36 = f32(f.fVar49); f32(f.fVar49) }; b((f.fVar22) <= (2.0)) }) != 0))) != 0) && ((b(((b((DAT_0012f048) <= (f.dVar42))) != 0) || ((b(((b(((b((f.fVar22) <= (0.85))) != 0) || ((b((10.0) <= (f.param_19))) != 0))) != 0) || ((run { run { f.fVar36 = f32(f.fVar49); f32(f.fVar49) }; b((f.param_23) <= (6.5)) }) != 0))) != 0))) != 0))) != 0) && ((b(((b(((b((54.0) <= (f.param_20))) != 0) || ((b((5.0) <= (f.param_16))) != 0))) != 0) || ((run { run { f.fVar36 = f32(f.param_16); f32(f.param_16) }; b((f.dVar42) <= (3.9)) }) != 0))) != 0))) != 0) && ((b(((b(((b((0x23f) < (f.param_14))) != 0) || ((b((f.param_22) <= (8.0))) != 0))) != 0) || ((run { run { f.fVar36 = f32(f.fVar49); f32(f.fVar49) }; b((f.param_23) <= (8.0)) }) != 0))) != 0))) != 0) 1464 else 1319
        }
        1466 -> {
            f.dVar42 = f.param_16
            1465
        }
        1467 -> {
            if ((b(((b(((b((f.dVar46) <= (DAT_0012f060))) != 0) || ((b((f.dVar53) <= (DAT_0012f060))) != 0))) != 0) || ((b(((b((f.dVar38) <= (DAT_0012f060))) != 0) || ((b(((b(((b((f.param_20) <= (54.0))) != 0) && ((b(((b((f.param_16) <= (DAT_0012f060))) != 0) || ((b((f.param_20) <= (42.0))) != 0))) != 0))) != 0) || ((b((4.0) <= (f.fVar49))) != 0))) != 0))) != 0))) != 0) 1461 else 1466
        }
        1468 -> {
            f.fVar28 = f32(kotlin.math.abs(f32((f.param_3) - (f.param_4))))
            1467
        }
        1469 -> {
            f.dVar32 = f.param_18
            1468
        }
        1470 -> {
            f.fVar27 = f32(kotlin.math.abs(f32((f.param_3) - (f.param_5))))
            1469
        }
        1471 -> {
            f.dVar31 = f.param_31
            1470
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep46(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        1472 -> {
            f.fVar26 = f32(f32((f.param_31) - (f.param_16)))
            1471
        }
        1473 -> {
            f.fVar25 = f32(kotlin.math.abs(f32((f.param_5) - (f.param_4))))
            1472
        }
        1474 -> {
            f.fVar24 = f32(f32((f.param_4) - (f.param_3)))
            1473
        }
        1475 -> {
            f.fVar23 = f32(kotlin.math.abs(f32((f.param_4) - (f.param_5))))
            1474
        }
        1476 -> {
            f.fVar49 = f32(2.7)
            1475
        }
        1477 -> {
            if ((b((DAT_0012f038) <= (f.fVar49))) != 0) 1476 else 1475
        }
        1478 -> {
            f.fVar49 = f32(((f32((f.param_12) + (f.param_16))) * (0.5)))
            1477
        }
        1479 -> {
            if ((b((15.0) < (f.param_21))) != 0) 1478 else 1475
        }
        1480 -> {
            f.fVar49 = f32(3.0)
            1475
        }
        1481 -> {
            if ((b(((b((f.param_12) <= (3.5))) != 0) || ((b((f.param_12) <= (f.param_16))) != 0))) != 0) 1479 else 1480
        }
        1482 -> {
            if ((b(((b((f.dVar48) < (DAT_0012f030))) != 0) && ((b(((b(((b(((b((1.5) < (f.fVar17))) != 0) || ((b((1.5) < (f.fVar15))) != 0))) != 0) || ((b((1.5) < (f.fVar16))) != 0))) != 0) && ((b(((b((f.param_4) < (f.param_3))) != 0) || ((b(((b((f.param_5) < (f.param_4))) != 0) && ((b((8.0) < (f.param_22))) != 0))) != 0))) != 0))) != 0))) != 0) 1481 else 1475
        }
        1483 -> {
            f.fVar49 = f32(f.param_12)
            1475
        }
        1484 -> {
            if ((b(((f.bVar5) != 0) || ((b((f.bVar3) != (f.bVar7))) != 0))) != 0) 1483 else 1475
        }
        1485 -> {
            f.bVar7 = b((0) != 0)
            1484
        }
        1486 -> {
            f.bVar5 = b((b((f.param_3) == (6.0))) != 0)
            1485
        }
        1487 -> {
            f.bVar3 = b((b((f.param_3) < (6.0))) != 0)
            1486
        }
        1488 -> {
            if ((b(!((b((f.param_3).isNaN())) != 0))) != 0) 1487 else 1484
        }
        1489 -> {
            f.bVar7 = b((1) != 0)
            1488
        }
        1490 -> {
            f.bVar5 = b((0) != 0)
            1489
        }
        1491 -> {
            f.bVar3 = b((0) != 0)
            1490
        }
        1492 -> {
            if ((b(((b(!((f.bVar4) != 0))) != 0) && ((b((f.bVar2) == (f.bVar6))) != 0))) != 0) 1491 else 1484
        }
        1493 -> {
            f.bVar7 = b((0) != 0)
            1492
        }
        1494 -> {
            f.bVar5 = b((1) != 0)
            1493
        }
        1495 -> {
            f.bVar3 = b((0) != 0)
            1494
        }
        1496 -> {
            f.bVar6 = b((0) != 0)
            1495
        }
        1497 -> {
            f.bVar4 = b((b((f.param_4) == (6.0))) != 0)
            1496
        }
        1498 -> {
            f.bVar2 = b((b((f.param_4) < (6.0))) != 0)
            1497
        }
        1499 -> {
            if ((b(!((b((f.param_4).isNaN())) != 0))) != 0) 1498 else 1495
        }
        1500 -> {
            f.bVar6 = b((1) != 0)
            1499
        }
        1501 -> {
            f.bVar4 = b((0) != 0)
            1500
        }
        1502 -> {
            f.bVar2 = b((0) != 0)
            1501
        }
        1503 -> {
            if ((b((6.0) < (f.param_5))) != 0) 1502 else 1495
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep47(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        1504 -> {
            f.bVar6 = b((0) != 0)
            1503
        }
        1505 -> {
            f.bVar4 = b((1) != 0)
            1504
        }
        1506 -> {
            f.bVar2 = b((0) != 0)
            1505
        }
        1507 -> {
            f.fVar49 = f32(f.fVar23)
            1475
        }
        1508 -> {
            if ((b(!((f.bVar3) != 0))) != 0) 1507 else 1475
        }
        1509 -> {
            f.fVar49 = f32(2.7)
            1508
        }
        1510 -> {
            f.bVar3 = b((b((f.param_16) < (DAT_0012f038))) != 0)
            1509
        }
        1511 -> {
            if ((b(((b(((b(!((f.bVar4) != 0))) != 0) && ((b((f.bVar2) == (f.bVar6))) != 0))) != 0) && ((run { run { f.bVar3 = b((0) != 0); b((0) != 0) }; b(((b(!((b((f.param_16).isNaN())) != 0))) != 0) && ((b(!((b((DAT_0012f038).isNaN())) != 0))) != 0)) }) != 0))) != 0) 1510 else 1509
        }
        1512 -> {
            f.bVar3 = b((0) != 0)
            1511
        }
        1513 -> {
            f.bVar6 = b((0) != 0)
            1512
        }
        1514 -> {
            f.bVar4 = b((b((f.param_21) == (15.0))) != 0)
            1513
        }
        1515 -> {
            f.bVar2 = b((b((f.param_21) < (15.0))) != 0)
            1514
        }
        1516 -> {
            if ((b(!((b((f.param_21).isNaN())) != 0))) != 0) 1515 else 1512
        }
        1517 -> {
            f.bVar6 = b((1) != 0)
            1516
        }
        1518 -> {
            f.bVar4 = b((0) != 0)
            1517
        }
        1519 -> {
            f.bVar2 = b((0) != 0)
            1518
        }
        1520 -> {
            if ((b((f32((f.param_24) + (f.param_25))) < (0.0))) != 0) 1519 else 1512
        }
        1521 -> {
            f.bVar6 = b((0) != 0)
            1520
        }
        1522 -> {
            f.bVar4 = b((1) != 0)
            1521
        }
        1523 -> {
            f.bVar2 = b((0) != 0)
            1522
        }
        1524 -> {
            3
        }
        1525 -> {
            if ((b(((b((f.param_26) < (1))) != 0) && ((b(((b(((b((60.0) < (f.param_20))) != 0) && ((b((f.param_16) < (f.fVar23))) != 0))) != 0) && ((b((3.0) < (f.fVar23))) != 0))) != 0))) != 0) 1524 else 1523
        }
        1526 -> {
            if ((b(((b((f.fVar39) <= (0.5))) != 0) || ((b((f32((f.param_5) - (f.param_3))) <= (0.5))) != 0))) != 0) 1525 else 1475
        }
        1527 -> {
            if ((b((kotlin.math.abs(f32((f.fVar12) - (f.fVar39)))) <= (0.5))) != 0) 1506 else 1526
        }
        1528 -> {
            f.fVar49 = f32(f.fVar23)
            1475
        }
        1529 -> {
            if ((b(((f.bVar4) != 0) || ((b((f.bVar2) != (f.bVar6))) != 0))) != 0) 1528 else 1475
        }
        1530 -> {
            f.fVar49 = f32(2.8)
            1529
        }
        1531 -> {
            f.bVar6 = b((0) != 0)
            1530
        }
        1532 -> {
            f.bVar4 = b((b((f.dVar46) == (2.8))) != 0)
            1531
        }
        1533 -> {
            f.bVar2 = b((b((f.dVar46) < (2.8))) != 0)
            1532
        }
        1534 -> {
            if ((b(!((b((f.dVar46).isNaN())) != 0))) != 0) 1533 else 1530
        }
        1535 -> {
            f.bVar6 = b((1) != 0)
            1534
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep48(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        1536 -> {
            f.bVar4 = b((0) != 0)
            1535
        }
        1537 -> {
            f.bVar2 = b((0) != 0)
            1536
        }
        1538 -> {
            if ((b(((b(!((f.bVar5) != 0))) != 0) && ((b((f.bVar3) == (f.bVar7))) != 0))) != 0) 1537 else 1530
        }
        1539 -> {
            f.bVar6 = b((0) != 0)
            1538
        }
        1540 -> {
            f.bVar4 = b((1) != 0)
            1539
        }
        1541 -> {
            f.bVar2 = b((0) != 0)
            1540
        }
        1542 -> {
            f.bVar7 = b((0) != 0)
            1541
        }
        1543 -> {
            f.bVar5 = b((b((f.dVar53) == (2.8))) != 0)
            1542
        }
        1544 -> {
            f.bVar3 = b((b((f.dVar53) < (2.8))) != 0)
            1543
        }
        1545 -> {
            if ((b(!((b((f.dVar53).isNaN())) != 0))) != 0) 1544 else 1541
        }
        1546 -> {
            f.bVar7 = b((1) != 0)
            1545
        }
        1547 -> {
            f.bVar5 = b((0) != 0)
            1546
        }
        1548 -> {
            f.bVar3 = b((0) != 0)
            1547
        }
        1549 -> {
            if ((b(((b(!((f.bVar4) != 0))) != 0) && ((b((f.bVar2) == (f.bVar6))) != 0))) != 0) 1548 else 1541
        }
        1550 -> {
            f.bVar7 = b((0) != 0)
            1549
        }
        1551 -> {
            f.bVar5 = b((1) != 0)
            1550
        }
        1552 -> {
            f.bVar3 = b((0) != 0)
            1551
        }
        1553 -> {
            f.bVar6 = b((0) != 0)
            1552
        }
        1554 -> {
            f.bVar4 = b((b((f.param_16) == (3.3))) != 0)
            1553
        }
        1555 -> {
            f.bVar2 = b((b((f.param_16) < (3.3))) != 0)
            1554
        }
        1556 -> {
            if ((b(!((b((f.param_16).isNaN())) != 0))) != 0) 1555 else 1552
        }
        1557 -> {
            f.bVar6 = b((1) != 0)
            1556
        }
        1558 -> {
            f.bVar4 = b((0) != 0)
            1557
        }
        1559 -> {
            f.bVar2 = b((0) != 0)
            1558
        }
        1560 -> {
            if ((b((7.5) < (f.param_19))) != 0) 1559 else 1552
        }
        1561 -> {
            f.bVar6 = b((0) != 0)
            1560
        }
        1562 -> {
            f.bVar4 = b((1) != 0)
            1561
        }
        1563 -> {
            f.bVar2 = b((0) != 0)
            1562
        }
        1564 -> {
            if ((b(((b((72.0) < (f.param_20))) != 0) && ((b(((b(((b((1.2) < (f.fVar16))) != 0) || ((b((1.2) < (f.fVar17))) != 0))) != 0) || ((b((1.2) < (f.fVar15))) != 0))) != 0))) != 0) 1563 else 1475
        }
        1565 -> {
            f.fVar49 = f32(2.7)
            1475
        }
        1566 -> {
            if ((b(((b(((b((f.param_21) <= (15.0))) != 0) || ((b((DAT_0012f030) <= (f.param_16))) != 0))) != 0) || ((b((1.0) <= (f32((f32((f32((f.param_28) - (f.param_27))) - (f.param_27))) + (f.param_29))))) != 0))) != 0) 1564 else 1565
        }
        1567 -> {
            f.fVar49 = f32(2.7)
            1475
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep49(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        1568 -> {
            if ((b(((b(((b((f.param_5) <= (4.0))) != 0) || ((b((f.fVar23) <= (f.param_16))) != 0))) != 0) || ((b((f.fVar23) <= (3.0))) != 0))) != 0) 1566 else 3
        }
        1569 -> {
            if ((b(((b(((b((f.param_3) <= (f.param_4))) != 0) && ((b((f.param_4) <= (f.param_5))) != 0))) != 0) || ((b(((b((f.fVar13) <= (0.5))) != 0) && ((b((f.fVar14) <= (0.5))) != 0))) != 0))) != 0) 1527 else 1568
        }
        1570 -> {
            if ((b(((b(((b((1.5) < (f.fVar17))) != 0) || ((b((1.5) < (f.fVar15))) != 0))) != 0) || ((b((1.5) < (f.fVar16))) != 0))) != 0) 1569 else 1475
        }
        1571 -> {
            f.fVar49 = f32(f.fVar23)
            1570
        }
        1572 -> {
            f.fVar23 = f32(((f32((f.param_12) + (f.param_16))) * (0.5)))
            2
        }
        1573 -> {
            0
        }
        1574 -> {
            1
        }
        1575 -> {
            f.dVar32 = ((f.dVar32) * (0.25))
            1574
        }
        1576 -> {
            if ((b((DAT_0012f058) < (f.dVar32))) != 0) 1575 else 1573
        }
        1577 -> {
            if ((b(((b((f.dVar31) <= (DAT_0012f050))) != 0) || ((b(((b((f.fVar22) <= (2.0))) != 0) && ((b((42.0) <= (f.param_20))) != 0))) != 0))) != 0) 1576 else 2
        }
        1578 -> {
            0
        }
        1579 -> {
            if ((b(((b(((b(((b(((b((f.param_16) < (f.param_5))) != 0) && ((b((f.dVar53) < (((f.dVar31) + (0.3))))) != 0))) != 0) && ((b((f.param_3) < (f.param_16))) != 0))) != 0) && ((b((42.0) < (f.param_20))) != 0))) != 0) || ((b(((b(((b(((b((f.fVar17) < (1.0))) != 0) && ((b((f.fVar16) < (1.0))) != 0))) != 0) && ((b(((b((0.0) < (f.fVar15))) != 0) && ((b(((b((0.0) < (f.fVar16))) != 0) && ((b((f.fVar15) < (1.0))) != 0))) != 0))) != 0))) != 0) && ((b((0.0) < (f.fVar17))) != 0))) != 0))) != 0) 1578 else 2
        }
        1580 -> {
            if ((b(((b((f.dVar31) <= (DAT_0012f048))) != 0) || ((b(((b((f.param_17) <= (f.param_18))) != 0) && ((b(((b((f.fVar18) <= (0.25))) != 0) || ((b((f.fVar22) <= (1.0))) != 0))) != 0))) != 0))) != 0) 1577 else 1579
        }
        1581 -> {
            f.fVar23 = f32(f32(((f.dVar32) + (f.dVar42))))
            2
        }
        1582 -> {
            f.dVar32 = ((f.dVar32) * (0.75))
            1
        }
        1583 -> {
            if ((b(((b(((b((3.4) < (f.dVar46))) != 0) && ((b(((b((3.4) < (f.dVar53))) != 0) && ((b((3.4) < (f.dVar38))) != 0))) != 0))) != 0) && ((b(((b((f.param_16) <= (5.5))) != 0) || ((b(((b(((b((3.9) <= (f.dVar53))) != 0) && ((b((3.9) <= (f.dVar46))) != 0))) != 0) && ((b((3.9) <= (f.dVar38))) != 0))) != 0))) != 0))) != 0) 1582 else 2
        }
        1584 -> {
            f.fVar23 = f32(f32(((((f.dVar32) * (0.75))) + (f.dVar42))))
            2
        }
        1585 -> {
            if ((b(((b((f.dVar46) <= (3.8))) != 0) || ((b((0x35f) < (f.param_14))) != 0))) != 0) 1583 else 1584
        }
        1586 -> {
            if ((b(((b(((b((f32((f.param_16) - (f.param_12))) <= (1.5))) != 0) || ((b((f.dVar31) <= (3.9))) != 0))) != 0) || ((b((3.9) <= (f.dVar42))) != 0))) != 0) 1580 else 1585
        }
        1587 -> {
            f.dVar42 = f.param_12
            1586
        }
        1588 -> {
            f.dVar32 = f32((f.param_16) - (f.param_12))
            1587
        }
        1589 -> {
            if ((b((f.param_12) < (f.param_16))) != 0) 1588 else 2
        }
        1590 -> {
            0
        }
        1591 -> {
            if ((b(((b((f.param_16) <= (3.0))) != 0) || ((b((f.fVar22) <= (DAT_0012ee90))) != 0))) != 0) 1590 else 2
        }
        1592 -> {
            if ((b(((b(((b(((b((f.fVar17) <= (0.0))) != 0) || ((b((f.fVar16) <= (0.0))) != 0))) != 0) || ((b((f.param_16) <= (f.param_12))) != 0))) != 0) || ((b((DAT_0012f048) <= (f.dVar31))) != 0))) != 0) 1589 else 1591
        }
        1593 -> {
            f.dVar31 = f.param_16
            1592
        }
        1594 -> {
            if ((b(((b(((b(((b(((b(((b((f.param_12) < (f.param_16))) != 0) && ((b((f.fVar18) < (0.5))) != 0))) != 0) && ((b(((b((f.fVar19) < (0.5))) != 0) && ((b(((b(((b((f.fVar20) < (0.5))) != 0) && ((b((0.0) < (f.fVar21))) != 0))) != 0) && ((b((0.0) < (f.fVar20))) != 0))) != 0))) != 0))) != 0) && ((b(((b((f.fVar21) < (0.5))) != 0) && ((b((0.0) < (f.fVar19))) != 0))) != 0))) != 0) || ((b(((b((f.fVar21) < (2.0))) != 0) && ((b(((b(((b((f.fVar20) < (2.0))) != 0) && ((b((f.fVar19) < (2.0))) != 0))) != 0) && ((b(((b((5.0) < (f.param_8))) != 0) && ((b(((b(((b((5.0) < (f.param_7))) != 0) && ((b((5.0) < (f.param_6))) != 0))) != 0) && ((b((f.fVar18) < (0.5))) != 0))) != 0))) != 0))) != 0))) != 0))) != 0) || ((b(((b(((b(((b((f.fVar18) < (DAT_0012f040))) != 0) && ((b((f.fVar19) < (1.0))) != 0))) != 0) && ((b((f.fVar21) < (1.0))) != 0))) != 0) && ((b(((b(((b((f.fVar20) < (1.0))) != 0) && ((b((f.param_12) < (f.param_16))) != 0))) != 0) && ((b(((b((f.param_12) < (f.param_17))) != 0) && ((b((f.param_17) < (4.0))) != 0))) != 0))) != 0))) != 0))) != 0) 0 else 1593
        }
        1595 -> {
            2
        }
        1596 -> {
            if ((b((2.0) < (((kotlin.math.abs(f.param_16)) - (f.param_12))))) != 0) 1595 else 1594
        }
        1597 -> {
            f.fVar23 = f32(f.param_12)
            1596
        }
        1598 -> {
            if ((b((f.param_14) < (0x241))) != 0) 1482 else 1597
        }
        1599 -> {
            f.fVar49 = f32(f.param_12)
            1598
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep50(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        1600 -> {
            f.fVar22 = f32(f32((f.param_18) - (f.param_16)))
            1599
        }
        1601 -> {
            f.dVar48 = f.param_16
            1600
        }
        1602 -> {
            f.fVar39 = f32(f32((f.param_5) - (f.param_4)))
            1601
        }
        1603 -> {
            f.dVar38 = f.param_5
            1602
        }
        1604 -> {
            f.dVar46 = f.param_3
            1603
        }
        1605 -> {
            f.dVar53 = f.param_4
            1604
        }
        1606 -> {
            f.fVar36 = f32(3.5)
            1605
        }
        1607 -> {
            f.fVar21 = f32(f32((f.param_17) - (f.param_8)))
            1606
        }
        1608 -> {
            f.fVar20 = f32(f32((f.param_17) - (f.param_7)))
            1607
        }
        1609 -> {
            f.fVar19 = f32(f32((f.param_17) - (f.param_6)))
            1608
        }
        1610 -> {
            f.fVar18 = f32(f32((f.param_17) - (f.param_16)))
            1609
        }
        1611 -> {
            f.fVar17 = f32(f32((f.param_16) - (f.param_5)))
            1610
        }
        1612 -> {
            f.fVar16 = f32(f32((f.param_16) - (f.param_4)))
            1611
        }
        1613 -> {
            f.fVar15 = f32(f32((f.param_16) - (f.param_3)))
            1612
        }
        1614 -> {
            f.fVar14 = f32(f32((f.param_4) - (f.param_5)))
            1613
        }
        1615 -> {
            f.fVar13 = f32(f32((f.param_3) - (f.param_4)))
            1614
        }
        1616 -> {
            f.fVar12 = f32(kotlin.math.abs(f32((f.param_4) - (f.param_3))))
            1615
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustment_range(param_1: Ptr, param_2: Double, param_3: Double, param_4: Double, param_5: Double, param_6: Double, param_7: Double, param_8: Double, param_9: Double, param_10: Double, param_11: Double, param_12: Double, param_13: Double, param_14: Int, param_15: Double, param_16: Double, param_17: Double, param_18: Double, param_19: Double, param_20: Double, param_21: Double, param_22: Double, param_23: Double, param_24: Double, param_25: Double, param_26: Int, param_27: Double, param_28: Double, param_29: Double, param_30: Double, param_31: Double): Double {
    val f = adjustmentrangeFrame(param_1, f32(param_2), f32(param_3), f32(param_4), f32(param_5), f32(param_6), f32(param_7), f32(param_8), f32(param_9), f32(param_10), f32(param_11), f32(param_12), f32(param_13), param_14, f32(param_15), f32(param_16), f32(param_17), f32(param_18), f32(param_19), f32(param_20), f32(param_21), f32(param_22), f32(param_23), f32(param_24), f32(param_25), param_26, f32(param_27), f32(param_28), f32(param_29), f32(param_30), f32(param_31))
    var pc = 1616
    while (true) {
        pc = when (pc / 32) {
            0 -> adjustmentrangeStep0(f, pc)
            1 -> adjustmentrangeStep1(f, pc)
            2 -> adjustmentrangeStep2(f, pc)
            3 -> adjustmentrangeStep3(f, pc)
            4 -> adjustmentrangeStep4(f, pc)
            5 -> adjustmentrangeStep5(f, pc)
            6 -> adjustmentrangeStep6(f, pc)
            7 -> adjustmentrangeStep7(f, pc)
            8 -> adjustmentrangeStep8(f, pc)
            9 -> adjustmentrangeStep9(f, pc)
            10 -> adjustmentrangeStep10(f, pc)
            11 -> adjustmentrangeStep11(f, pc)
            12 -> adjustmentrangeStep12(f, pc)
            13 -> adjustmentrangeStep13(f, pc)
            14 -> adjustmentrangeStep14(f, pc)
            15 -> adjustmentrangeStep15(f, pc)
            16 -> adjustmentrangeStep16(f, pc)
            17 -> adjustmentrangeStep17(f, pc)
            18 -> adjustmentrangeStep18(f, pc)
            19 -> adjustmentrangeStep19(f, pc)
            20 -> adjustmentrangeStep20(f, pc)
            21 -> adjustmentrangeStep21(f, pc)
            22 -> adjustmentrangeStep22(f, pc)
            23 -> adjustmentrangeStep23(f, pc)
            24 -> adjustmentrangeStep24(f, pc)
            25 -> adjustmentrangeStep25(f, pc)
            26 -> adjustmentrangeStep26(f, pc)
            27 -> adjustmentrangeStep27(f, pc)
            28 -> adjustmentrangeStep28(f, pc)
            29 -> adjustmentrangeStep29(f, pc)
            30 -> adjustmentrangeStep30(f, pc)
            31 -> adjustmentrangeStep31(f, pc)
            32 -> adjustmentrangeStep32(f, pc)
            33 -> adjustmentrangeStep33(f, pc)
            34 -> adjustmentrangeStep34(f, pc)
            35 -> adjustmentrangeStep35(f, pc)
            36 -> adjustmentrangeStep36(f, pc)
            37 -> adjustmentrangeStep37(f, pc)
            38 -> adjustmentrangeStep38(f, pc)
            39 -> adjustmentrangeStep39(f, pc)
            40 -> adjustmentrangeStep40(f, pc)
            41 -> adjustmentrangeStep41(f, pc)
            42 -> adjustmentrangeStep42(f, pc)
            43 -> adjustmentrangeStep43(f, pc)
            44 -> adjustmentrangeStep44(f, pc)
            45 -> adjustmentrangeStep45(f, pc)
            46 -> adjustmentrangeStep46(f, pc)
            47 -> adjustmentrangeStep47(f, pc)
            48 -> adjustmentrangeStep48(f, pc)
            49 -> adjustmentrangeStep49(f, pc)
            50 -> adjustmentrangeStep50(f, pc)
            else -> error("bad C chunk: $pc")
        }
        if (pc == C_DONE) {
            return f.result
        }
    }
}

