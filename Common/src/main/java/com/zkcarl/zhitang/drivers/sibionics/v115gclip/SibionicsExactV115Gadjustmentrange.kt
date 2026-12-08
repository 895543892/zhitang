@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "LocalVariableName")

package com.zkcarl.zhitang.drivers.sibionics.v115gclip

internal class adjustmentrangeFrame(var param_1: Ptr, var param_2: Double, var param_3: Double, var param_4: Double, var param_5: Double, var param_6: Double, var param_7: Double, var param_8: Double, var param_9: Double, var param_10: Double, var param_11: Double, var param_12: Double, var param_13: Double, var param_14: Int, var param_15: Double, var param_16: Double, var param_17: Double, var param_18: Double, var param_19: Double, var param_20: Double, var param_21: Double, var param_22: Double, var param_23: Double, var param_24: Double, var param_25: Double, var param_26: Int, var param_27: Double, var param_28: Double, var param_29: Double, var param_30: Double) {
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
    var fVar11: Double = 0.0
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
    var dVar24: Double = 0.0
    var fVar25: Double = 0.0
    var dVar26: Double = 0.0
    var fVar27: Double = 0.0
    var dVar28: Double = 0.0
    var fVar29: Double = 0.0
    var dVar30: Double = 0.0
    var fVar31: Double = 0.0
    var fVar32: Double = 0.0
    var fVar33: Double = 0.0
    var dVar34: Double = 0.0
    var fVar35: Double = 0.0
    var fVar36: Double = 0.0
    var fVar37: Double = 0.0
    var fVar38: Double = 0.0
    var dVar39: Double = 0.0
    var dVar40: Double = 0.0
    var fVar41: Double = 0.0
    var fVar42: Double = 0.0
    var dVar43: Double = 0.0
    var dVar44: Double = 0.0
    var fVar45: Double = 0.0
    var fVar46: Double = 0.0
    var fVar47: Double = 0.0
    var dVar48: Double = 0.0
    var fVar49: Double = 0.0
    var dVar50: Double = 0.0
    var dVar51: Double = 0.0
    var dVar52: Double = 0.0
    var result: Double = 0.0
}

internal fun adjustmentrangeStep0(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        0 -> {
            935
        }
        1 -> {
            944
        }
        2 -> {
            934
        }
        3 -> {
            893
        }
        4 -> {
            714
        }
        5 -> {
            471
        }
        6 -> {
            482
        }
        7 -> {
            500
        }
        8 -> {
            506
        }
        9 -> {
            541
        }
        10 -> {
            539
        }
        11 -> {
            572
        }
        12 -> {
            618
        }
        13 -> {
            630
        }
        14 -> {
            638
        }
        15 -> {
            655
        }
        16 -> {
            468
        }
        17 -> {
            448
        }
        18 -> {
            435
        }
        19 -> {
            403
        }
        20 -> {
            402
        }
        21 -> {
            397
        }
        22 -> {
            398
        }
        23 -> {
            298
        }
        24 -> {
            312
        }
        25 -> {
            294
        }
        26 -> {
            44
        }
        27 -> {
            43
        }
        28 -> {
            288
        }
        29 -> {
            258
        }
        30 -> {
            257
        }
        31 -> {
            189
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep1(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        32 -> {
            188
        }
        33 -> {
            152
        }
        34 -> {
            170
        }
        35 -> {
            80
        }
        36 -> {
            76
        }
        37 -> {
            60
        }
        38 -> {
            41
        }
        39 -> {
            40
        }
        40 -> {
            f.result = f32(((f.fVar38) * (f.fVar31)))
            C_DONE
        }
        41 -> {
            f.fVar31 = f32(0.5)
            39
        }
        42 -> {
            39
        }
        43 -> {
            f.fVar31 = f32(0.25)
            42
        }
        44 -> {
            if ((b((1.5) <= (f.param_3))) != 0) 27 else 38
        }
        45 -> {
            29
        }
        46 -> {
            f.bVar2 = b((b((f.fVar13) < (3.5))) != 0)
            45
        }
        47 -> {
            if ((b(((b((f.fVar31) < (3.5))) != 0) && ((run { run { f.bVar2 = b((0) != 0); b((0) != 0) }; b(!((b((f.fVar13).isNaN())) != 0)) }) != 0))) != 0) 46 else 45
        }
        48 -> {
            f.bVar2 = b((0) != 0)
            47
        }
        49 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        50 -> {
            if ((b(((b((f.fVar42) <= (2.0))) != 0) && ((b((f.param_23) <= (9.0))) != 0))) != 0) 49 else 48
        }
        51 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        52 -> {
            if ((b((DAT_0012cde0) <= (f.dVar39))) != 0) 51 else 50
        }
        53 -> {
            if ((b((f.fVar13) < (3.9))) != 0) 52 else 38
        }
        54 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        55 -> {
            if ((b((f.fVar13) < (4.5))) != 0) 54 else 53
        }
        56 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        57 -> {
            if ((b((72.0) < (f.param_20))) != 0) 56 else 55
        }
        58 -> {
            if ((b(((b((f.param_23) < (8.5))) != 0) && ((b(((b((f.param_19) < (8.0))) != 0) || ((b((f.param_30) < (54.0))) != 0))) != 0))) != 0) 57 else 53
        }
        59 -> {
            27
        }
        60 -> {
            f.result = f32(f32(f.dVar51))
            C_DONE
        }
        61 -> {
            if ((b(((b(((b((f.dVar44) < (3.9))) != 0) && ((b((f.param_16) < (4.5))) != 0))) != 0) && ((b(((b((3.0) <= (f.param_5))) != 0) || ((b((f.dVar26) <= (6.3))) != 0))) != 0))) != 0) 37 else 59
        }
        62 -> {
            27
        }
        63 -> {
            36
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep2(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        64 -> {
            if ((b(((b(((b((42.0) < (f.param_20))) != 0) && ((b((f.dVar39) < (DAT_0012cde0))) != 0))) != 0) && ((b((11.0) < (f.param_19))) != 0))) != 0) 63 else 62
        }
        65 -> {
            36
        }
        66 -> {
            37
        }
        67 -> {
            if ((b(((b(((b((2.0) < (f.fVar42))) != 0) && ((b((f.dVar39) < (2.8))) != 0))) != 0) && ((b((42.0) < (f.param_20))) != 0))) != 0) 66 else 65
        }
        68 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        69 -> {
            if ((b(((b((f.param_16) < (3.5))) != 0) && ((b(((b(((b(((b((f.param_3) < (2.5))) != 0) && ((b((f.param_4) < (2.5))) != 0))) != 0) && ((b((f.param_19) < (12.0))) != 0))) != 0) && ((b(((b((54.0) < (f.param_20))) != 0) || ((b((((f.dVar52) + (f.param_2))) < (3.0))) != 0))) != 0))) != 0))) != 0) 68 else 67
        }
        70 -> {
            if ((b(((b((f.dVar40) <= (2.4))) != 0) || ((b((f.param_21) <= (11.0))) != 0))) != 0) 69 else 64
        }
        71 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        72 -> {
            if ((b((f.dVar50) <= (DAT_0012ce08))) != 0) 71 else 70
        }
        73 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        74 -> {
            if ((b((48.0) < (f.param_20))) != 0) 73 else 72
        }
        75 -> {
            if ((b(((b((60.0) < (f.param_20))) != 0) || ((b((f.dVar50) <= (DAT_0012ce38))) != 0))) != 0) 74 else 70
        }
        76 -> {
            f.result = f32(f32(f.dVar52))
            C_DONE
        }
        77 -> {
            if ((b((60.0) < (f.param_20))) != 0) 36 else 75
        }
        78 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        79 -> {
            f.result = f32(f.fVar31)
            C_DONE
        }
        80 -> {
            if ((b(((b(!((f.bVar6) != 0))) != 0) && ((b((f.bVar2) == (f.bVar3))) != 0))) != 0) 79 else 78
        }
        81 -> {
            f.fVar31 = f32(f32(f.dVar52))
            35
        }
        82 -> {
            f.bVar3 = b((0) != 0)
            81
        }
        83 -> {
            f.bVar6 = b((b((f.param_16) == (3.0))) != 0)
            82
        }
        84 -> {
            f.bVar2 = b((b((f.param_16) < (3.0))) != 0)
            83
        }
        85 -> {
            if ((b(!((b((f.param_16).isNaN())) != 0))) != 0) 84 else 81
        }
        86 -> {
            f.bVar3 = b((1) != 0)
            85
        }
        87 -> {
            f.bVar6 = b((0) != 0)
            86
        }
        88 -> {
            f.bVar2 = b((0) != 0)
            87
        }
        89 -> {
            if ((b(((b(!((f.bVar5) != 0))) != 0) && ((b((f.bVar4) == (f.bVar7))) != 0))) != 0) 88 else 81
        }
        90 -> {
            f.bVar3 = b((0) != 0)
            89
        }
        91 -> {
            f.bVar6 = b((1) != 0)
            90
        }
        92 -> {
            f.bVar2 = b((0) != 0)
            91
        }
        93 -> {
            f.bVar7 = b((0) != 0)
            92
        }
        94 -> {
            f.bVar5 = b((b((f.fVar42) == (1.5))) != 0)
            93
        }
        95 -> {
            f.bVar4 = b((b((f.fVar42) < (1.5))) != 0)
            94
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep3(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        96 -> {
            if ((b(!((b((f.fVar42).isNaN())) != 0))) != 0) 95 else 92
        }
        97 -> {
            f.bVar7 = b((1) != 0)
            96
        }
        98 -> {
            f.bVar5 = b((0) != 0)
            97
        }
        99 -> {
            f.bVar4 = b((0) != 0)
            98
        }
        100 -> {
            if ((b((f.param_20) < (42.0))) != 0) 99 else 92
        }
        101 -> {
            f.bVar7 = b((0) != 0)
            100
        }
        102 -> {
            f.bVar5 = b((1) != 0)
            101
        }
        103 -> {
            f.bVar4 = b((0) != 0)
            102
        }
        104 -> {
            36
        }
        105 -> {
            if ((b(((b(((b(((b(((b((3.5) < (f.param_3))) != 0) && ((b((3.5) < (f.param_4))) != 0))) != 0) && ((b((f.param_5) < (3.0))) != 0))) != 0) && ((b((0.5) < (((kotlin.math.abs(f.fVar32)) - (kotlin.math.abs(f.fVar11)))))) != 0))) != 0) || ((b(((b(((b((f.param_5) < (3.0))) != 0) && ((b((0.5) < (f.fVar31))) != 0))) != 0) && ((b(((b(((b((f.fVar10) < (0.3))) != 0) && ((b(((b((f.param_16) < (3.0))) != 0) && ((b((DAT_0012ccb0) < (f.fVar37))) != 0))) != 0))) != 0) || ((b(((b((3.0) < (f.param_3))) != 0) && ((b(((b((2.3) < (f.dVar39))) != 0) && ((b(((b(((b((1.2) < (f.dVar24))) != 0) || ((b((0.35) < (f.fVar37))) != 0))) != 0) || ((b((8.5) < (f.param_22))) != 0))) != 0))) != 0))) != 0))) != 0))) != 0))) != 0) 104 else 103
        }
        106 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        107 -> {
            if ((b((-(0.5)) <= (f.fVar32))) != 0) 106 else 105
        }
        108 -> {
            37
        }
        109 -> {
            36
        }
        110 -> {
            33
        }
        111 -> {
            if ((b(((b(((b((f.param_3) < (f.param_4))) != 0) && ((b((f.param_4) < (f.param_5))) != 0))) != 0) && ((b(((b((f.param_5) < (2.5))) != 0) || ((b((f.param_22) < (7.5))) != 0))) != 0))) != 0) 110 else 109
        }
        112 -> {
            f.result = f32(0.0)
            C_DONE
        }
        113 -> {
            if ((b(((b((3.5) < (f.param_16))) != 0) && ((b((2.0) < (f.fVar42))) != 0))) != 0) 112 else 111
        }
        114 -> {
            if ((b(((b(((b((f.dVar43) < (2.4))) != 0) || ((b(((b((f.dVar40) < (2.4))) != 0) || ((b((f.dVar44) < (2.4))) != 0))) != 0))) != 0) && ((b((2.9) < (f.dVar39))) != 0))) != 0) 113 else 108
        }
        115 -> {
            if ((b(((b(((b(((b(((b((f.dVar39) < (3.9))) != 0) && ((b((10.0) < (f.param_19))) != 0))) != 0) && ((b((DAT_0012cca8) < (f.dVar24))) != 0))) != 0) && ((b((7.5) < (f.param_23))) != 0))) != 0) && ((b(((b(((b((f.param_4) < (3.0))) != 0) || ((b((f.param_3) < (3.0))) != 0))) != 0) || ((b((f.param_5) < (3.0))) != 0))) != 0))) != 0) 114 else 103
        }
        116 -> {
            37
        }
        117 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        118 -> {
            if ((b((f.param_19) < (10.0))) != 0) 117 else 116
        }
        119 -> {
            36
        }
        120 -> {
            if ((b(((b(((b((f.param_4) <= (f.param_3))) != 0) || ((b((f.param_5) <= (f.param_4))) != 0))) != 0) || ((b((7.5) <= (f.param_22))) != 0))) != 0) 119 else 118
        }
        121 -> {
            if ((b(((b(((b((f.dVar43) < (2.8))) != 0) && ((b((0.5) < (f.fVar32))) != 0))) != 0) && ((b(((b((0.6) < (f.fVar32))) != 0) && ((b(((b(((b((60.0) < (f.param_20))) != 0) && ((b((f.param_19) < (11.0))) != 0))) != 0) && ((b(((b((3.9) < (f.dVar39))) != 0) && ((b((6.0) < (f.param_22))) != 0))) != 0))) != 0))) != 0))) != 0) 120 else 115
        }
        122 -> {
            36
        }
        123 -> {
            if ((b(((b(((b(((b((0.6) < (f.fVar32))) != 0) && ((b((f.param_16) < (3.0))) != 0))) != 0) && ((b((11.0) < (f.param_19))) != 0))) != 0) && ((b((8.6) < (f.dVar26))) != 0))) != 0) 122 else 121
        }
        124 -> {
            37
        }
        125 -> {
            if ((b(((b(((b((f.param_19) < (9.0))) != 0) && ((b((0.6) < (f.fVar11))) != 0))) != 0) && ((b(((b((f.param_16) < (3.0))) != 0) && ((b((6.0) < (f.param_22))) != 0))) != 0))) != 0) 124 else 123
        }
        126 -> {
            if ((b((0.5) < (f.fVar32))) != 0) 125 else 121
        }
        127 -> {
            37
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep4(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        128 -> {
            36
        }
        129 -> {
            if ((b(((b((11.0) <= (f.param_19))) != 0) || ((b((7.5) <= (f.param_22))) != 0))) != 0) 128 else 127
        }
        130 -> {
            if ((b(((b(((b((DAT_0012ce08) < (f.fVar32))) != 0) && ((b((0.6) < (f.fVar11))) != 0))) != 0) && ((b((3.0) < (f.param_16))) != 0))) != 0) 129 else 126
        }
        131 -> {
            if ((b((f.param_4) < (2.5))) != 0) 130 else 121
        }
        132 -> {
            37
        }
        133 -> {
            36
        }
        134 -> {
            if ((b((10.5) <= (f.param_19))) != 0) 133 else 132
        }
        135 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        136 -> {
            if ((b((f.fVar31) <= (1.0))) != 0) 135 else 132
        }
        137 -> {
            if ((b(((b((f.param_5) <= (f.param_4))) != 0) || ((b((2.4) <= (f.dVar44))) != 0))) != 0) 134 else 136
        }
        138 -> {
            if ((b(((b(((b((f.param_4) < (3.0))) != 0) && ((b((f.param_5) < (3.0))) != 0))) != 0) && ((b(((b((0.5) < (f.fVar31))) != 0) && ((b(((b((f.param_16) < (3.0))) != 0) && ((b((DAT_0012ccb0) < (f.fVar37))) != 0))) != 0))) != 0))) != 0) 137 else 131
        }
        139 -> {
            36
        }
        140 -> {
            if ((b(((b(((b(((b(((b((3.5) < (f.param_3))) != 0) && ((b((3.5) < (f.param_5))) != 0))) != 0) && ((b((f.param_4) < (3.0))) != 0))) != 0) && ((b((0.5) < (((f.fVar31) - (kotlin.math.abs(((f.param_3) - (f.param_5)))))))) != 0))) != 0) || ((b(((b(((b((DAT_0012ccb8) < (f.fVar31))) != 0) && ((b((3.5) < (f.param_3))) != 0))) != 0) && ((b(((b((3.5) < (f.param_5))) != 0) && ((b(((b(((b((f.dVar43) < (DAT_0012ce20))) != 0) && ((b((DAT_0012ce40) < (f.dVar24))) != 0))) != 0) && ((b((8.5) < (f.param_23))) != 0))) != 0))) != 0))) != 0))) != 0) 139 else 138
        }
        141 -> {
            if ((b((-(0.5)) <= (f.fVar12))) != 0) 107 else 140
        }
        142 -> {
            f.fVar31 = f32(kotlin.math.abs(f.fVar12))
            141
        }
        143 -> {
            36
        }
        144 -> {
            37
        }
        145 -> {
            36
        }
        146 -> {
            if ((b(((b((2.8) <= (f.dVar39))) != 0) || ((b((DAT_0012cde0) <= (f.fVar35))) != 0))) != 0) 145 else 144
        }
        147 -> {
            f.result = f32(f32(f.dVar51))
            C_DONE
        }
        148 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        149 -> {
            if ((f.bVar2) != 0) 148 else 147
        }
        150 -> {
            f.bVar2 = b((b((f.param_5) < (2.5))) != 0)
            149
        }
        151 -> {
            if ((b(((b((f.param_20) <= (60.0))) != 0) && ((run { run { f.bVar2 = b((0) != 0); b((0) != 0) }; b(!((b((f.param_5).isNaN())) != 0)) }) != 0))) != 0) 150 else 149
        }
        152 -> {
            f.bVar2 = b((1) != 0)
            151
        }
        153 -> {
            if ((b(((b(((b((f.param_3) < (f.param_4))) != 0) && ((b((f.param_4) < (f.param_5))) != 0))) != 0) && ((b(((b((f.param_5) < (2.5))) != 0) || ((b((f.param_22) < (7.5))) != 0))) != 0))) != 0) 33 else 146
        }
        154 -> {
            f.result = f32(0.0)
            C_DONE
        }
        155 -> {
            if ((b(((b((3.5) < (f.param_16))) != 0) && ((b((2.0) < (f.fVar42))) != 0))) != 0) 154 else 153
        }
        156 -> {
            if ((b(((b(((b((f.dVar43) < (2.4))) != 0) || ((b((f.dVar40) < (2.4))) != 0))) != 0) || ((b((f.dVar44) < (2.4))) != 0))) != 0) 155 else 144
        }
        157 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        158 -> {
            if ((b(((b(((b((DAT_0012cde8) <= (f.dVar43))) != 0) && ((b((DAT_0012cde8) <= (f.dVar40))) != 0))) != 0) && ((b((DAT_0012cde8) <= (f.dVar44))) != 0))) != 0) 157 else 156
        }
        159 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep5(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        160 -> {
            if ((b((f.param_23) <= (7.5))) != 0) 159 else 158
        }
        161 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        162 -> {
            if ((b((f.dVar24) <= (DAT_0012cc40))) != 0) 161 else 160
        }
        163 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        164 -> {
            if ((b((f.param_19) <= (10.0))) != 0) 163 else 162
        }
        165 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        166 -> {
            if ((b((3.9) <= (f.dVar39))) != 0) 165 else 164
        }
        167 -> {
            if ((b(((b(((b(((b((f.dVar43) <= (DAT_0012ce48))) != 0) || ((b((3.9) <= (f.dVar40))) != 0))) != 0) || ((b(((b((f.dVar44) <= (DAT_0012ce48))) != 0) || ((b((f.dVar39) <= (3.9))) != 0))) != 0))) != 0) && ((b(((b(((b(((b(((b((f.dVar43) <= (3.9))) != 0) || ((b((DAT_0012cdf8) <= (f.dVar40))) != 0))) != 0) || ((b((f.dVar44) <= (3.9))) != 0))) != 0) || ((b((f.dVar39) <= (3.9))) != 0))) != 0) && ((b(((b(((b((f.param_16) <= (3.0))) != 0) || ((b((f.fVar42) <= (1.5))) != 0))) != 0) || ((b((42.0) <= (f.param_20))) != 0))) != 0))) != 0))) != 0) 166 else 143
        }
        168 -> {
            f.result = f32(f32(f.dVar51))
            C_DONE
        }
        169 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        170 -> {
            if ((f.bVar2) != 0) 169 else 168
        }
        171 -> {
            f.bVar2 = b((b((f.param_5) < (2.5))) != 0)
            34
        }
        172 -> {
            if ((b(((b((f.param_20) <= (60.0))) != 0) && ((run { run { f.bVar2 = b((0) != 0); b((0) != 0) }; b(!((b((f.param_5).isNaN())) != 0)) }) != 0))) != 0) 171 else 34
        }
        173 -> {
            f.bVar2 = b((1) != 0)
            172
        }
        174 -> {
            if ((b(((b((f.param_3) < (f.param_4))) != 0) && ((b(((b((f.param_4) < (f.param_5))) != 0) && ((b(((b((f.param_5) < (2.5))) != 0) || ((b((f.param_22) < (7.5))) != 0))) != 0))) != 0))) != 0) 173 else 143
        }
        175 -> {
            if ((b(((b(((b(((b((f.param_4) <= (3.5))) != 0) || ((b((f.param_5) <= (3.5))) != 0))) != 0) || ((b((3.0) <= (f.param_3))) != 0))) != 0) || ((b((((kotlin.math.abs(f.fVar11)) - (f.fVar19))) <= (0.5))) != 0))) != 0) 167 else 174
        }
        176 -> {
            if ((b((f.fVar11) < (-(0.5)))) != 0) 175 else 142
        }
        177 -> {
            if ((b(((b(((b((f.dVar39) <= (2.4))) != 0) || ((b(((b(((b((DAT_0012ce18) <= (f.dVar40))) != 0) && ((b((DAT_0012ce18) <= (f.dVar43))) != 0))) != 0) && ((b((DAT_0012ce18) <= (f.dVar44))) != 0))) != 0))) != 0) || ((b(((b((f.dVar48) <= (DAT_0012ce08))) != 0) && ((b(((b((f.dVar34) <= (DAT_0012ce08))) != 0) && ((b((f.dVar30) <= (DAT_0012ce08))) != 0))) != 0))) != 0))) != 0) 176 else 77
        }
        178 -> {
            28
        }
        179 -> {
            if ((b(((b((1.2) < (f.dVar34))) != 0) && ((b((7.0) < (f.param_22))) != 0))) != 0) 178 else 62
        }
        180 -> {
            36
        }
        181 -> {
            if ((b(((b((f.dVar39) <= (4.3))) != 0) || ((b((f.param_19) <= (8.0))) != 0))) != 0) 180 else 179
        }
        182 -> {
            if ((b(((b(((b(((b((f.param_29) <= (5.0))) != 0) || ((b(((b(((b((f.dVar48) <= (0.6))) != 0) && ((b((f.dVar34) <= (0.6))) != 0))) != 0) && ((b((f.dVar30) <= (0.6))) != 0))) != 0))) != 0) || ((b(((b(((b((3.9) <= (f.dVar40))) != 0) && ((b((3.9) <= (f.dVar43))) != 0))) != 0) && ((b((3.9) <= (f.dVar44))) != 0))) != 0))) != 0) || ((b(((b(((b((f.dVar39) <= (4.1))) != 0) && ((b(((b((f.dVar39) <= (DAT_0012cdf8))) != 0) || ((b((f.param_23) <= (8.0))) != 0))) != 0))) != 0) || ((b((f.param_20) <= (60.0))) != 0))) != 0))) != 0) 177 else 181
        }
        183 -> {
            31
        }
        184 -> {
            if ((b(((b(((b(((b((f.dVar43) < (2.8))) != 0) && ((b((15.0) < (f.param_21))) != 0))) != 0) && ((b((DAT_0012cca8) < (f.dVar24))) != 0))) != 0) && ((b((8.0) < (f.param_22))) != 0))) != 0) 183 else 182
        }
        185 -> {
            27
        }
        186 -> {
            36
        }
        187 -> {
            if ((b(((b(((b(((b((f.dVar39) < (4.3))) != 0) && ((b((f.dVar40) < (2.8))) != 0))) != 0) && ((b((f.param_19) < (11.0))) != 0))) != 0) || ((b(((b((f.fVar31) < (3.8))) != 0) && ((b((f.fVar13) < (3.8))) != 0))) != 0))) != 0) 186 else 185
        }
        188 -> {
            f.result = f32(f32(f.dVar51))
            C_DONE
        }
        189 -> {
            if ((b((f.param_16) <= (3.5))) != 0) 32 else 187
        }
        190 -> {
            if ((b((f.dVar43) < (2.8))) != 0) 31 else 182
        }
        191 -> {
            if ((b((f.dVar39) <= (3.3))) != 0) 184 else 190
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep6(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        192 -> {
            if ((b((48.0) < (f.param_20))) != 0) 191 else 182
        }
        193 -> {
            36
        }
        194 -> {
            if ((b(((b((8.5) < (f.param_21))) != 0) && ((b(((b((f.dVar43) < (DAT_0012cde0))) != 0) && ((b(((b((7.0) < (f.param_22))) != 0) || ((b((7.0) < (f.param_23))) != 0))) != 0))) != 0))) != 0) 193 else 192
        }
        195 -> {
            27
        }
        196 -> {
            36
        }
        197 -> {
            if ((b(((b((f.param_3) < (3.0))) != 0) && ((b((f.param_5) < (3.0))) != 0))) != 0) 196 else 195
        }
        198 -> {
            if ((b(((b((8.5) < (f.param_21))) != 0) && ((b(((b(((b(((b((6.0) < (f.param_22))) != 0) && ((b((f.dVar43) < (3.3))) != 0))) != 0) && ((b((6.0) < (f.param_23))) != 0))) != 0) && ((b(((b((2.0) < (((((f.param_10) - (f.param_4))) / (f.fVar42))))) != 0) || ((b((DAT_0012ccb8) < (f.dVar24))) != 0))) != 0))) != 0))) != 0) 197 else 194
        }
        199 -> {
            if ((b(((b((3.0) < (f.param_16))) != 0) && ((b((72.0) < (f.param_20))) != 0))) != 0) 198 else 192
        }
        200 -> {
            if ((b(((b(((b(((b((f.dVar39) <= (DAT_0012cca0))) != 0) || ((b((f.param_20) <= (60.0))) != 0))) != 0) || ((b(((b(((b((3.5) <= (f.param_3))) != 0) && ((b((3.5) <= (f.param_4))) != 0))) != 0) && ((b((3.5) <= (f.param_5))) != 0))) != 0))) != 0) || ((b(((b(((b((0.25) <= (f.fVar37))) != 0) || ((b((10.0) <= (f.param_19))) != 0))) != 0) || ((b(((b((f.dVar28) <= (6.8))) != 0) || ((b((f.dVar26) <= (6.8))) != 0))) != 0))) != 0))) != 0) 199 else 61
        }
        201 -> {
            if ((b(((b((f.dVar39) <= (3.9))) != 0) || ((b(((b(((b((f.param_20) <= (60.0))) != 0) || ((b(((b(((b((DAT_0012cde0) <= (f.dVar40))) != 0) && ((b((DAT_0012cde0) <= (f.dVar43))) != 0))) != 0) && ((b((DAT_0012cde0) <= (f.dVar44))) != 0))) != 0))) != 0) || ((b((0.25) <= (f.fVar37))) != 0))) != 0))) != 0) 200 else 61
        }
        202 -> {
            37
        }
        203 -> {
            36
        }
        204 -> {
            if ((b(((b((DAT_0012ce18) <= (f.dVar40))) != 0) || ((b((3.5) <= (f.fVar13))) != 0))) != 0) 203 else 202
        }
        205 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        206 -> {
            if ((b((f.fVar37) <= (0.35))) != 0) 205 else 204
        }
        207 -> {
            if ((b(((b(((b(((b(((b((f.dVar39) < (DAT_0012cde0))) != 0) && ((b((f.dVar44) < (DAT_0012cde0))) != 0))) != 0) && ((b((f.dVar40) < (DAT_0012cde0))) != 0))) != 0) && ((b(((b((f.dVar43) < (DAT_0012cde0))) != 0) && ((b((f.param_19) < (11.0))) != 0))) != 0))) != 0) && ((b(((b((54.0) < (f.param_20))) != 0) || ((b((((f.dVar52) + (f.param_2))) < (3.9))) != 0))) != 0))) != 0) 206 else 201
        }
        208 -> {
            f.dVar52 = ((f.dVar50) * (0.5))
            207
        }
        209 -> {
            if ((b(((b((DAT_0012ce18) <= (f.dVar40))) != 0) || ((b(((b((DAT_0012ce18) <= (f.dVar43))) != 0) || ((b((DAT_0012ce18) <= (f.dVar44))) != 0))) != 0))) != 0) 208 else 58
        }
        210 -> {
            32
        }
        211 -> {
            if ((b(((b((12.0) < (f.param_19))) != 0) && ((b((f.param_23) < (8.0))) != 0))) != 0) 210 else 38
        }
        212 -> {
            27
        }
        213 -> {
            if ((b(((b(((b((DAT_0012cca8) <= (f.dVar43))) != 0) && ((b(((b((DAT_0012cca8) <= (f.dVar40))) != 0) && ((b((DAT_0012cca8) <= (f.dVar44))) != 0))) != 0))) != 0) && ((b((2.8) <= (f.dVar39))) != 0))) != 0) 212 else 211
        }
        214 -> {
            if ((b(((b(((b(((b((42.0) <= (f.param_20))) != 0) || ((b((f.fVar42) <= (2.0))) != 0))) != 0) || ((b((f.fVar38) <= (0.5))) != 0))) != 0) || ((b(((b((f.param_16) <= (3.0))) != 0) && ((b(((b((f.dVar39) <= (2.4))) != 0) || ((b((f.fVar42) <= (3.0))) != 0))) != 0))) != 0))) != 0) 209 else 213
        }
        215 -> {
            if ((b(((b(((b(((b(((b((f.param_22) <= (7.0))) != 0) || ((b((0.3) <= (kotlin.math.abs(((f.param_23) - (f.param_22)))))) != 0))) != 0) || ((b((f.param_16) <= (3.0))) != 0))) != 0) || ((b(((b(((b((f.fVar42) <= (1.0))) != 0) || ((b((3.5) <= (f.param_16))) != 0))) != 0) || ((b((12.0) <= (f.param_19))) != 0))) != 0))) != 0) && ((b(((b(((b((f.fVar13) <= (5.0))) != 0) || ((b((4.1) <= (f.dVar40))) != 0))) != 0) || ((b((f.dVar50) <= (DAT_0012ce08))) != 0))) != 0))) != 0) 214 else 38
        }
        216 -> {
            34
        }
        217 -> {
            f.bVar2 = b((b((f.dVar43) < (DAT_0012ce18))) != 0)
            216
        }
        218 -> {
            if ((b(((f.bVar4) != 0) && ((run { run { f.bVar2 = b((0) != 0); b((0) != 0) }; b(((b(!((b((f.dVar43).isNaN())) != 0))) != 0) && ((b(!((b((DAT_0012ce18).isNaN())) != 0))) != 0)) }) != 0))) != 0) 217 else 216
        }
        219 -> {
            f.bVar2 = b((0) != 0)
            218
        }
        220 -> {
            f.bVar4 = b((b((f.dVar40) < (DAT_0012ce18))) != 0)
            219
        }
        221 -> {
            if ((b(((f.bVar2) != 0) && ((run { run { f.bVar4 = b((0) != 0); b((0) != 0) }; b(((b(!((b((f.dVar40).isNaN())) != 0))) != 0) && ((b(!((b((DAT_0012ce18).isNaN())) != 0))) != 0)) }) != 0))) != 0) 220 else 219
        }
        222 -> {
            f.bVar4 = b((0) != 0)
            221
        }
        223 -> {
            f.bVar2 = b((b((f.fVar13) < (3.5))) != 0)
            222
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep7(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        224 -> {
            if ((b(((b((f.fVar31) < (3.5))) != 0) && ((run { run { f.bVar2 = b((0) != 0); b((0) != 0) }; b(!((b((f.fVar13).isNaN())) != 0)) }) != 0))) != 0) 223 else 222
        }
        225 -> {
            f.bVar2 = b((0) != 0)
            224
        }
        226 -> {
            if ((b(((b((f.param_16) < (3.5))) != 0) && ((b((((f.dVar51) + (f.dVar40))) < (3.5))) != 0))) != 0) 225 else 215
        }
        227 -> {
            f.dVar51 = ((f.dVar50) * (0.75))
            226
        }
        228 -> {
            30
        }
        229 -> {
            f.fVar31 = f32(0.75)
            228
        }
        230 -> {
            f.bVar2 = b((b((f.dVar43) < (DAT_0012ce18))) != 0)
            229
        }
        231 -> {
            if ((b(((f.bVar4) != 0) && ((run { run { f.bVar2 = b((0) != 0); b((0) != 0) }; b(((b(!((b((f.dVar43).isNaN())) != 0))) != 0) && ((b(!((b((DAT_0012ce18).isNaN())) != 0))) != 0)) }) != 0))) != 0) 230 else 229
        }
        232 -> {
            f.bVar2 = b((0) != 0)
            231
        }
        233 -> {
            f.bVar4 = b((b((f.dVar40) < (DAT_0012ce18))) != 0)
            232
        }
        234 -> {
            if ((b(((f.bVar2) != 0) && ((run { run { f.bVar4 = b((0) != 0); b((0) != 0) }; b(((b(!((b((f.dVar40).isNaN())) != 0))) != 0) && ((b(!((b((DAT_0012ce18).isNaN())) != 0))) != 0)) }) != 0))) != 0) 233 else 232
        }
        235 -> {
            f.bVar4 = b((0) != 0)
            234
        }
        236 -> {
            f.bVar2 = b((b((f.fVar13) < (3.5))) != 0)
            235
        }
        237 -> {
            if ((b(((b((f.fVar31) < (3.5))) != 0) && ((run { run { f.bVar2 = b((0) != 0); b((0) != 0) }; b(!((b((f.fVar13).isNaN())) != 0)) }) != 0))) != 0) 236 else 235
        }
        238 -> {
            f.bVar2 = b((0) != 0)
            237
        }
        239 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        240 -> {
            if ((b((f.dVar39) < (2.8))) != 0) 239 else 238
        }
        241 -> {
            if ((b(((b((f.fVar13) < (3.9))) != 0) && ((b(((b((f.fVar31) < (3.9))) != 0) && ((b((((f.fVar38) + (f.param_5))) < (3.9))) != 0))) != 0))) != 0) 240 else 227
        }
        242 -> {
            if ((b(((b(((b((DAT_0012cca8) <= (f.dVar44))) != 0) || ((b(((b(((b((DAT_0012cca8) <= (f.dVar40))) != 0) || ((b((f.param_22) <= (7.5))) != 0))) != 0) || ((b((f.param_23) <= (7.5))) != 0))) != 0))) != 0) || ((b(((b((DAT_0012cca8) <= (f.dVar43))) != 0) || ((b((f.fVar38) <= (2.0))) != 0))) != 0))) != 0) 241 else 38
        }
        243 -> {
            27
        }
        244 -> {
            if ((b((4.5) <= (f.fVar13))) != 0) 243 else 38
        }
        245 -> {
            if ((b(((b(((b(((b((3.9) <= (f.dVar40))) != 0) || ((b(((b((2.8) <= (f.dVar44))) != 0) || ((b((f.fVar22) <= (DAT_0012ce08))) != 0))) != 0))) != 0) || ((b((3.5) <= (f.param_16))) != 0))) != 0) || ((b(((b((f.param_23) <= (7.0))) != 0) || ((b((f.fVar13) <= (3.8))) != 0))) != 0))) != 0) 242 else 244
        }
        246 -> {
            27
        }
        247 -> {
            if ((b(((b((4.5) <= (f.fVar13))) != 0) || ((b((f.dVar40) < (3.3))) != 0))) != 0) 246 else 38
        }
        248 -> {
            if ((b(((b(((b(((b(((b((3.9) <= (f.dVar40))) != 0) || ((b((2.8) <= (f.dVar43))) != 0))) != 0) || ((b((f.fVar11) <= (DAT_0012ce08))) != 0))) != 0) || ((b((3.5) <= (f.param_16))) != 0))) != 0) || ((b(((b((f.param_23) <= (7.0))) != 0) || ((b((f.fVar13) <= (3.8))) != 0))) != 0))) != 0) 245 else 247
        }
        249 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        250 -> {
            if ((b((((((f.dVar50) + (0.3))) - (f.param_15))) <= (0.5))) != 0) 249 else 248
        }
        251 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        252 -> {
            if ((b((f.param_14) < (0x241))) != 0) 251 else 250
        }
        253 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        254 -> {
            if ((b((1) < (f.bVar8))) != 0) 253 else 252
        }
        255 -> {
            f.result = f32(((f.fVar38) * (f.fVar31)))
            C_DONE
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep8(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        256 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        257 -> {
            if ((f.bVar2) != 0) 256 else 255
        }
        258 -> {
            f.fVar31 = f32(0.5)
            30
        }
        259 -> {
            f.bVar2 = b((b((f.dVar40) < (2.8))) != 0)
            29
        }
        260 -> {
            if ((b(((b(((b(!((f.bVar5) != 0))) != 0) && ((b((f.bVar3) == (f.bVar7))) != 0))) != 0) && ((run { run { f.bVar2 = b((0) != 0); b((0) != 0) }; b(!((b((f.dVar40).isNaN())) != 0)) }) != 0))) != 0) 259 else 29
        }
        261 -> {
            f.bVar2 = b((0) != 0)
            260
        }
        262 -> {
            f.bVar7 = b((0) != 0)
            261
        }
        263 -> {
            f.bVar5 = b((b((f.param_4) == (f.param_3))) != 0)
            262
        }
        264 -> {
            f.bVar3 = b((b((f.param_4) < (f.param_3))) != 0)
            263
        }
        265 -> {
            if ((b(((b(!((b((f.param_4).isNaN())) != 0))) != 0) && ((b(!((b((f.param_3).isNaN())) != 0))) != 0))) != 0) 264 else 261
        }
        266 -> {
            f.bVar7 = b((1) != 0)
            265
        }
        267 -> {
            f.bVar5 = b((0) != 0)
            266
        }
        268 -> {
            f.bVar3 = b((0) != 0)
            267
        }
        269 -> {
            if ((b(((b(!((f.bVar4) != 0))) != 0) && ((b((f.bVar2) == (f.bVar6))) != 0))) != 0) 268 else 261
        }
        270 -> {
            f.bVar7 = b((0) != 0)
            269
        }
        271 -> {
            f.bVar5 = b((1) != 0)
            270
        }
        272 -> {
            f.bVar3 = b((0) != 0)
            271
        }
        273 -> {
            f.bVar6 = b((0) != 0)
            272
        }
        274 -> {
            f.bVar4 = b((b((f.param_5) == (f.param_4))) != 0)
            273
        }
        275 -> {
            f.bVar2 = b((b((f.param_5) < (f.param_4))) != 0)
            274
        }
        276 -> {
            if ((b(((b(!((b((f.param_5).isNaN())) != 0))) != 0) && ((b(!((b((f.param_4).isNaN())) != 0))) != 0))) != 0) 275 else 272
        }
        277 -> {
            f.bVar6 = b((1) != 0)
            276
        }
        278 -> {
            f.bVar4 = b((0) != 0)
            277
        }
        279 -> {
            f.bVar2 = b((0) != 0)
            278
        }
        280 -> {
            if ((b((f.fVar13) < (3.5))) != 0) 279 else 272
        }
        281 -> {
            f.bVar6 = b((0) != 0)
            280
        }
        282 -> {
            f.bVar4 = b((1) != 0)
            281
        }
        283 -> {
            f.bVar2 = b((0) != 0)
            282
        }
        284 -> {
            if ((b(((b(((b(((b((3.5) < (f.param_16))) != 0) && ((b((48.0) <= (f.param_20))) != 0))) != 0) && ((b(((b((f.dVar40) < (DAT_0012cde0))) != 0) || ((b(((b((f.dVar43) < (DAT_0012cde0))) != 0) || ((b((f.dVar44) < (DAT_0012cde0))) != 0))) != 0))) != 0))) != 0) && ((b(((b((8.5) < (f.param_21))) != 0) && ((b(((b((6.0) < (f.param_22))) != 0) || ((b(((b((6.0) < (f.param_23))) != 0) && ((b(((b((1.0) < (f.fVar20))) != 0) || ((b((1.0) < (f.fVar19))) != 0))) != 0))) != 0))) != 0))) != 0))) != 0) 283 else 254
        }
        285 -> {
            26
        }
        286 -> {
            if ((b(((b(((b(((b((f.param_20) < (45.0))) != 0) && ((b((f.param_16) < (2.5))) != 0))) != 0) && ((b(((b((2.0) < (f.param_16))) != 0) && ((b(((b((0.5) < (f.fVar42))) != 0) && ((b((1.0) < (f.fVar38))) != 0))) != 0))) != 0))) != 0) && ((b(((b((9.0) < (f.param_22))) != 0) || ((b((9.0) < (f.param_23))) != 0))) != 0))) != 0) 285 else 284
        }
        287 -> {
            39
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep9(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        288 -> {
            f.fVar31 = f32(0.0)
            287
        }
        289 -> {
            38
        }
        290 -> {
            if ((b((1.5) <= (f.param_3))) != 0) 289 else 28
        }
        291 -> {
            if ((b(((b(((b(((b((f.param_20) < (42.0))) != 0) && ((b(((b((0.85) < (f.dVar24))) != 0) && ((b((10.0) < (f.param_23))) != 0))) != 0))) != 0) && ((b((f.param_16) < (3.0))) != 0))) != 0) && ((b(((b(((b((10.0) < (f.param_22))) != 0) && ((b((2.0) < (f.param_16))) != 0))) != 0) && ((b((0.5) < (f.fVar38))) != 0))) != 0))) != 0) 290 else 286
        }
        292 -> {
            if ((b(((b(((b(((b((DAT_0012cde8) < (f.dVar39))) != 0) && ((b((2.5) < (f.fVar42))) != 0))) != 0) && ((b(((b((f.param_20) < (42.0))) != 0) && ((b(((b((0.3) < (f.dVar50))) != 0) && ((b(((b((9.0) < (f.param_22))) != 0) || ((b((9.0) < (f.param_23))) != 0))) != 0))) != 0))) != 0))) != 0) || ((b(((b((f.param_20) < (39.0))) != 0) && ((b(((b(((b(((b((DAT_0012ce38) < (f.dVar24))) != 0) && ((b((0.3) < (f.dVar50))) != 0))) != 0) && ((b((f.dVar39) < (DAT_0012cdf8))) != 0))) != 0) && ((b(((b((DAT_0012cde8) < (f.dVar39))) != 0) && ((b((7.0) < (f.param_22))) != 0))) != 0))) != 0))) != 0))) != 0) 26 else 291
        }
        293 -> {
            38
        }
        294 -> {
            if ((b(((b(((b(((b(((b((f.param_20) < (48.0))) != 0) && ((b((f.param_16) < (4.5))) != 0))) != 0) && ((b((7.0) < (f.param_23))) != 0))) != 0) && ((b(((b((f.param_30) < (60.0))) != 0) && ((b((f.param_29) < (4.6))) != 0))) != 0))) != 0) && ((b(((b((3.0) < (f.param_16))) != 0) && ((b((DAT_0012ce08) < (f.dVar50))) != 0))) != 0))) != 0) 293 else 292
        }
        295 -> {
            27
        }
        296 -> {
            23
        }
        297 -> {
            if ((b(((b((DAT_0012cde0) <= (f.dVar39))) != 0) || ((b(((b((f.dVar40) <= (2.4))) != 0) || ((b((f.dVar24) <= (1.2))) != 0))) != 0))) != 0) 296 else 295
        }
        298 -> {
            f.result = f32(((f.fVar38) * (0.5)))
            C_DONE
        }
        299 -> {
            24
        }
        300 -> {
            if ((b(((b((((f.dVar50) + (f.dVar40))) < (3.5))) != 0) && ((b((((f.dVar50) + (f.dVar43))) < (3.9))) != 0))) != 0) 299 else 23
        }
        301 -> {
            f.dVar50 = ((f.dVar50) * (0.75))
            300
        }
        302 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        303 -> {
            if ((b(((b((f.fVar13) < (3.9))) != 0) && ((b(((b((42.0) < (f.param_20))) != 0) && ((b((f.fVar31) < (3.9))) != 0))) != 0))) != 0) 302 else 301
        }
        304 -> {
            if ((b(((b((f.dVar40) < (2.8))) != 0) || ((b((f.dVar43) < (2.8))) != 0))) != 0) 303 else 297
        }
        305 -> {
            24
        }
        306 -> {
            f.result = f32(((f.fVar38) * (0.5)))
            C_DONE
        }
        307 -> {
            if ((b(((b(((b((3.9) <= (((f.dVar50) + (f.dVar44))))) != 0) || ((b((3.9) <= (((f.dVar50) + (f.dVar40))))) != 0))) != 0) || ((b((3.9) <= (((f.dVar50) + (f.dVar43))))) != 0))) != 0) 306 else 305
        }
        308 -> {
            f.dVar50 = ((f.dVar50) * (0.75))
            307
        }
        309 -> {
            if ((b(((b(((b((DAT_0012cde0) <= (f.dVar39))) != 0) || ((b((f.dVar40) <= (2.4))) != 0))) != 0) || ((b((f.dVar24) <= (1.2))) != 0))) != 0) 308 else 295
        }
        310 -> {
            39
        }
        311 -> {
            f.fVar31 = f32(0.75)
            310
        }
        312 -> {
            f.result = f32(f32(f.dVar50))
            C_DONE
        }
        313 -> {
            if ((b(((b(((b((3.9) <= (((f.dVar50) + (f.dVar44))))) != 0) || ((b((3.5) <= (((f.dVar50) + (f.dVar40))))) != 0))) != 0) || ((b((3.9) <= (((f.dVar50) + (f.dVar43))))) != 0))) != 0) 24 else 311
        }
        314 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        315 -> {
            if ((b(((b(((b((((f.dVar50) + (f.dVar44))) < (DAT_0012cde0))) != 0) && ((b((((f.dVar50) + (f.dVar40))) < (3.0))) != 0))) != 0) && ((b((((f.dVar50) + (f.dVar43))) < (DAT_0012cde0))) != 0))) != 0) 314 else 313
        }
        316 -> {
            f.dVar50 = ((f.dVar50) * (0.5))
            315
        }
        317 -> {
            if ((b(((b(((b((f.param_3) < (2.5))) != 0) || ((b((f.param_4) < (2.5))) != 0))) != 0) || ((b((f.param_5) < (2.5))) != 0))) != 0) 316 else 309
        }
        318 -> {
            if ((b((f.param_14) < (0x240))) != 0) 304 else 317
        }
        319 -> {
            25
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep10(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        320 -> {
            if ((b(((b(((b(((b((60.0) <= (f.param_30))) != 0) || ((b(((b((10.0) <= (f.param_19))) != 0) && ((b((54.0) <= (f.param_30))) != 0))) != 0))) != 0) || ((b((f.dVar39) <= (DAT_0012ce10))) != 0))) != 0) || ((b((f.dVar50) <= (DAT_0012ccb8))) != 0))) != 0) 319 else 318
        }
        321 -> {
            if ((b(((b((f.dVar39) < (3.9))) != 0) && ((b((6.5) < (f.param_23))) != 0))) != 0) 320 else 25
        }
        322 -> {
            38
        }
        323 -> {
            24
        }
        324 -> {
            if ((b(((b((48.0) < (f.param_20))) != 0) && ((run { run { f.dVar50 = ((f.dVar50) * (0.75)); ((f.dVar50) * (0.75)) }; b((((f.dVar50) + (f.dVar40))) < (3.9)) }) != 0))) != 0) 323 else 322
        }
        325 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        326 -> {
            if ((b((f.fVar13) <= (3.5))) != 0) 325 else 324
        }
        327 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        328 -> {
            if ((b(((b((f.param_22) <= (7.0))) != 0) && ((b((f.param_23) <= (7.0))) != 0))) != 0) 327 else 326
        }
        329 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        330 -> {
            if ((b((f.dVar24) <= (DAT_0012cc80))) != 0) 329 else 328
        }
        331 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        332 -> {
            if ((b(((b((3.9) <= (f.dVar43))) != 0) && ((b(((b(((b((3.9) <= (f.dVar40))) != 0) && ((b((DAT_0012cde0) <= (f.dVar39))) != 0))) != 0) && ((b((DAT_0012cca0) <= (f.dVar39))) != 0))) != 0))) != 0) 331 else 330
        }
        333 -> {
            if ((b(((b((0x59f) < (f.param_14))) != 0) || ((b(((b(((b(((b((3.9) <= (f.dVar43))) != 0) && ((b((3.9) <= (f.dVar40))) != 0))) != 0) && ((b(((b((DAT_0012cde0) <= (f.dVar39))) != 0) && ((b((DAT_0012cca0) <= (f.dVar39))) != 0))) != 0))) != 0) || ((b(((b(((b((f.param_22) <= (7.0))) != 0) && ((b((f.param_23) <= (7.0))) != 0))) != 0) || ((b((f.fVar13) <= (3.0))) != 0))) != 0))) != 0))) != 0) 332 else 322
        }
        334 -> {
            35
        }
        335 -> {
            f.fVar31 = f32(((f.fVar38) * (0.5)))
            334
        }
        336 -> {
            f.bVar3 = b((0) != 0)
            335
        }
        337 -> {
            f.bVar6 = b((b((f.dVar24) == (DAT_0012cc80))) != 0)
            336
        }
        338 -> {
            f.bVar2 = b((b((f.dVar24) < (DAT_0012cc80))) != 0)
            337
        }
        339 -> {
            if ((b(((b(!((b((f.dVar24).isNaN())) != 0))) != 0) && ((b(!((b((DAT_0012cc80).isNaN())) != 0))) != 0))) != 0) 338 else 335
        }
        340 -> {
            f.bVar3 = b((1) != 0)
            339
        }
        341 -> {
            f.bVar6 = b((0) != 0)
            340
        }
        342 -> {
            f.bVar2 = b((0) != 0)
            341
        }
        343 -> {
            if ((b((f.param_20) < (42.0))) != 0) 342 else 335
        }
        344 -> {
            f.bVar3 = b((0) != 0)
            343
        }
        345 -> {
            f.bVar6 = b((1) != 0)
            344
        }
        346 -> {
            f.bVar2 = b((0) != 0)
            345
        }
        347 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        348 -> {
            if ((b((f.fVar13) <= (3.5))) != 0) 347 else 346
        }
        349 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        350 -> {
            if ((b(((b((f.param_22) <= (7.0))) != 0) && ((b((f.param_23) <= (7.0))) != 0))) != 0) 349 else 348
        }
        351 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep11(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        352 -> {
            if ((b(((b(((b(((b((3.9) <= (f.dVar43))) != 0) && ((b((3.9) <= (f.dVar40))) != 0))) != 0) && ((b((DAT_0012cde0) <= (f.dVar39))) != 0))) != 0) && ((b((DAT_0012cca0) <= (f.dVar39))) != 0))) != 0) 351 else 350
        }
        353 -> {
            if ((b(((b(((b((f.dVar44) < (((f.param_11) - (f.param_5))))) != 0) || ((b((f.dVar44) < (((f.param_10) - (f.param_4))))) != 0))) != 0) || ((b((f.dVar44) < (((f.param_9) - (f.param_3))))) != 0))) != 0) 352 else 333
        }
        354 -> {
            f.dVar44 = ((f.dVar24) + (0.75))
            353
        }
        355 -> {
            if ((b(((b(((b(((b(((b((f.param_16) < (3.5))) != 0) && ((b((DAT_0012ce08) < (f.dVar50))) != 0))) != 0) && ((b((0x360) < (f.param_14))) != 0))) != 0) && ((b(((b((1.5) < (f.fVar42))) != 0) && ((b(((b((f.param_3) < (3.5))) != 0) || ((b((f.param_4) < (3.5))) != 0))) != 0))) != 0))) != 0) && ((b((3.9) < (f.fVar13))) != 0))) != 0) 354 else 321
        }
        356 -> {
            25
        }
        357 -> {
            if ((b((60.0) <= (f.param_20))) != 0) 356 else 355
        }
        358 -> {
            f.fVar31 = f32(((f.fVar38) + (f.param_4)))
            357
        }
        359 -> {
            f.fVar13 = f32(((f.fVar38) + (f.param_3)))
            358
        }
        360 -> {
            f.dVar24 = f.fVar42
            359
        }
        361 -> {
            f.dVar50 = f.fVar38
            360
        }
        362 -> {
            38
        }
        363 -> {
            35
        }
        364 -> {
            f.fVar31 = f32(((f.fVar38) * (0.5)))
            363
        }
        365 -> {
            f.bVar3 = b((0) != 0)
            364
        }
        366 -> {
            f.bVar6 = b((b((f.fVar42) == (0.5))) != 0)
            365
        }
        367 -> {
            f.bVar2 = b((b((f.fVar42) < (0.5))) != 0)
            366
        }
        368 -> {
            if ((b(!((b((f.fVar42).isNaN())) != 0))) != 0) 367 else 364
        }
        369 -> {
            f.bVar3 = b((1) != 0)
            368
        }
        370 -> {
            f.bVar6 = b((0) != 0)
            369
        }
        371 -> {
            f.bVar2 = b((0) != 0)
            370
        }
        372 -> {
            if ((f.bVar4) != 0) 371 else 364
        }
        373 -> {
            f.bVar3 = b((0) != 0)
            372
        }
        374 -> {
            f.bVar6 = b((1) != 0)
            373
        }
        375 -> {
            f.bVar2 = b((0) != 0)
            374
        }
        376 -> {
            f.bVar4 = b((b((f.dVar40) < (3.3))) != 0)
            375
        }
        377 -> {
            if ((b(((b(!((f.bVar2) != 0))) != 0) && ((run { run { f.bVar4 = b((0) != 0); b((0) != 0) }; b(!((b((f.dVar40).isNaN())) != 0)) }) != 0))) != 0) 376 else 375
        }
        378 -> {
            f.bVar4 = b((1) != 0)
            377
        }
        379 -> {
            f.bVar2 = b((b((f.dVar43) < (3.3))) != 0)
            378
        }
        380 -> {
            if ((b(((b((3.3) <= (f.dVar44))) != 0) && ((run { run { f.bVar2 = b((0) != 0); b((0) != 0) }; b(!((b((f.dVar43).isNaN())) != 0)) }) != 0))) != 0) 379 else 378
        }
        381 -> {
            f.bVar2 = b((1) != 0)
            380
        }
        382 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        383 -> {
            if ((b(((b(((b((f.fVar10) <= (DAT_0012ce08))) != 0) && ((b((kotlin.math.abs(((f.param_5) - (f.param_3)))) <= (DAT_0012ce08))) != 0))) != 0) && ((b((f.fVar21) <= (DAT_0012ce08))) != 0))) != 0) 382 else 381
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep12(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        384 -> {
            f.result = f32(((f.fVar38) * (0.5)))
            C_DONE
        }
        385 -> {
            if ((b(((b(((b((f.fVar15) < (0.0))) != 0) || ((b((f.fVar13) < (0.0))) != 0))) != 0) || ((b((f.fVar14) < (0.0))) != 0))) != 0) 384 else 383
        }
        386 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        387 -> {
            if ((b(((b(((b((f.param_6) < (f.param_7))) != 0) && ((b((f.param_7) < (f.param_8))) != 0))) != 0) && ((b(((b((0.0) < (f.fVar16))) != 0) && ((b(((b((0.0) < (f.fVar17))) != 0) && ((b((0.0) < (f.fVar18))) != 0))) != 0))) != 0))) != 0) 386 else 385
        }
        388 -> {
            f.result = f32(f.fVar38)
            C_DONE
        }
        389 -> {
            if ((b(((b(((b((6.0) < (f.param_3))) != 0) && ((b((6.0) < (f.param_4))) != 0))) != 0) && ((b((6.0) < (f.param_5))) != 0))) != 0) 388 else 387
        }
        390 -> {
            if ((b(((b(((b((0.0) < (f.fVar15))) != 0) && ((b((0.0) < (f.fVar13))) != 0))) != 0) && ((b((0.0) < (f.fVar14))) != 0))) != 0) 389 else 362
        }
        391 -> {
            if ((b(((b(((b(((b((1.0) < (f.fVar38))) != 0) && ((b((f.dVar40) < (3.9))) != 0))) != 0) && ((b((f.param_20) < (48.0))) != 0))) != 0) && ((b(((b(((b((4.5) < (f.param_16))) != 0) && ((b(((b((DAT_0012ce08) < (f.dVar48))) != 0) || ((b(((b((DAT_0012ce08) < (f.dVar34))) != 0) || ((b((DAT_0012ce08) < (f.dVar30))) != 0))) != 0))) != 0))) != 0) && ((b(((b((0x240) < (f.param_14))) != 0) && ((b((3.5) < (f.fVar35))) != 0))) != 0))) != 0))) != 0) 390 else 361
        }
        392 -> {
            22
        }
        393 -> {
            21
        }
        394 -> {
            if ((b(((b((4.5) <= (f.fVar31))) != 0) && ((b((3.9) <= (((((f.dVar50) * (0.5))) + (f.dVar40))))) != 0))) != 0) 393 else 392
        }
        395 -> {
            if ((b(((b(((b((f.dVar40) < (3.9))) != 0) && ((b(((b(((b((f.dVar44) < (2.8))) != 0) && ((b((DAT_0012ce08) < (f.fVar22))) != 0))) != 0) && ((b(((b((f.param_16) < (3.5))) != 0) && ((b((7.0) < (f.param_23))) != 0))) != 0))) != 0))) != 0) && ((b(((b((3.8) < (f.fVar31))) != 0) || ((b(((b((1.5) < (f.fVar42))) != 0) && ((b((3.5) < (f.fVar31))) != 0))) != 0))) != 0))) != 0) 394 else 391
        }
        396 -> {
            f.fVar38 = f32(((f.fVar38) * (f.fVar31)))
            391
        }
        397 -> {
            f.fVar31 = f32(0.25)
            396
        }
        398 -> {
            f.fVar31 = f32(0.5)
            396
        }
        399 -> {
            if ((b(((b(((b((4.5) <= (f.fVar31))) != 0) && ((b((3.9) <= (((((f.dVar50) * (0.5))) + (f.dVar40))))) != 0))) != 0) || ((b(((b((f.dVar40) < (3.3))) != 0) && ((b((3.9) < (((((f.dVar50) * (0.5))) + (f.dVar40))))) != 0))) != 0))) != 0) 21 else 22
        }
        400 -> {
            if ((b(((b(((b(((b(((b(((b((3.9) <= (f.dVar40))) != 0) || ((b((2.8) <= (f.dVar43))) != 0))) != 0) || ((b((f.fVar11) <= (DAT_0012ce08))) != 0))) != 0) || ((b((3.5) <= (f.param_16))) != 0))) != 0) || ((b((f.param_23) <= (7.0))) != 0))) != 0) || ((b(((b((f.fVar31) <= (3.8))) != 0) && ((b(((b((f.fVar42) <= (1.5))) != 0) || ((b((f.fVar31) <= (3.5))) != 0))) != 0))) != 0))) != 0) 395 else 399
        }
        401 -> {
            f.dVar50 = f.fVar38
            400
        }
        402 -> {
            f.fVar31 = f32(((f.fVar38) + (f.param_3)))
            401
        }
        403 -> {
            f.bVar8 = 1
            20
        }
        404 -> {
            f.bVar8 = 1
            20
        }
        405 -> {
            if ((b(((b(!((f.bVar5) != 0))) != 0) && ((b((f.bVar3) == (f.bVar7))) != 0))) != 0) 404 else 20
        }
        406 -> {
            f.bVar7 = b((0) != 0)
            405
        }
        407 -> {
            f.bVar5 = b((b((f.fVar42) == (1.0))) != 0)
            406
        }
        408 -> {
            f.bVar3 = b((b((f.fVar42) < (1.0))) != 0)
            407
        }
        409 -> {
            if ((b(!((b((f.fVar42).isNaN())) != 0))) != 0) 408 else 405
        }
        410 -> {
            f.bVar7 = b((1) != 0)
            409
        }
        411 -> {
            f.bVar5 = b((0) != 0)
            410
        }
        412 -> {
            f.bVar3 = b((0) != 0)
            411
        }
        413 -> {
            if ((b(((b(!((f.bVar4) != 0))) != 0) && ((b((f.bVar2) == (f.bVar6))) != 0))) != 0) 412 else 405
        }
        414 -> {
            f.bVar7 = b((0) != 0)
            413
        }
        415 -> {
            f.bVar5 = b((1) != 0)
            414
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep13(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        416 -> {
            f.bVar3 = b((0) != 0)
            415
        }
        417 -> {
            f.bVar6 = b((0) != 0)
            416
        }
        418 -> {
            f.bVar4 = b((b((f.param_19) == (10.0))) != 0)
            417
        }
        419 -> {
            f.bVar2 = b((b((f.param_19) < (10.0))) != 0)
            418
        }
        420 -> {
            if ((b(!((b((f.param_19).isNaN())) != 0))) != 0) 419 else 416
        }
        421 -> {
            f.bVar6 = b((1) != 0)
            420
        }
        422 -> {
            f.bVar4 = b((0) != 0)
            421
        }
        423 -> {
            f.bVar2 = b((0) != 0)
            422
        }
        424 -> {
            if ((b((6.5) < (f.param_23))) != 0) 423 else 416
        }
        425 -> {
            f.bVar6 = b((0) != 0)
            424
        }
        426 -> {
            f.bVar4 = b((1) != 0)
            425
        }
        427 -> {
            f.bVar2 = b((0) != 0)
            426
        }
        428 -> {
            if ((b(((b(((b(((b(((b((f.param_3) < (3.5))) != 0) && ((b((3.9) < (f.dVar39))) != 0))) != 0) && ((b(((b((0.7) < (f.fVar10))) != 0) || ((b((0.7) < (f.fVar19))) != 0))) != 0))) != 0) && ((b(((b((0.35) < (f.fVar37))) != 0) && ((b((f.param_20) < (48.0))) != 0))) != 0))) != 0) && ((b((6.5) < (f.param_22))) != 0))) != 0) 427 else 20
        }
        429 -> {
            20
        }
        430 -> {
            if ((b((f.bVar8) < (2))) != 0) 429 else 428
        }
        431 -> {
            19
        }
        432 -> {
            if ((b(((b(((b((2.5) < (f.param_3))) != 0) && ((b((DAT_0012ce30) < (f.dVar26))) != 0))) != 0) && ((b((6.0) < (f.param_23))) != 0))) != 0) 431 else 428
        }
        433 -> {
            if ((b(((b(((b(((b((f.param_16) <= (4.0))) != 0) || ((b((f.bVar8) < (2))) != 0))) != 0) || ((b(((b((DAT_0012cde0) <= (f.dVar40))) != 0) && ((b(((b((DAT_0012cde0) <= (f.dVar43))) != 0) && ((b((DAT_0012cde0) <= (f.dVar44))) != 0))) != 0))) != 0))) != 0) || ((b(((b(((b((f.fVar10) <= (DAT_0012ce08))) != 0) && ((b((f.fVar19) <= (DAT_0012ce08))) != 0))) != 0) || ((b(((b((DAT_0012cdf0) <= (f.fVar37))) != 0) || ((b((f.param_20) <= (60.0))) != 0))) != 0))) != 0))) != 0) 430 else 432
        }
        434 -> {
            if ((b(((b(((b(((b((f.dVar40) < (3.9))) != 0) && ((b((1) < (f.bVar8))) != 0))) != 0) && ((b(((b(((b((0.7) < (f.fVar11))) != 0) && ((b(((b(((b((f.param_4) < (2.5))) != 0) && ((b((0.7) < (f.fVar32))) != 0))) != 0) && ((b((f.dVar39) < (DAT_0012cdf8))) != 0))) != 0))) != 0) || ((b(((b(((b((0.7) < (f.fVar12))) != 0) && ((b((f.param_5) < (2.5))) != 0))) != 0) && ((b((0.7) < (f.fVar22))) != 0))) != 0))) != 0))) != 0) || ((b(((b(((b((f.param_3) < (3.0))) != 0) && ((b((1) < (f.bVar8))) != 0))) != 0) && ((b(((b((DAT_0012ce08) < (f.fVar20))) != 0) && ((b(((b(((b((f.param_4) < (2.5))) != 0) && ((b((DAT_0012ce08) < (((f.param_5) - (f.param_3))))) != 0))) != 0) && ((b((f.fVar21) < (0.7))) != 0))) != 0))) != 0))) != 0))) != 0) 19 else 433
        }
        435 -> {
            f.bVar8 = ((f.bVar8) + (b(((b((f.fVar42) < (1.0))) != 0) && ((b(((b((f.dVar39) < (3.3))) != 0) && ((b(((b((60.0) < (f.param_20))) != 0) && ((b((f.param_21) < (12.0))) != 0))) != 0))) != 0))))
            434
        }
        436 -> {
            f.bVar8 = 0
            18
        }
        437 -> {
            f.bVar8 = 0
            18
        }
        438 -> {
            if ((b(!((f.bVar2) != 0))) != 0) 437 else 18
        }
        439 -> {
            f.bVar2 = b((b((f.fVar37) < (0.25))) != 0)
            438
        }
        440 -> {
            if ((b(((b((f.param_19) < (9.0))) != 0) && ((run { run { f.bVar2 = b((0) != 0); b((0) != 0) }; b(!((b((f.fVar37).isNaN())) != 0)) }) != 0))) != 0) 439 else 438
        }
        441 -> {
            f.bVar2 = b((0) != 0)
            440
        }
        442 -> {
            if ((b(((b(((b((DAT_0012ce20) < (f.dVar39))) != 0) && ((b(((b(((b((f.dVar39) < (DAT_0012cdf8))) != 0) && ((b((4.0) < (f.fVar35))) != 0))) != 0) && ((b(((b(((b((f.param_3) < (2.5))) != 0) || ((b((f.param_4) < (2.5))) != 0))) != 0) || ((b((f.param_5) < (2.5))) != 0))) != 0))) != 0))) != 0) && ((b(((b(((b((60.0) < (f.param_20))) != 0) && ((b((f.fVar42) < (1.2))) != 0))) != 0) && ((b((6.3) < (f.dVar28))) != 0))) != 0))) != 0) 441 else 18
        }
        443 -> {
            f.bVar8 = f.bVar9
            442
        }
        444 -> {
            17
        }
        445 -> {
            if ((b(((b(((b((f.param_16) < (3.0))) != 0) && ((b((f.dVar39) < (2.8))) != 0))) != 0) && ((b((1.2) < (f.fVar42))) != 0))) != 0) 444 else 443
        }
        446 -> {
            18
        }
        447 -> {
            if ((b(((b((f.dVar40) < (2.8))) != 0) || ((b((f.dVar43) < (2.8))) != 0))) != 0) 446 else 443
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep14(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        448 -> {
            f.bVar8 = 0
            447
        }
        449 -> {
            if ((b((f.param_16) < (3.0))) != 0) 17 else 443
        }
        450 -> {
            if ((b((f.fVar42) <= (1.5))) != 0) 445 else 449
        }
        451 -> {
            if ((b(((b(((b((60.0) < (f.param_20))) != 0) && ((b((6.5) < (f.param_22))) != 0))) != 0) && ((b((f.param_30) < (48.0))) != 0))) != 0) 450 else 443
        }
        452 -> {
            if ((b(((b(((b((f.param_4) < (2.5))) != 0) && ((b((((kotlin.math.abs(((f.param_3) - (f.param_5)))) + (DAT_0012ce28))) < (f.fVar19))) != 0))) != 0) || ((b(((b(((b((f.param_5) < (2.5))) != 0) && ((b((((f.fVar10) + (DAT_0012ce28))) < (f.fVar21))) != 0))) != 0) || ((b(((b((f.param_3) < (2.5))) != 0) && ((b((((f.fVar19) + (DAT_0012ce28))) < (kotlin.math.abs(((f.param_3) - (f.param_4)))))) != 0))) != 0))) != 0))) != 0) 436 else 451
        }
        453 -> {
            if ((b((1) < (f.bVar9))) != 0) 452 else 18
        }
        454 -> {
            f.bVar8 = f.bVar9
            453
        }
        455 -> {
            f.bVar9 = ((f.bVar9) + (1))
            454
        }
        456 -> {
            if ((b(((b(((b(((b(((b((f.param_5) < (3.5))) != 0) && ((b((0.3) < (f.dVar48))) != 0))) != 0) && ((b(((b((f.fVar42) <= (1.5))) != 0) || ((b(((b(((b((f.param_16) <= (2.5))) != 0) || ((b((2.8) <= (f.dVar44))) != 0))) != 0) || ((b((f.param_30) <= (60.0))) != 0))) != 0))) != 0))) != 0) && ((b(((b((f.dVar26) <= (DAT_0012cd18))) != 0) || ((b(((b(((b(((b((3.0) <= (f.param_16))) != 0) || ((b((f.dVar28) <= (DAT_0012cd18))) != 0))) != 0) || ((b(((b((2.8) <= (f.dVar40))) != 0) || ((b((f.param_30) <= (60.0))) != 0))) != 0))) != 0) && ((b(((b(((b(((b(((b((DAT_0012ce00) <= (f.param_16))) != 0) || ((b((f.dVar28) <= (DAT_0012cd18))) != 0))) != 0) || ((b((2.4) <= (f.dVar44))) != 0))) != 0) || ((b((72.0) <= (f.param_20))) != 0))) != 0) || ((b(((b((f.param_30) <= (60.0))) != 0) && ((b(((b((DAT_0012ce18) <= (f.dVar44))) != 0) || ((b((f.param_22) <= (7.0))) != 0))) != 0))) != 0))) != 0))) != 0))) != 0))) != 0) && ((b(((b(((b((f.param_16) <= (3.3))) != 0) || ((b((f.param_23) <= (9.0))) != 0))) != 0) && ((b(((b(((b(((b(((b((f.param_16) <= (DAT_0012ce00))) != 0) || ((b((f.param_20) <= (54.0))) != 0))) != 0) || ((b((1.2) <= (f.fVar42))) != 0))) != 0) || ((b(((b((f.param_23) <= (7.0))) != 0) || ((b((DAT_0012ce20) <= (f.dVar44))) != 0))) != 0))) != 0) || ((b((f.param_30) <= (56.0))) != 0))) != 0))) != 0))) != 0) 455 else 454
        }
        457 -> {
            f.dVar48 = f.fVar15
            456
        }
        458 -> {
            f.bVar9 = ((f.bVar9) + (1))
            457
        }
        459 -> {
            if ((b(((b(((b(((b(((b((f.param_4) < (3.5))) != 0) && ((b((0.3) < (f.dVar30))) != 0))) != 0) && ((b(((b((f.fVar42) <= (1.5))) != 0) || ((b(((b(((b((f.param_16) <= (2.5))) != 0) || ((b((2.8) <= (f.dVar43))) != 0))) != 0) || ((b((f.param_30) <= (60.0))) != 0))) != 0))) != 0))) != 0) && ((b(((b((f.dVar26) <= (DAT_0012cd18))) != 0) || ((b(((b(((b(((b((3.0) < (f.param_16))) != 0) || ((b((f.dVar28) <= (DAT_0012cd18))) != 0))) != 0) || ((b(((b((2.8) <= (f.dVar40))) != 0) || ((b((f.param_30) <= (60.0))) != 0))) != 0))) != 0) && ((b(((b(((b((f.dVar28) <= (DAT_0012cd18))) != 0) || ((b((f.param_16) <= (3.0))) != 0))) != 0) || ((b(((b((DAT_0012ce00) <= (f.param_16))) != 0) || ((b(((b(((b((2.4) <= (f.dVar43))) != 0) || ((b((72.0) <= (f.param_20))) != 0))) != 0) || ((b(((b((f.param_30) <= (60.0))) != 0) && ((b(((b((DAT_0012ce18) <= (f.dVar43))) != 0) || ((b((f.param_22) <= (7.0))) != 0))) != 0))) != 0))) != 0))) != 0))) != 0))) != 0))) != 0))) != 0) && ((b(((b(((b((f.param_16) <= (3.3))) != 0) || ((b((f.param_23) <= (9.0))) != 0))) != 0) && ((b(((b(((b(((b(((b((f.param_16) <= (DAT_0012ce00))) != 0) || ((b((f.param_20) <= (54.0))) != 0))) != 0) || ((b((1.2) <= (f.fVar42))) != 0))) != 0) || ((b(((b((f.param_23) <= (7.0))) != 0) || ((b((DAT_0012ce20) <= (f.dVar43))) != 0))) != 0))) != 0) || ((b((f.param_30) <= (56.0))) != 0))) != 0))) != 0))) != 0) 458 else 457
        }
        460 -> {
            f.dVar30 = f.fVar14
            459
        }
        461 -> {
            f.bVar9 = 0
            460
        }
        462 -> {
            f.bVar9 = 1
            460
        }
        463 -> {
            if ((b(((b(((b(((b(((b((1.5) < (f.fVar42))) != 0) && ((b(((b(((b((2.5) < (f.param_16))) != 0) && ((b((f.dVar40) < (2.8))) != 0))) != 0) && ((b((60.0) < (f.param_30))) != 0))) != 0))) != 0) || ((b(((b((DAT_0012cd18) < (f.dVar26))) != 0) && ((b(((b(((b(((b((f.param_16) <= (3.0))) != 0) && ((b((DAT_0012cd18) < (f.dVar28))) != 0))) != 0) && ((b(((b((f.dVar40) < (2.8))) != 0) && ((b((60.0) < (f.param_30))) != 0))) != 0))) != 0) || ((b(((b(((b((DAT_0012cd18) < (f.dVar28))) != 0) && ((b((3.0) < (f.param_16))) != 0))) != 0) && ((b(((b((f.param_16) < (DAT_0012ce00))) != 0) && ((b(((b(((b((f.dVar40) < (2.4))) != 0) && ((b((f.param_20) < (72.0))) != 0))) != 0) && ((b(((b((60.0) < (f.param_30))) != 0) || ((b(((b((f.dVar40) < (DAT_0012ce18))) != 0) && ((b((7.0) < (f.param_22))) != 0))) != 0))) != 0))) != 0))) != 0))) != 0))) != 0))) != 0))) != 0) || ((b(((b((3.3) < (f.param_16))) != 0) && ((b((9.0) < (f.param_23))) != 0))) != 0))) != 0) || ((b(((b(((b(((b(((b((DAT_0012ce00) < (f.param_16))) != 0) && ((b((54.0) < (f.param_20))) != 0))) != 0) && ((b((f.fVar42) < (1.2))) != 0))) != 0) && ((b(((b((7.0) < (f.param_23))) != 0) && ((b((f.dVar40) < (DAT_0012ce20))) != 0))) != 0))) != 0) && ((b((56.0) < (f.param_30))) != 0))) != 0))) != 0) 461 else 462
        }
        464 -> {
            if ((b(((b((f.param_3) < (3.5))) != 0) && ((b((0.3) < (f.dVar34))) != 0))) != 0) 463 else 460
        }
        465 -> {
            f.dVar28 = f.param_23
            464
        }
        466 -> {
            f.dVar34 = f.fVar13
            465
        }
        467 -> {
            f.dVar26 = f.param_22
            466
        }
        468 -> {
            f.bVar9 = 0
            467
        }
        469 -> {
            f.fVar38 = f32(((f.fVar35) - (f.param_16)))
            16
        }
        470 -> {
            if ((b((f.param_16) < (f.fVar47))) != 0) 469 else 16
        }
        471 -> {
            f.fVar38 = f32(f.fVar31)
            470
        }
        472 -> {
            6
        }
        473 -> {
            if ((b(((b((f.fVar27) < (0.5))) != 0) && ((b((DAT_0012cc40) < (f.fVar13))) != 0))) != 0) 472 else 5
        }
        474 -> {
            f.fVar47 = f32(f.param_3)
            473
        }
        475 -> {
            f.fVar31 = f32(f.fVar47)
            474
        }
        476 -> {
            f.fVar38 = f32(((f.fVar31) * (0.5)))
            16
        }
        477 -> {
            f.fVar38 = f32(((((f.fVar35) - (f.param_16))) * (0.5)))
            16
        }
        478 -> {
            if ((b((f.param_4) <= (f.param_16))) != 0) 476 else 477
        }
        479 -> {
            5
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep15(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        480 -> {
            if ((b(((b((f.fVar11) <= (0.5))) != 0) || ((b((0x35f) < (f.param_14))) != 0))) != 0) 479 else 478
        }
        481 -> {
            f.fVar47 = f32(f.param_4)
            480
        }
        482 -> {
            f.fVar38 = f32(((((((f.fVar25) - (f.fVar29))) - (f.param_16))) * (0.5)))
            16
        }
        483 -> {
            if ((b(((b((0.5) <= (f.fVar27))) != 0) || ((run { run { f.fVar29 = f32(f.param_4); f32(f.param_4) }; b((f.fVar14) <= (DAT_0012cc40)) }) != 0))) != 0) 481 else 6
        }
        484 -> {
            if ((b((f.param_3) <= (f.param_4))) != 0) 475 else 483
        }
        485 -> {
            if ((b(((b(((b((f.fVar46) < (0.5))) != 0) && ((b((1.0) < (f.param_4))) != 0))) != 0) && ((b((0.5) <= (f.fVar41))) != 0))) != 0) 484 else 16
        }
        486 -> {
            7
        }
        487 -> {
            if ((b((f.param_2) < (f.fVar35))) != 0) 486 else 16
        }
        488 -> {
            f.fVar31 = f32(f.param_3)
            487
        }
        489 -> {
            f.fVar47 = f32(f.param_2)
            488
        }
        490 -> {
            f.fVar38 = f32(((((((f.fVar31) - (f.param_16))) - (f.param_2))) / (3.0)))
            16
        }
        491 -> {
            14
        }
        492 -> {
            f.fVar31 = f32(((f.fVar31) - (f.param_2)))
            491
        }
        493 -> {
            if ((b((f.param_3) < (f.fVar35))) != 0) 492 else 490
        }
        494 -> {
            f.fVar31 = f32(((((f.fVar35) * (3.0))) - (f.param_3)))
            493
        }
        495 -> {
            6
        }
        496 -> {
            if ((b((f.fVar35) <= (f.param_2))) != 0) 495 else 494
        }
        497 -> {
            if ((b(((b((f.param_16) <= (1.0))) != 0) || ((b((0.5) <= (f.fVar27))) != 0))) != 0) 489 else 496
        }
        498 -> {
            if ((b(((b(((b((0.5) <= (f.fVar23))) != 0) || ((b((f.param_3) <= (1.0))) != 0))) != 0) || ((b((f.fVar33) < (0.5))) != 0))) != 0) 485 else 497
        }
        499 -> {
            f.fVar29 = f32(f.param_3)
            498
        }
        500 -> {
            f.fVar38 = f32(((((((f.fVar25) - (f.fVar31))) - (f.fVar47))) * (0.5)))
            16
        }
        501 -> {
            if ((b((((f.param_11) - (f.fVar35))) < (0.5))) != 0) 7 else 16
        }
        502 -> {
            f.fVar31 = f32(f.param_11)
            501
        }
        503 -> {
            f.fVar47 = f32(f.param_8)
            502
        }
        504 -> {
            f.fVar38 = f32(f.fVar31)
            16
        }
        505 -> {
            if ((b((b((f.iVar1) < (0))) == (f.bVar2))) != 0) 504 else 16
        }
        506 -> {
            f.fVar38 = f32(((f.fVar31) * (0.5)))
            505
        }
        507 -> {
            f.fVar31 = f32(((((((f.fVar25) - (f.param_8))) - (f.param_5))) * (0.5)))
            8
        }
        508 -> {
            f.iVar1 = ((f.param_14) + (-(0x360)))
            507
        }
        509 -> {
            f.bVar2 = b((b(sBorrow4(f.param_14, 0x360))) != 0)
            508
        }
        510 -> {
            if ((b(((b((f.param_13) <= (f.fVar49))) != 0) || ((b((0.5) <= (((f.param_5) - (f.fVar35))))) != 0))) != 0) 503 else 509
        }
        511 -> {
            if ((b(((b(((b((f.param_3) <= (f.param_5))) != 0) || ((b((f.param_4) <= (f.param_5))) != 0))) != 0) || ((b((0.5) <= (f.fVar29))) != 0))) != 0) 499 else 510
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep16(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        512 -> {
            f.fVar38 = f32(((f.fVar35) - (f.param_7)))
            16
        }
        513 -> {
            f.fVar38 = f32(f.fVar31)
            16
        }
        514 -> {
            if ((b((0x35f) < (f.param_14))) != 0) 513 else 16
        }
        515 -> {
            f.fVar38 = f32(((f.fVar31) * (0.5)))
            514
        }
        516 -> {
            f.fVar31 = f32(((((((f.fVar25) - (f.param_10))) - (f.param_7))) * (0.5)))
            515
        }
        517 -> {
            if ((b((0.5) <= (f.fVar36))) != 0) 512 else 516
        }
        518 -> {
            f.fVar38 = f32(f.fVar31)
            16
        }
        519 -> {
            if ((b(((f.bVar4) != 0) || ((b((f.bVar2) != (f.bVar6))) != 0))) != 0) 518 else 16
        }
        520 -> {
            f.fVar38 = f32(((f.fVar31) * (0.5)))
            519
        }
        521 -> {
            f.bVar6 = b((0) != 0)
            520
        }
        522 -> {
            f.bVar4 = b((b((f.fVar11) == (0.5))) != 0)
            521
        }
        523 -> {
            f.bVar2 = b((b((f.fVar11) < (0.5))) != 0)
            522
        }
        524 -> {
            if ((b(!((b((f.fVar11).isNaN())) != 0))) != 0) 523 else 520
        }
        525 -> {
            f.bVar6 = b((1) != 0)
            524
        }
        526 -> {
            f.bVar4 = b((0) != 0)
            525
        }
        527 -> {
            f.bVar2 = b((0) != 0)
            526
        }
        528 -> {
            if ((b((f.param_14) < (0x360))) != 0) 527 else 520
        }
        529 -> {
            f.bVar6 = b((0) != 0)
            528
        }
        530 -> {
            f.bVar4 = b((1) != 0)
            529
        }
        531 -> {
            f.bVar2 = b((0) != 0)
            530
        }
        532 -> {
            f.fVar31 = f32(((((((f.fVar25) - (f.param_7))) - (f.param_4))) * (0.5)))
            531
        }
        533 -> {
            if ((b((f.param_13) <= (f.fVar45))) != 0) 517 else 532
        }
        534 -> {
            f.fVar38 = f32(((((f.fVar31) - (f.param_16))) / (3.0)))
            16
        }
        535 -> {
            f.fVar31 = f32(((((((f.fVar35) * (3.0))) - (f.param_10))) - (f.param_7)))
            534
        }
        536 -> {
            9
        }
        537 -> {
            f.fVar31 = f32(((((f.fVar25) - (f.param_7))) - (f.param_16)))
            536
        }
        538 -> {
            if ((b((0.5) <= (f.fVar36))) != 0) 537 else 535
        }
        539 -> {
            f.fVar31 = f32(((((((f.fVar35) * (3.0))) - (f.param_7))) - (f.param_4)))
            534
        }
        540 -> {
            16
        }
        541 -> {
            f.fVar38 = f32(((f.fVar31) * (0.5)))
            540
        }
        542 -> {
            f.fVar31 = f32(((((((f.fVar25) - (f.param_7))) - (f.param_4))) * (0.5)))
            9
        }
        543 -> {
            if ((b((f.param_14) < (0x360))) != 0) 542 else 10
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep17(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        544 -> {
            if ((b((f.param_13) <= (f.fVar45))) != 0) 538 else 543
        }
        545 -> {
            if ((b(((b((f.param_4) <= (f.param_16))) != 0) || ((b((f.param_16) <= (1.0))) != 0))) != 0) 533 else 544
        }
        546 -> {
            f.fVar38 = f32(f.fVar31)
            16
        }
        547 -> {
            if ((b((0x47f) < (f.param_14))) != 0) 546 else 16
        }
        548 -> {
            f.fVar38 = f32(((f.fVar31) * (0.5)))
            547
        }
        549 -> {
            f.fVar31 = f32(((((((f.fVar25) - (f.param_8))) - (f.param_5))) * (0.5)))
            548
        }
        550 -> {
            if ((b(((b(((b(((b((f.param_4) <= (f.param_5))) != 0) || ((b((f.param_13) <= (f.fVar49))) != 0))) != 0) || ((b((f.param_7) <= (f.param_8))) != 0))) != 0) || ((b((0.5) <= (f.fVar29))) != 0))) != 0) 545 else 549
        }
        551 -> {
            if ((b(((b(((b((f.param_3) <= (f.param_4))) != 0) || ((b((0.5) <= (f.fVar41))) != 0))) != 0) || ((b((0.5) <= (f.fVar46))) != 0))) != 0) 511 else 550
        }
        552 -> {
            f.fVar38 = f32(((f.fVar35) - (f.param_6)))
            16
        }
        553 -> {
            f.fVar38 = f32(((((((f.fVar25) - (f.param_6))) - (f.param_2))) * (0.5)))
            16
        }
        554 -> {
            11
        }
        555 -> {
            if ((b((0.5) < (f.fVar11))) != 0) 554 else 16
        }
        556 -> {
            f.fVar38 = f32(((((((f.fVar25) - (f.param_3))) - (f.param_2))) * (0.5)))
            555
        }
        557 -> {
            if ((b((f.fVar35) <= (f.param_3))) != 0) 553 else 556
        }
        558 -> {
            if ((b((f.fVar35) <= (f.param_2))) != 0) 552 else 557
        }
        559 -> {
            f.fVar38 = f32(f.fVar31)
            16
        }
        560 -> {
            if ((b((0x35f) < (f.param_14))) != 0) 559 else 16
        }
        561 -> {
            f.fVar38 = f32(((f.fVar31) * (0.5)))
            560
        }
        562 -> {
            f.fVar31 = f32(((((((f.fVar25) - (f.param_6))) - (f.param_16))) * (0.5)))
            561
        }
        563 -> {
            f.fVar31 = f32(((((((((((f.fVar35) * (3.0))) - (f.param_6))) - (f.param_16))) - (f.param_2))) / (3.0)))
            561
        }
        564 -> {
            16
        }
        565 -> {
            f.fVar38 = f32(f.fVar31)
            564
        }
        566 -> {
            if ((b(((b((f.param_3) <= (f.param_16))) != 0) || ((b((0x35f) < (f.param_14))) != 0))) != 0) 565 else 564
        }
        567 -> {
            f.fVar38 = f32(((f.fVar31) * (0.5)))
            566
        }
        568 -> {
            f.fVar31 = f32(((((((((((f.fVar35) * (3.0))) - (f.param_3))) - (f.param_2))) - (f.param_16))) / (3.0)))
            567
        }
        569 -> {
            if ((b((f.param_3) < (f.fVar35))) != 0) 568 else 563
        }
        570 -> {
            if ((b((f.fVar35) <= (f.param_2))) != 0) 562 else 569
        }
        571 -> {
            if ((b(((b(((b((0.5) <= (f.fVar27))) != 0) || ((b((f.param_16) <= (1.0))) != 0))) != 0) || ((b((f.param_13) <= (f.fVar37))) != 0))) != 0) 558 else 570
        }
        572 -> {
            f.fVar38 = f32(((f.fVar38) * (0.5)))
            16
        }
        573 -> {
            if ((b((DAT_0012ce08) < (f.fVar22))) != 0) 11 else 16
        }
        574 -> {
            f.fVar38 = f32(((((((f.fVar25) - (f.param_8))) - (f.param_5))) * (0.5)))
            573
        }
        575 -> {
            f.fVar38 = f32(((((((f.fVar25) - (f.param_8))) - (f.param_5))) * (0.5)))
            16
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep18(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        576 -> {
            if ((b((f.param_14) < (0x480))) != 0) 574 else 575
        }
        577 -> {
            if ((b(((b(((b((0.5) <= (((f.param_5) - (f.fVar35))))) != 0) || ((b((f.param_13) <= (f.fVar49))) != 0))) != 0) || ((b(((b((f.param_6) <= (f.param_8))) != 0) || ((b((0.5) <= (f.fVar29))) != 0))) != 0))) != 0) 571 else 576
        }
        578 -> {
            f.fVar38 = f32(f.fVar31)
            16
        }
        579 -> {
            if ((b(((f.bVar4) != 0) || ((b((f.bVar2) != (f.bVar6))) != 0))) != 0) 578 else 16
        }
        580 -> {
            f.fVar38 = f32(((f.fVar31) * (0.5)))
            579
        }
        581 -> {
            f.bVar6 = b((0) != 0)
            580
        }
        582 -> {
            f.bVar4 = b((b((f.fVar11) == (0.5))) != 0)
            581
        }
        583 -> {
            f.bVar2 = b((b((f.fVar11) < (0.5))) != 0)
            582
        }
        584 -> {
            if ((b(!((b((f.fVar11).isNaN())) != 0))) != 0) 583 else 580
        }
        585 -> {
            f.bVar6 = b((1) != 0)
            584
        }
        586 -> {
            f.bVar4 = b((0) != 0)
            585
        }
        587 -> {
            f.bVar2 = b((0) != 0)
            586
        }
        588 -> {
            if ((b((f.param_14) < (0x480))) != 0) 587 else 580
        }
        589 -> {
            f.bVar6 = b((0) != 0)
            588
        }
        590 -> {
            f.bVar4 = b((1) != 0)
            589
        }
        591 -> {
            f.bVar2 = b((0) != 0)
            590
        }
        592 -> {
            f.fVar31 = f32(((((((f.fVar25) - (f.param_7))) - (f.param_4))) * (0.5)))
            591
        }
        593 -> {
            if ((b(((b(((b((f.param_6) <= (f.param_7))) != 0) || ((b(((b(((b((0.5) <= (f.fVar46))) != 0) || ((b((f.param_13) <= (f.fVar45))) != 0))) != 0) || ((b((f.param_8) <= (f.param_7))) != 0))) != 0))) != 0) || ((b((0.5) <= (f.fVar41))) != 0))) != 0) 577 else 592
        }
        594 -> {
            f.fVar38 = f32(((f.fVar47) * (0.5)))
            16
        }
        595 -> {
            12
        }
        596 -> {
            if ((b(((b((f.fVar33) <= (0.0))) != 0) || ((b((0.0) <= (f.fVar23))) != 0))) != 0) 595 else 594
        }
        597 -> {
            8
        }
        598 -> {
            f.iVar1 = ((f.param_14) + (-(0x480)))
            597
        }
        599 -> {
            f.bVar2 = b((b(sBorrow4(f.param_14, 0x480))) != 0)
            598
        }
        600 -> {
            f.fVar31 = f32(((((((((((f.fVar35) * (3.0))) - (f.param_16))) - (f.param_6))) - (f.param_3))) / (3.0)))
            599
        }
        601 -> {
            if ((b(((b((f.param_16) < (f.param_3))) != 0) && ((b((1.0) < (f.param_16))) != 0))) != 0) 600 else 596
        }
        602 -> {
            f.fVar38 = f32(f.fVar31)
            16
        }
        603 -> {
            if ((b(((f.bVar4) != 0) || ((b((f.bVar2) != (f.bVar6))) != 0))) != 0) 602 else 16
        }
        604 -> {
            f.fVar38 = f32(((f.fVar31) * (0.5)))
            603
        }
        605 -> {
            f.bVar6 = b((0) != 0)
            604
        }
        606 -> {
            f.bVar4 = b((b((f.fVar22) == (0.5))) != 0)
            605
        }
        607 -> {
            f.bVar2 = b((b((f.fVar22) < (0.5))) != 0)
            606
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep19(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        608 -> {
            if ((b(!((b((f.fVar22).isNaN())) != 0))) != 0) 607 else 604
        }
        609 -> {
            f.bVar6 = b((1) != 0)
            608
        }
        610 -> {
            f.bVar4 = b((0) != 0)
            609
        }
        611 -> {
            f.bVar2 = b((0) != 0)
            610
        }
        612 -> {
            if ((b((f.param_14) < (0x480))) != 0) 611 else 604
        }
        613 -> {
            f.bVar6 = b((0) != 0)
            612
        }
        614 -> {
            f.bVar4 = b((1) != 0)
            613
        }
        615 -> {
            f.bVar2 = b((0) != 0)
            614
        }
        616 -> {
            f.fVar31 = f32(((((((f.fVar25) - (f.param_8))) - (f.param_5))) * (0.5)))
            615
        }
        617 -> {
            if ((b(((b((f.param_16) <= (f.param_5))) != 0) || ((b(((b(((b((f.param_13) <= (f.fVar49))) != 0) || ((b((f.param_3) <= (f.param_5))) != 0))) != 0) || ((b((0.5) <= (f.fVar29))) != 0))) != 0))) != 0) 601 else 616
        }
        618 -> {
            f.fVar38 = f32(((((((f.fVar25) - (f.param_6))) - (f.param_3))) * (0.5)))
            16
        }
        619 -> {
            13
        }
        620 -> {
            f.fVar31 = f32(((((((f.fVar35) * (3.0))) - (f.param_6))) - (f.param_3)))
            619
        }
        621 -> {
            if ((b(((b((f.param_16) < (f.param_3))) != 0) && ((b((1.0) < (f.param_16))) != 0))) != 0) 620 else 12
        }
        622 -> {
            f.fVar38 = f32(((f.fVar38) * (0.5)))
            16
        }
        623 -> {
            if ((b((0.5) <= (((f.param_6) - (f.param_8))))) != 0) 622 else 16
        }
        624 -> {
            f.fVar38 = f32(((((((f.fVar25) - (f.param_8))) - (f.param_5))) * (0.5)))
            623
        }
        625 -> {
            f.fVar38 = f32(((((((f.fVar25) - (f.param_8))) - (f.param_5))) * (0.5)))
            16
        }
        626 -> {
            if ((b((f.param_14) < (0x480))) != 0) 624 else 625
        }
        627 -> {
            f.fVar38 = f32(f.fVar31)
            16
        }
        628 -> {
            if ((b((0x47f) < (f.param_14))) != 0) 627 else 16
        }
        629 -> {
            f.fVar38 = f32(((f.fVar31) * (0.5)))
            628
        }
        630 -> {
            f.fVar31 = f32(((((f.fVar31) - (f.param_16))) / (3.0)))
            629
        }
        631 -> {
            f.fVar31 = f32(((((((f.fVar35) * (3.0))) - (f.param_8))) - (f.param_5)))
            13
        }
        632 -> {
            if ((b(((b((f.param_5) <= (f.param_16))) != 0) || ((b((f.param_16) <= (1.0))) != 0))) != 0) 626 else 631
        }
        633 -> {
            if ((b(((b((f.param_13) <= (f.fVar49))) != 0) || ((b(((b((f.param_4) <= (f.param_5))) != 0) || ((b((0.5) <= (f.fVar29))) != 0))) != 0))) != 0) 621 else 632
        }
        634 -> {
            f.fVar38 = f32(((f.fVar38) * (0.6)))
            16
        }
        635 -> {
            if ((b((f.param_14) < (0x360))) != 0) 634 else 16
        }
        636 -> {
            f.fVar38 = f32(((((((f.fVar25) - (f.param_10))) - (f.param_7))) * (0.5)))
            635
        }
        637 -> {
            f.fVar38 = f32(((((((f.fVar25) - (f.param_6))) - (f.param_3))) * (0.5)))
            16
        }
        638 -> {
            f.fVar38 = f32(((((f.fVar31) - (f.param_16))) / (3.0)))
            16
        }
        639 -> {
            f.fVar31 = f32(((((((f.fVar35) * (3.0))) - (f.param_6))) - (f.param_3)))
            14
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep20(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        640 -> {
            if ((b(((b((f.param_3) <= (f.param_16))) != 0) || ((b((f.param_16) <= (0.0))) != 0))) != 0) 637 else 639
        }
        641 -> {
            if ((b((f.fVar36) < (0.5))) != 0) 636 else 640
        }
        642 -> {
            f.fVar38 = f32(((f.fVar31) * (0.5)))
            16
        }
        643 -> {
            f.fVar31 = f32(((((((f.fVar25) - (f.param_7))) - (f.param_4))) * (0.5)))
            642
        }
        644 -> {
            f.fVar31 = f32(((((((((((f.fVar35) * (3.0))) - (f.param_7))) - (f.param_4))) - (f.param_16))) / (3.0)))
            642
        }
        645 -> {
            if ((b(((b((f.param_4) <= (f.param_16))) != 0) || ((b((f.param_16) <= (1.0))) != 0))) != 0) 643 else 644
        }
        646 -> {
            15
        }
        647 -> {
            if ((b((((f.param_6) - (f.param_7))) <= (DAT_0012ccb0))) != 0) 646 else 645
        }
        648 -> {
            16
        }
        649 -> {
            f.fVar38 = f32(((f.fVar31) * (0.75)))
            648
        }
        650 -> {
            if ((b((f.fVar11) < (DAT_0012ce08))) != 0) 649 else 642
        }
        651 -> {
            f.fVar31 = f32(((((((f.fVar25) - (f.param_7))) - (f.param_4))) * (0.5)))
            650
        }
        652 -> {
            if ((b((((f.param_6) - (f.param_7))) <= (DAT_0012cc98))) != 0) 647 else 651
        }
        653 -> {
            f.fVar31 = f32(((((f.fVar25) - (f.param_7))) - (f.param_4)))
            642
        }
        654 -> {
            10
        }
        655 -> {
            if ((b(((b((f.param_16) < (f.param_4))) != 0) && ((b((1.0) < (f.param_16))) != 0))) != 0) 654 else 653
        }
        656 -> {
            if ((b((f.param_14) < (0x360))) != 0) 652 else 15
        }
        657 -> {
            if ((b(((b((f.param_13) <= (f.fVar45))) != 0) || ((b((0.5) <= (f.fVar46))) != 0))) != 0) 641 else 656
        }
        658 -> {
            if ((b(((b((f.param_5) <= (f.param_4))) != 0) || ((b((f.param_6) <= (f.param_7))) != 0))) != 0) 633 else 657
        }
        659 -> {
            if ((b(((b((0.5) <= (f.fVar41))) != 0) || ((b(((b((f.param_3) <= (f.param_4))) != 0) && ((b((f.param_6) <= (f.param_7))) != 0))) != 0))) != 0) 617 else 658
        }
        660 -> {
            if ((b(((b((f.param_13) <= (((f.param_6) - (f.param_3))))) != 0) || ((b((0.5) <= (f.fVar23))) != 0))) != 0) 593 else 659
        }
        661 -> {
            if ((b((0.5) <= (f.fVar33))) != 0) 551 else 660
        }
        662 -> {
            f.fVar36 = f32(((f.param_10) - (f.fVar35)))
            661
        }
        663 -> {
            f.fVar25 = f32(((f.fVar35) + (f.fVar35)))
            662
        }
        664 -> {
            f.fVar49 = f32(((f.param_8) - (f.param_5)))
            663
        }
        665 -> {
            f.fVar29 = f32(((f.param_8) - (f.fVar35)))
            664
        }
        666 -> {
            f.fVar46 = f32(((f.param_4) - (f.fVar35)))
            665
        }
        667 -> {
            f.fVar45 = f32(((f.param_7) - (f.param_4)))
            666
        }
        668 -> {
            f.fVar41 = f32(((f.param_7) - (f.fVar35)))
            667
        }
        669 -> {
            f.fVar23 = f32(((f.param_3) - (f.fVar35)))
            668
        }
        670 -> {
            f.fVar33 = f32(((f.param_6) - (f.fVar35)))
            669
        }
        671 -> {
            16
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep21(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        672 -> {
            if ((b(((b(((b((5.5) < (f.fVar35))) != 0) && ((b(((b((1.5) < (((f.fVar35) - (f.param_5))))) != 0) || ((b(((b((1.5) < (f.fVar47))) != 0) || ((b((1.5) < (f.fVar31))) != 0))) != 0))) != 0))) != 0) || ((run { run { f.fVar27 = f32(((f.param_16) - (f.fVar35))); f32(((f.param_16) - (f.fVar35))) }; b(((b((f.param_16) < (0.0))) != 0) && ((b((2.0) < (f.fVar27))) != 0)) }) != 0))) != 0) 671 else 670
        }
        673 -> {
            f.fVar38 = f32(0.0)
            672
        }
        674 -> {
            f.fVar22 = f32(((f.param_3) - (f.param_5)))
            673
        }
        675 -> {
            f.fVar31 = f32(((f.fVar35) - (f.param_4)))
            674
        }
        676 -> {
            f.fVar47 = f32(((f.fVar35) - (f.param_3)))
            675
        }
        677 -> {
            4
        }
        678 -> {
            f.bVar3 = b((b((f.param_30) < (48.0))) != 0)
            677
        }
        679 -> {
            if ((b(((b(((b(!((f.bVar4) != 0))) != 0) && ((b((f.bVar2) == (f.bVar6))) != 0))) != 0) && ((run { run { f.bVar3 = b((0) != 0); b((0) != 0) }; b(!((b((f.param_30).isNaN())) != 0)) }) != 0))) != 0) 678 else 677
        }
        680 -> {
            f.bVar3 = b((0) != 0)
            679
        }
        681 -> {
            f.fVar38 = f32(3.2)
            680
        }
        682 -> {
            f.bVar6 = b((0) != 0)
            681
        }
        683 -> {
            f.bVar4 = b((b((f.param_22) == (9.0))) != 0)
            682
        }
        684 -> {
            f.bVar2 = b((b((f.param_22) < (9.0))) != 0)
            683
        }
        685 -> {
            if ((b(!((b((f.param_22).isNaN())) != 0))) != 0) 684 else 681
        }
        686 -> {
            f.bVar6 = b((1) != 0)
            685
        }
        687 -> {
            f.bVar4 = b((0) != 0)
            686
        }
        688 -> {
            f.bVar2 = b((0) != 0)
            687
        }
        689 -> {
            if ((b((f.param_23) <= (9.0))) != 0) 688 else 681
        }
        690 -> {
            f.bVar6 = b((0) != 0)
            689
        }
        691 -> {
            f.bVar4 = b((0) != 0)
            690
        }
        692 -> {
            f.bVar2 = b((0) != 0)
            691
        }
        693 -> {
            if ((b(((b(((b((42.0) < (f.param_20))) != 0) && ((b((f.dVar26) < (2.8))) != 0))) != 0) && ((b(((b(((b((f.param_16) <= (2.5))) != 0) || ((b(((b((f.fVar42) <= (2.0))) != 0) || ((b(((b((f.param_22) <= (9.0))) != 0) && ((b((f.param_23) <= (9.0))) != 0))) != 0))) != 0))) != 0) && ((b(((b((f.dVar39) <= (DAT_0012ce18))) != 0) || ((b(((b(((b(((b((3.0) <= (f.param_16))) != 0) || ((b((48.0) <= (f.param_20))) != 0))) != 0) || ((b((f.param_22) <= (10.0))) != 0))) != 0) || ((b((f.param_23) <= (10.0))) != 0))) != 0))) != 0))) != 0))) != 0) 692 else 676
        }
        694 -> {
            f.fVar35 = f32(f.fVar31)
            693
        }
        695 -> {
            f.fVar35 = f32(3.2)
            676
        }
        696 -> {
            f.fVar35 = f32(3.0)
            676
        }
        697 -> {
            if ((b(!((f.bVar2) != 0))) != 0) 696 else 676
        }
        698 -> {
            f.fVar35 = f32(3.2)
            697
        }
        699 -> {
            f.bVar2 = b((b((f.dVar39) < (DAT_0012ce10))) != 0)
            698
        }
        700 -> {
            if ((b(((b((3.9) <= (f.param_18))) != 0) && ((run { run { f.bVar2 = b((0) != 0); b((0) != 0) }; b(((b(!((b((f.dVar39).isNaN())) != 0))) != 0) && ((b(!((b((DAT_0012ce10).isNaN())) != 0))) != 0)) }) != 0))) != 0) 699 else 698
        }
        701 -> {
            f.bVar2 = b((1) != 0)
            700
        }
        702 -> {
            f.fVar35 = f32(2.7)
            676
        }
        703 -> {
            if ((b(((b(((b(((b((f.dVar39) <= (DAT_0012ce18))) != 0) || ((b((DAT_0012cde8) <= (f.dVar39))) != 0))) != 0) || ((b((f.param_22) <= (9.0))) != 0))) != 0) || ((b(((b((f.fVar42) <= (2.0))) != 0) || ((b((f.param_23) <= (9.0))) != 0))) != 0))) != 0) 701 else 702
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep22(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        704 -> {
            f.fVar35 = f32(2.8)
            676
        }
        705 -> {
            if ((b((f.param_20) <= (42.0))) != 0) 704 else 676
        }
        706 -> {
            f.fVar35 = f32(3.0)
            705
        }
        707 -> {
            if ((b(((b((DAT_0012ce18) <= (f.dVar39))) != 0) || ((b(((b(((b((f.dVar39) <= (2.4))) != 0) || ((b((f.param_18) <= (3.9))) != 0))) != 0) && ((b(((b((f.fVar42) <= (DAT_0012cc80))) != 0) || ((b((f.param_23) <= (7.0))) != 0))) != 0))) != 0))) != 0) 703 else 706
        }
        708 -> {
            if ((b((72.0) < (f.param_20))) != 0) 695 else 707
        }
        709 -> {
            if ((b(((b(((b((f.param_20) <= (42.0))) != 0) || ((b((0x23f) < (f.param_14))) != 0))) != 0) || ((b((9.5) <= (f.param_19))) != 0))) != 0) 708 else 676
        }
        710 -> {
            if ((b(((b(((b((2.9) <= (f.dVar43))) != 0) || ((b((f.fVar31) < (3.0))) != 0))) != 0) || ((b(((b(((b(((b((DAT_0012ce10) <= (f.dVar40))) != 0) && ((b((DAT_0012ce10) <= (f.dVar44))) != 0))) != 0) || ((b(((b((DAT_0012cde8) <= (f.dVar39))) != 0) && ((b(((b((3.3) <= (f.dVar39))) != 0) || ((b((f.fVar42) <= (DAT_0012cc80))) != 0))) != 0))) != 0))) != 0) || ((b(((b((f.fVar42) <= (1.0))) != 0) || ((b((f.param_23) <= (6.5))) != 0))) != 0))) != 0))) != 0) 694 else 709
        }
        711 -> {
            if ((b(((b(((b(((b(((b((f.fVar31) <= (3.5))) != 0) || ((b(((b(((b((2.9) <= (f.dVar40))) != 0) && ((b((2.9) <= (f.dVar43))) != 0))) != 0) && ((b((2.9) <= (f.dVar44))) != 0))) != 0))) != 0) || ((b(((b(((b((f.param_19) <= (10.0))) != 0) || ((b((45.0) <= (f.param_20))) != 0))) != 0) || ((b((f.param_22) <= (7.0))) != 0))) != 0))) != 0) || ((b((f.param_23) <= (7.0))) != 0))) != 0) || ((b(((b(((b((f.fVar10) <= (DAT_0012ce08))) != 0) && ((b((kotlin.math.abs(((f.param_5) - (f.param_3)))) <= (DAT_0012ce08))) != 0))) != 0) && ((b((f.fVar21) <= (DAT_0012ce08))) != 0))) != 0))) != 0) 710 else 676
        }
        712 -> {
            f.fVar35 = f32(f.fVar38)
            676
        }
        713 -> {
            if ((b(!((f.bVar3) != 0))) != 0) 712 else 676
        }
        714 -> {
            f.fVar35 = f32(f.fVar31)
            713
        }
        715 -> {
            f.fVar38 = f32(3.5)
            4
        }
        716 -> {
            f.bVar3 = b((b((f.fVar31) < (4.5))) != 0)
            715
        }
        717 -> {
            if ((b(((b(((b(!((f.bVar4) != 0))) != 0) && ((b((f.bVar2) == (f.bVar6))) != 0))) != 0) && ((run { run { f.bVar3 = b((0) != 0); b((0) != 0) }; b(!((b((f.fVar31).isNaN())) != 0)) }) != 0))) != 0) 716 else 715
        }
        718 -> {
            f.bVar3 = b((0) != 0)
            717
        }
        719 -> {
            f.bVar6 = b((0) != 0)
            718
        }
        720 -> {
            f.bVar4 = b((b((f.param_20) == (84.0))) != 0)
            719
        }
        721 -> {
            f.bVar2 = b((b((f.param_20) < (84.0))) != 0)
            720
        }
        722 -> {
            if ((b(!((b((f.param_20).isNaN())) != 0))) != 0) 721 else 718
        }
        723 -> {
            f.bVar6 = b((1) != 0)
            722
        }
        724 -> {
            f.bVar4 = b((0) != 0)
            723
        }
        725 -> {
            f.bVar2 = b((0) != 0)
            724
        }
        726 -> {
            if ((b(((b(!((f.bVar5) != 0))) != 0) && ((b((f.bVar3) == (f.bVar7))) != 0))) != 0) 725 else 718
        }
        727 -> {
            f.bVar6 = b((0) != 0)
            726
        }
        728 -> {
            f.bVar4 = b((1) != 0)
            727
        }
        729 -> {
            f.bVar2 = b((0) != 0)
            728
        }
        730 -> {
            f.bVar7 = b((0) != 0)
            729
        }
        731 -> {
            f.bVar5 = b((b((f.dVar40) == (3.4))) != 0)
            730
        }
        732 -> {
            f.bVar3 = b((b((f.dVar40) < (3.4))) != 0)
            731
        }
        733 -> {
            if ((b(!((b((f.dVar40).isNaN())) != 0))) != 0) 732 else 729
        }
        734 -> {
            f.bVar7 = b((1) != 0)
            733
        }
        735 -> {
            f.bVar5 = b((0) != 0)
            734
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep23(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        736 -> {
            f.bVar3 = b((0) != 0)
            735
        }
        737 -> {
            if ((b(((f.bVar4) != 0) || ((b((f.bVar2) != (f.bVar6))) != 0))) != 0) 736 else 729
        }
        738 -> {
            f.bVar7 = b((0) != 0)
            737
        }
        739 -> {
            f.bVar5 = b((0) != 0)
            738
        }
        740 -> {
            f.bVar3 = b((0) != 0)
            739
        }
        741 -> {
            f.bVar6 = b((0) != 0)
            740
        }
        742 -> {
            f.bVar4 = b((b((f.dVar43) == (3.4))) != 0)
            741
        }
        743 -> {
            f.bVar2 = b((b((f.dVar43) < (3.4))) != 0)
            742
        }
        744 -> {
            if ((b(!((b((f.dVar43).isNaN())) != 0))) != 0) 743 else 740
        }
        745 -> {
            f.bVar6 = b((1) != 0)
            744
        }
        746 -> {
            f.bVar4 = b((0) != 0)
            745
        }
        747 -> {
            f.bVar2 = b((0) != 0)
            746
        }
        748 -> {
            if ((b((f.dVar44) <= (3.4))) != 0) 747 else 740
        }
        749 -> {
            f.bVar6 = b((0) != 0)
            748
        }
        750 -> {
            f.bVar4 = b((0) != 0)
            749
        }
        751 -> {
            f.bVar2 = b((0) != 0)
            750
        }
        752 -> {
            if ((b(((b(((b(((b(((b((2.4) <= (f.dVar40))) != 0) && ((b((2.4) <= (f.dVar43))) != 0))) != 0) && ((b((2.4) <= (f.dVar44))) != 0))) != 0) && ((b((f.dVar39) <= (DAT_0012cdf8))) != 0))) != 0) || ((b(((b((f.param_20) <= (54.0))) != 0) || ((run { run { f.fVar35 = f32(f.fVar31); f32(f.fVar31) }; b((7.0) <= (f.param_23)) }) != 0))) != 0))) != 0) 751 else 676
        }
        753 -> {
            f.fVar35 = f32(3.2)
            676
        }
        754 -> {
            if ((b(((f.bVar5) != 0) || ((b((f.bVar3) != (f.bVar7))) != 0))) != 0) 753 else 676
        }
        755 -> {
            f.fVar35 = f32(f.fVar31)
            754
        }
        756 -> {
            f.bVar7 = b((0) != 0)
            755
        }
        757 -> {
            f.bVar5 = b((b((f.param_16) == (3.5))) != 0)
            756
        }
        758 -> {
            f.bVar3 = b((b((f.param_16) < (3.5))) != 0)
            757
        }
        759 -> {
            if ((b(!((b((f.param_16).isNaN())) != 0))) != 0) 758 else 755
        }
        760 -> {
            f.bVar7 = b((1) != 0)
            759
        }
        761 -> {
            f.bVar5 = b((0) != 0)
            760
        }
        762 -> {
            f.bVar3 = b((0) != 0)
            761
        }
        763 -> {
            if ((b(((b(!((f.bVar4) != 0))) != 0) && ((b((f.bVar2) == (f.bVar6))) != 0))) != 0) 762 else 755
        }
        764 -> {
            f.bVar7 = b((0) != 0)
            763
        }
        765 -> {
            f.bVar5 = b((1) != 0)
            764
        }
        766 -> {
            f.bVar3 = b((0) != 0)
            765
        }
        767 -> {
            f.bVar6 = b((0) != 0)
            766
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep24(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        768 -> {
            f.bVar4 = b((b((f.param_20) == (48.0))) != 0)
            767
        }
        769 -> {
            f.bVar2 = b((b((f.param_20) < (48.0))) != 0)
            768
        }
        770 -> {
            if ((b(!((b((f.param_20).isNaN())) != 0))) != 0) 769 else 766
        }
        771 -> {
            f.bVar6 = b((1) != 0)
            770
        }
        772 -> {
            f.bVar4 = b((0) != 0)
            771
        }
        773 -> {
            f.bVar2 = b((0) != 0)
            772
        }
        774 -> {
            if ((b((f.dVar26) < (4.1))) != 0) 773 else 766
        }
        775 -> {
            f.bVar6 = b((0) != 0)
            774
        }
        776 -> {
            f.bVar4 = b((1) != 0)
            775
        }
        777 -> {
            f.bVar2 = b((0) != 0)
            776
        }
        778 -> {
            if ((b(((b(((b((3.9) <= (f.dVar39))) != 0) || ((b(((b((f.dVar39) <= (DAT_0012cde0))) != 0) || ((run { run { f.fVar35 = f32(f.param_16); f32(f.param_16) }; b((6.5) <= (f.param_23)) }) != 0))) != 0))) != 0) && ((b(((b((0.5) <= (f.fVar37))) != 0) || ((b(((b((f.param_20) <= (45.0))) != 0) || ((run { run { f.fVar35 = f32(f.fVar31); f32(f.fVar31) }; b((DAT_0012ce00) <= (f.dVar26)) }) != 0))) != 0))) != 0))) != 0) 777 else 676
        }
        779 -> {
            f.fVar35 = f32(3.5)
            676
        }
        780 -> {
            if ((f.bVar2) != 0) 779 else 676
        }
        781 -> {
            f.fVar35 = f32(f.fVar31)
            780
        }
        782 -> {
            f.bVar2 = b((b((f.dVar39) < (DAT_0012cde0))) != 0)
            781
        }
        783 -> {
            if ((b(((b((DAT_0012cdc0) < (f.fVar42))) != 0) && ((run { run { f.bVar2 = b((0) != 0); b((0) != 0) }; b(((b(!((b((f.dVar39).isNaN())) != 0))) != 0) && ((b(!((b((DAT_0012cde0).isNaN())) != 0))) != 0)) }) != 0))) != 0) 782 else 781
        }
        784 -> {
            f.bVar2 = b((0) != 0)
            783
        }
        785 -> {
            if ((b(((b((0.35) <= (f.fVar37))) != 0) || ((b(((b((2.8) < (f.dVar39))) != 0) && ((b((1.5) < (f.fVar42))) != 0))) != 0))) != 0) 778 else 784
        }
        786 -> {
            if ((b(((b(((b((0.25) < (f.fVar37))) != 0) && ((b((f.fVar37) <= (0.35))) != 0))) != 0) || ((b(((b((f.param_16) < (3.5))) != 0) && ((b((f.param_19) < (10.0))) != 0))) != 0))) != 0) 752 else 785
        }
        787 -> {
            if ((b(((b(((b((f.dVar26) <= (3.4))) != 0) || ((b(((b(((b(((b((f.fVar19) <= (0.6))) != 0) && ((b((f.fVar20) <= (0.6))) != 0))) != 0) || ((b(((b((3.3) <= (f.dVar40))) != 0) && ((b(((b((3.3) <= (f.dVar43))) != 0) && ((b((3.3) <= (f.dVar44))) != 0))) != 0))) != 0))) != 0) && ((b(((b((DAT_0012ce00) <= (f.dVar40))) != 0) || ((b(((b((DAT_0012ce00) <= (f.dVar43))) != 0) || ((b((DAT_0012ce00) <= (f.dVar44))) != 0))) != 0))) != 0))) != 0))) != 0) || ((b(((b(((b((DAT_0012cca0) <= (f.dVar39))) != 0) || ((b(((b((f.fVar42) <= (DAT_0012cdc0))) != 0) && ((b((39.0) <= (f.param_20))) != 0))) != 0))) != 0) || ((b(((b((f.param_22) < (6.0))) != 0) && ((b((f.param_23) < (6.0))) != 0))) != 0))) != 0))) != 0) 711 else 786
        }
        788 -> {
            f.fVar35 = f32(3.5)
            676
        }
        789 -> {
            if ((b(((f.bVar6) != 0) || ((b((f.bVar4) != (f.bVar3))) != 0))) != 0) 788 else 676
        }
        790 -> {
            f.fVar35 = f32(f.param_16)
            789
        }
        791 -> {
            f.bVar3 = b((0) != 0)
            790
        }
        792 -> {
            f.bVar6 = b((b((f.param_5) == (3.5))) != 0)
            791
        }
        793 -> {
            f.bVar4 = b((b((f.param_5) < (3.5))) != 0)
            792
        }
        794 -> {
            if ((b(!((b((f.param_5).isNaN())) != 0))) != 0) 793 else 790
        }
        795 -> {
            f.bVar3 = b((1) != 0)
            794
        }
        796 -> {
            f.bVar6 = b((0) != 0)
            795
        }
        797 -> {
            f.bVar4 = b((0) != 0)
            796
        }
        798 -> {
            if ((b(((b(!((f.bVar5) != 0))) != 0) && ((b((f.bVar2) == (f.bVar7))) != 0))) != 0) 797 else 790
        }
        799 -> {
            f.bVar3 = b((0) != 0)
            798
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep25(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        800 -> {
            f.bVar6 = b((1) != 0)
            799
        }
        801 -> {
            f.bVar4 = b((0) != 0)
            800
        }
        802 -> {
            f.bVar7 = b((0) != 0)
            801
        }
        803 -> {
            f.bVar5 = b((b((f.param_4) == (3.5))) != 0)
            802
        }
        804 -> {
            f.bVar2 = b((b((f.param_4) < (3.5))) != 0)
            803
        }
        805 -> {
            if ((b(!((b((f.param_4).isNaN())) != 0))) != 0) 804 else 801
        }
        806 -> {
            f.bVar7 = b((1) != 0)
            805
        }
        807 -> {
            f.bVar5 = b((0) != 0)
            806
        }
        808 -> {
            f.bVar2 = b((0) != 0)
            807
        }
        809 -> {
            if ((b(((b(!((f.bVar6) != 0))) != 0) && ((b((f.bVar4) == (f.bVar3))) != 0))) != 0) 808 else 801
        }
        810 -> {
            f.bVar7 = b((0) != 0)
            809
        }
        811 -> {
            f.bVar5 = b((1) != 0)
            810
        }
        812 -> {
            f.bVar2 = b((0) != 0)
            811
        }
        813 -> {
            f.bVar3 = b((0) != 0)
            812
        }
        814 -> {
            f.bVar6 = b((b((f.param_3) == (3.5))) != 0)
            813
        }
        815 -> {
            f.bVar4 = b((b((f.param_3) < (3.5))) != 0)
            814
        }
        816 -> {
            if ((b(!((b((f.param_3).isNaN())) != 0))) != 0) 815 else 812
        }
        817 -> {
            f.bVar3 = b((1) != 0)
            816
        }
        818 -> {
            f.bVar6 = b((0) != 0)
            817
        }
        819 -> {
            f.bVar4 = b((0) != 0)
            818
        }
        820 -> {
            if ((f.bVar2) != 0) 819 else 812
        }
        821 -> {
            f.bVar3 = b((0) != 0)
            820
        }
        822 -> {
            f.bVar6 = b((1) != 0)
            821
        }
        823 -> {
            f.bVar4 = b((0) != 0)
            822
        }
        824 -> {
            f.bVar2 = b((b((f.param_16) < (4.5))) != 0)
            823
        }
        825 -> {
            if ((b(((b((3.5) < (f.param_16))) != 0) && ((run { run { f.bVar2 = b((0) != 0); b((0) != 0) }; b(!((b((f.param_16).isNaN())) != 0)) }) != 0))) != 0) 824 else 823
        }
        826 -> {
            f.bVar2 = b((0) != 0)
            825
        }
        827 -> {
            if ((b(((b((4.0) <= (f.param_16))) != 0) || ((run { run { f.fVar35 = f32(f.param_16); f32(f.param_16) }; b((f.param_16) <= (3.5)) }) != 0))) != 0) 826 else 676
        }
        828 -> {
            f.fVar35 = f32(4.2)
            676
        }
        829 -> {
            if ((b((0.25) <= (f.fVar37))) != 0) 827 else 828
        }
        830 -> {
            if ((b(((b(((b(((b(((b(((b((f.dVar40) <= (2.9))) != 0) || ((b((f.dVar43) <= (2.9))) != 0))) != 0) || ((b((f.dVar44) <= (2.9))) != 0))) != 0) || ((b((7.5) <= (f.param_22))) != 0))) != 0) && ((b(((b(((b((f.dVar40) <= (3.3))) != 0) || ((b((f.dVar43) <= (3.3))) != 0))) != 0) || ((b((f.dVar44) <= (3.3))) != 0))) != 0))) != 0) || ((b(((b((f.param_20) <= (42.0))) != 0) || ((b((3.9) <= (f.dVar26))) != 0))) != 0))) != 0) 787 else 829
        }
        831 -> {
            f.dVar26 = f.fVar31
            830
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep26(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        832 -> {
            f.fVar35 = f32(4.2)
            676
        }
        833 -> {
            if ((b((0.3) <= (f.fVar37))) != 0) 832 else 676
        }
        834 -> {
            f.fVar35 = f32(4.7)
            833
        }
        835 -> {
            if ((b(((b(((b(((b(((b((DAT_0012cca0) <= (f.dVar26))) != 0) || ((run { run { f.fVar35 = f32(f.fVar31); f32(f.fVar31) }; b((f.fVar42) <= (2.0)) }) != 0))) != 0) && ((b(((b((DAT_0012cca0) <= (f.dVar26))) != 0) || ((b(((b(((b((f.fVar42) <= (0.85))) != 0) || ((b((10.0) <= (f.param_19))) != 0))) != 0) || ((run { run { f.fVar35 = f32(f.fVar31); f32(f.fVar31) }; b((f.param_23) <= (6.5)) }) != 0))) != 0))) != 0))) != 0) && ((b(((b(((b((54.0) <= (f.param_20))) != 0) || ((b((5.0) <= (f.param_16))) != 0))) != 0) || ((run { run { f.fVar35 = f32(f.param_16); f32(f.param_16) }; b((f.dVar26) <= (3.9)) }) != 0))) != 0))) != 0) && ((b(((b(((b((0x23f) < (f.param_14))) != 0) || ((b((f.param_22) <= (8.0))) != 0))) != 0) || ((run { run { f.fVar35 = f32(f.fVar31); f32(f.fVar31) }; b((f.param_23) <= (8.0)) }) != 0))) != 0))) != 0) 834 else 676
        }
        836 -> {
            f.dVar26 = f.param_16
            835
        }
        837 -> {
            if ((b(((b(((b((f.dVar40) <= (DAT_0012cdf8))) != 0) || ((b((f.dVar43) <= (DAT_0012cdf8))) != 0))) != 0) || ((b(((b((f.dVar44) <= (DAT_0012cdf8))) != 0) || ((b(((b(((b((f.param_20) <= (54.0))) != 0) && ((b(((b((f.param_16) <= (DAT_0012ce00))) != 0) || ((b((f.param_20) <= (42.0))) != 0))) != 0))) != 0) || ((b((4.0) <= (f.fVar31))) != 0))) != 0))) != 0))) != 0) 831 else 836
        }
        838 -> {
            f.fVar21 = f32(kotlin.math.abs(((f.param_5) - (f.param_4))))
            837
        }
        839 -> {
            f.fVar20 = f32(((f.param_4) - (f.param_3)))
            838
        }
        840 -> {
            f.fVar19 = f32(kotlin.math.abs(((f.param_4) - (f.param_5))))
            839
        }
        841 -> {
            f.fVar31 = f32(2.7)
            840
        }
        842 -> {
            if ((b((DAT_0012cde8) <= (f.fVar31))) != 0) 841 else 840
        }
        843 -> {
            f.fVar31 = f32(((((f.param_12) + (f.param_16))) * (0.5)))
            842
        }
        844 -> {
            if ((b((15.0) < (f.param_21))) != 0) 843 else 840
        }
        845 -> {
            f.fVar31 = f32(3.0)
            840
        }
        846 -> {
            if ((b(((b((f.param_12) <= (3.5))) != 0) || ((b((f.param_12) <= (f.param_16))) != 0))) != 0) 844 else 845
        }
        847 -> {
            if ((b(((b(((b((f.dVar39) < (DAT_0012cde0))) != 0) && ((b(((b(((b((1.5) < (f.fVar15))) != 0) || ((b((1.5) < (f.fVar13))) != 0))) != 0) || ((b((1.5) < (f.fVar14))) != 0))) != 0))) != 0) && ((b(((b((f.param_4) < (f.param_3))) != 0) || ((b(((b((f.param_5) < (f.param_4))) != 0) && ((b((8.0) < (f.param_22))) != 0))) != 0))) != 0))) != 0) 846 else 840
        }
        848 -> {
            f.fVar31 = f32(f.param_12)
            840
        }
        849 -> {
            if ((b(((f.bVar5) != 0) || ((b((f.bVar3) != (f.bVar7))) != 0))) != 0) 848 else 840
        }
        850 -> {
            f.bVar7 = b((0) != 0)
            849
        }
        851 -> {
            f.bVar5 = b((b((f.param_3) == (6.0))) != 0)
            850
        }
        852 -> {
            f.bVar3 = b((b((f.param_3) < (6.0))) != 0)
            851
        }
        853 -> {
            if ((b(!((b((f.param_3).isNaN())) != 0))) != 0) 852 else 849
        }
        854 -> {
            f.bVar7 = b((1) != 0)
            853
        }
        855 -> {
            f.bVar5 = b((0) != 0)
            854
        }
        856 -> {
            f.bVar3 = b((0) != 0)
            855
        }
        857 -> {
            if ((b(((b(!((f.bVar4) != 0))) != 0) && ((b((f.bVar2) == (f.bVar6))) != 0))) != 0) 856 else 849
        }
        858 -> {
            f.bVar7 = b((0) != 0)
            857
        }
        859 -> {
            f.bVar5 = b((1) != 0)
            858
        }
        860 -> {
            f.bVar3 = b((0) != 0)
            859
        }
        861 -> {
            f.bVar6 = b((0) != 0)
            860
        }
        862 -> {
            f.bVar4 = b((b((f.param_4) == (6.0))) != 0)
            861
        }
        863 -> {
            f.bVar2 = b((b((f.param_4) < (6.0))) != 0)
            862
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep27(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        864 -> {
            if ((b(!((b((f.param_4).isNaN())) != 0))) != 0) 863 else 860
        }
        865 -> {
            f.bVar6 = b((1) != 0)
            864
        }
        866 -> {
            f.bVar4 = b((0) != 0)
            865
        }
        867 -> {
            f.bVar2 = b((0) != 0)
            866
        }
        868 -> {
            if ((b((6.0) < (f.param_5))) != 0) 867 else 860
        }
        869 -> {
            f.bVar6 = b((0) != 0)
            868
        }
        870 -> {
            f.bVar4 = b((1) != 0)
            869
        }
        871 -> {
            f.bVar2 = b((0) != 0)
            870
        }
        872 -> {
            f.fVar31 = f32(f.fVar19)
            840
        }
        873 -> {
            if ((b(!((f.bVar3) != 0))) != 0) 872 else 840
        }
        874 -> {
            f.fVar31 = f32(2.7)
            873
        }
        875 -> {
            f.bVar3 = b((b((f.param_16) < (DAT_0012cde8))) != 0)
            874
        }
        876 -> {
            if ((b(((b(((b(!((f.bVar4) != 0))) != 0) && ((b((f.bVar2) == (f.bVar6))) != 0))) != 0) && ((run { run { f.bVar3 = b((0) != 0); b((0) != 0) }; b(((b(!((b((f.param_16).isNaN())) != 0))) != 0) && ((b(!((b((DAT_0012cde8).isNaN())) != 0))) != 0)) }) != 0))) != 0) 875 else 874
        }
        877 -> {
            f.bVar3 = b((0) != 0)
            876
        }
        878 -> {
            f.bVar6 = b((0) != 0)
            877
        }
        879 -> {
            f.bVar4 = b((b((f.param_21) == (15.0))) != 0)
            878
        }
        880 -> {
            f.bVar2 = b((b((f.param_21) < (15.0))) != 0)
            879
        }
        881 -> {
            if ((b(!((b((f.param_21).isNaN())) != 0))) != 0) 880 else 877
        }
        882 -> {
            f.bVar6 = b((1) != 0)
            881
        }
        883 -> {
            f.bVar4 = b((0) != 0)
            882
        }
        884 -> {
            f.bVar2 = b((0) != 0)
            883
        }
        885 -> {
            if ((b((((f.param_24) + (f.param_25))) < (0.0))) != 0) 884 else 877
        }
        886 -> {
            f.bVar6 = b((0) != 0)
            885
        }
        887 -> {
            f.bVar4 = b((1) != 0)
            886
        }
        888 -> {
            f.bVar2 = b((0) != 0)
            887
        }
        889 -> {
            3
        }
        890 -> {
            if ((b(((b((f.param_26) < (1))) != 0) && ((b(((b(((b((60.0) < (f.param_20))) != 0) && ((b((f.param_16) < (f.fVar19))) != 0))) != 0) && ((b((3.0) < (f.fVar19))) != 0))) != 0))) != 0) 889 else 888
        }
        891 -> {
            if ((b(((b((f.fVar32) <= (0.5))) != 0) || ((b((((f.param_5) - (f.param_3))) <= (0.5))) != 0))) != 0) 890 else 840
        }
        892 -> {
            if ((b((kotlin.math.abs(((f.fVar10) - (f.fVar32)))) <= (0.5))) != 0) 871 else 891
        }
        893 -> {
            f.fVar31 = f32(2.7)
            840
        }
        894 -> {
            f.fVar31 = f32(f.fVar19)
            840
        }
        895 -> {
            if ((b(((f.bVar4) != 0) || ((b((f.bVar2) != (f.bVar6))) != 0))) != 0) 894 else 840
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep28(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        896 -> {
            f.fVar31 = f32(2.8)
            895
        }
        897 -> {
            f.bVar6 = b((0) != 0)
            896
        }
        898 -> {
            f.bVar4 = b((b((f.dVar40) == (2.8))) != 0)
            897
        }
        899 -> {
            f.bVar2 = b((b((f.dVar40) < (2.8))) != 0)
            898
        }
        900 -> {
            if ((b(!((b((f.dVar40).isNaN())) != 0))) != 0) 899 else 896
        }
        901 -> {
            f.bVar6 = b((1) != 0)
            900
        }
        902 -> {
            f.bVar4 = b((0) != 0)
            901
        }
        903 -> {
            f.bVar2 = b((0) != 0)
            902
        }
        904 -> {
            if ((b(((b(!((f.bVar5) != 0))) != 0) && ((b((f.bVar3) == (f.bVar7))) != 0))) != 0) 903 else 896
        }
        905 -> {
            f.bVar6 = b((0) != 0)
            904
        }
        906 -> {
            f.bVar4 = b((1) != 0)
            905
        }
        907 -> {
            f.bVar2 = b((0) != 0)
            906
        }
        908 -> {
            f.bVar7 = b((0) != 0)
            907
        }
        909 -> {
            f.bVar5 = b((b((f.dVar43) == (2.8))) != 0)
            908
        }
        910 -> {
            f.bVar3 = b((b((f.dVar43) < (2.8))) != 0)
            909
        }
        911 -> {
            if ((b(!((b((f.dVar43).isNaN())) != 0))) != 0) 910 else 907
        }
        912 -> {
            f.bVar7 = b((1) != 0)
            911
        }
        913 -> {
            f.bVar5 = b((0) != 0)
            912
        }
        914 -> {
            f.bVar3 = b((0) != 0)
            913
        }
        915 -> {
            if ((b(((b(!((f.bVar4) != 0))) != 0) && ((b((f.bVar2) == (f.bVar6))) != 0))) != 0) 914 else 907
        }
        916 -> {
            f.bVar7 = b((0) != 0)
            915
        }
        917 -> {
            f.bVar5 = b((1) != 0)
            916
        }
        918 -> {
            f.bVar3 = b((0) != 0)
            917
        }
        919 -> {
            f.bVar6 = b((0) != 0)
            918
        }
        920 -> {
            f.bVar4 = b((b((f.param_16) == (3.3))) != 0)
            919
        }
        921 -> {
            f.bVar2 = b((b((f.param_16) < (3.3))) != 0)
            920
        }
        922 -> {
            if ((b(!((b((f.param_16).isNaN())) != 0))) != 0) 921 else 918
        }
        923 -> {
            f.bVar6 = b((1) != 0)
            922
        }
        924 -> {
            f.bVar4 = b((0) != 0)
            923
        }
        925 -> {
            f.bVar2 = b((0) != 0)
            924
        }
        926 -> {
            if ((b((7.5) < (f.param_19))) != 0) 925 else 918
        }
        927 -> {
            f.bVar6 = b((0) != 0)
            926
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep29(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        928 -> {
            f.bVar4 = b((1) != 0)
            927
        }
        929 -> {
            f.bVar2 = b((0) != 0)
            928
        }
        930 -> {
            if ((b(((b((72.0) < (f.param_20))) != 0) && ((b(((b(((b((1.2) < (f.fVar14))) != 0) || ((b((1.2) < (f.fVar15))) != 0))) != 0) || ((b((1.2) < (f.fVar13))) != 0))) != 0))) != 0) 929 else 840
        }
        931 -> {
            if ((b(((b(((b(((b((4.0) < (f.param_5))) != 0) && ((b((f.param_16) < (f.fVar19))) != 0))) != 0) && ((b((3.0) < (f.fVar19))) != 0))) != 0) || ((b(((b(((b((15.0) < (f.param_21))) != 0) && ((b((f.param_16) < (3.3))) != 0))) != 0) && ((b((((((((f.param_28) - (f.param_27))) - (f.param_27))) + (f.param_29))) < (1.0))) != 0))) != 0))) != 0) 3 else 930
        }
        932 -> {
            if ((b(((b(((b((f.param_3) <= (f.param_4))) != 0) && ((b((f.param_4) <= (f.param_5))) != 0))) != 0) || ((b(((b((f.fVar11) <= (0.5))) != 0) && ((b((f.fVar12) <= (0.5))) != 0))) != 0))) != 0) 892 else 931
        }
        933 -> {
            if ((b(((b(((b((1.5) < (f.fVar15))) != 0) || ((b((1.5) < (f.fVar13))) != 0))) != 0) || ((b((1.5) < (f.fVar14))) != 0))) != 0) 932 else 840
        }
        934 -> {
            f.fVar31 = f32(f.fVar19)
            933
        }
        935 -> {
            f.fVar19 = f32(((((f.param_12) + (f.param_16))) * (0.5)))
            2
        }
        936 -> {
            0
        }
        937 -> {
            1
        }
        938 -> {
            f.fVar19 = f32(0.25)
            937
        }
        939 -> {
            if ((b((2.0) < (f.fVar31))) != 0) 938 else 936
        }
        940 -> {
            if ((b(((b((f.fVar42) <= (2.0))) != 0) && ((b((42.0) <= (f.param_20))) != 0))) != 0) 939 else 2
        }
        941 -> {
            0
        }
        942 -> {
            if ((b(((b(((b(((b(((b((f.param_16) < (f.param_5))) != 0) && ((b((f.dVar43) < (((f.dVar26) + (0.3))))) != 0))) != 0) && ((b((f.param_3) < (f.param_16))) != 0))) != 0) && ((b((42.0) < (f.param_20))) != 0))) != 0) || ((b(((b(((b(((b((f.fVar15) < (1.0))) != 0) && ((b((f.fVar14) < (1.0))) != 0))) != 0) && ((b(((b((0.0) < (f.fVar13))) != 0) && ((b(((b((0.0) < (f.fVar14))) != 0) && ((b((f.fVar13) < (1.0))) != 0))) != 0))) != 0))) != 0) && ((b((0.0) < (f.fVar15))) != 0))) != 0))) != 0) 941 else 2
        }
        943 -> {
            if ((b(((b((f.dVar26) <= (DAT_0012cca0))) != 0) || ((b(((b((f.param_17) <= (f.param_18))) != 0) && ((b(((b((f.fVar37) <= (0.25))) != 0) || ((b((f.fVar42) <= (1.0))) != 0))) != 0))) != 0))) != 0) 940 else 942
        }
        944 -> {
            f.fVar19 = f32(((((f.fVar31) * (f.fVar19))) + (f.param_12)))
            2
        }
        945 -> {
            f.fVar19 = f32(0.75)
            1
        }
        946 -> {
            if ((b(((b(((b((3.8) < (f.dVar40))) != 0) && ((b((f.param_14) < (0x360))) != 0))) != 0) || ((b(((b(((b((3.4) < (f.dVar40))) != 0) && ((b(((b((3.4) < (f.dVar43))) != 0) && ((b((3.4) < (f.dVar44))) != 0))) != 0))) != 0) && ((b(((b((f.param_16) <= (5.5))) != 0) || ((b(((b(((b((3.9) <= (f.dVar43))) != 0) && ((b((3.9) <= (f.dVar40))) != 0))) != 0) && ((b((3.9) <= (f.dVar44))) != 0))) != 0))) != 0))) != 0))) != 0) 945 else 2
        }
        947 -> {
            if ((b(((b(((b((f.fVar31) <= (1.5))) != 0) || ((b((f.dVar26) <= (3.9))) != 0))) != 0) || ((b((3.9) <= (f.param_12))) != 0))) != 0) 943 else 946
        }
        948 -> {
            f.fVar31 = f32(((f.param_16) - (f.param_12)))
            947
        }
        949 -> {
            if ((b((f.param_12) < (f.param_16))) != 0) 948 else 2
        }
        950 -> {
            0
        }
        951 -> {
            if ((b(((b((f.param_16) <= (3.0))) != 0) || ((b((f.fVar42) <= (DAT_0012cca8))) != 0))) != 0) 950 else 2
        }
        952 -> {
            if ((b(((b(((b(((b((f.fVar15) <= (0.0))) != 0) || ((b((f.fVar14) <= (0.0))) != 0))) != 0) || ((b((f.param_16) <= (f.param_12))) != 0))) != 0) || ((b((DAT_0012cca0) <= (f.dVar26))) != 0))) != 0) 949 else 951
        }
        953 -> {
            f.dVar26 = f.param_16
            952
        }
        954 -> {
            if ((b(((b(((b(((b((f.param_12) < (f.param_16))) != 0) && ((b((f.fVar37) < (0.5))) != 0))) != 0) && ((b(((b((f.fVar16) < (0.5))) != 0) && ((b(((b(((b(((b((f.fVar17) < (0.5))) != 0) && ((b((0.0) < (f.fVar18))) != 0))) != 0) && ((b((0.0) < (f.fVar17))) != 0))) != 0) && ((b(((b((f.fVar18) < (0.5))) != 0) && ((b((0.0) < (f.fVar16))) != 0))) != 0))) != 0))) != 0))) != 0) || ((b(((b(((b(((b((f.fVar18) < (2.0))) != 0) && ((b(((b((f.fVar17) < (2.0))) != 0) && ((b((f.fVar16) < (2.0))) != 0))) != 0))) != 0) && ((b(((b((5.0) < (f.param_8))) != 0) && ((b(((b(((b((5.0) < (f.param_7))) != 0) && ((b((5.0) < (f.param_6))) != 0))) != 0) && ((b((f.fVar37) < (0.5))) != 0))) != 0))) != 0))) != 0) || ((b(((b(((b(((b(((b((f.fVar37) < (DAT_0012cdf0))) != 0) && ((b((f.fVar16) < (1.0))) != 0))) != 0) && ((b((f.fVar18) < (1.0))) != 0))) != 0) && ((b(((b((f.fVar17) < (1.0))) != 0) && ((b((f.param_12) < (f.param_16))) != 0))) != 0))) != 0) && ((b(((b((f.param_12) < (f.param_17))) != 0) && ((b((f.param_17) < (4.0))) != 0))) != 0))) != 0))) != 0))) != 0) 0 else 953
        }
        955 -> {
            2
        }
        956 -> {
            if ((b((2.0) < (((kotlin.math.abs(f.param_16)) - (f.param_12))))) != 0) 955 else 954
        }
        957 -> {
            f.fVar19 = f32(f.param_12)
            956
        }
        958 -> {
            if ((b((f.param_14) < (0x241))) != 0) 847 else 957
        }
        959 -> {
            f.fVar31 = f32(f.param_12)
            958
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustmentrangeStep30(f: adjustmentrangeFrame, pc: Int): Int {
    return when (pc) {
        960 -> {
            f.fVar42 = f32(((f.param_18) - (f.param_16)))
            959
        }
        961 -> {
            f.fVar37 = f32(((f.param_17) - (f.param_16)))
            960
        }
        962 -> {
            f.dVar39 = f.param_16
            961
        }
        963 -> {
            f.fVar32 = f32(((f.param_5) - (f.param_4)))
            962
        }
        964 -> {
            f.dVar44 = f.param_5
            963
        }
        965 -> {
            f.dVar40 = f.param_3
            964
        }
        966 -> {
            f.dVar43 = f.param_4
            965
        }
        967 -> {
            f.fVar18 = f32(((f.param_17) - (f.param_8)))
            966
        }
        968 -> {
            f.fVar17 = f32(((f.param_17) - (f.param_7)))
            967
        }
        969 -> {
            f.fVar16 = f32(((f.param_17) - (f.param_6)))
            968
        }
        970 -> {
            f.fVar15 = f32(((f.param_16) - (f.param_5)))
            969
        }
        971 -> {
            f.fVar14 = f32(((f.param_16) - (f.param_4)))
            970
        }
        972 -> {
            f.fVar13 = f32(((f.param_16) - (f.param_3)))
            971
        }
        973 -> {
            f.fVar12 = f32(((f.param_4) - (f.param_5)))
            972
        }
        974 -> {
            f.fVar11 = f32(((f.param_3) - (f.param_4)))
            973
        }
        975 -> {
            f.fVar10 = f32(kotlin.math.abs(((f.param_4) - (f.param_3))))
            974
        }
        976 -> {
            f.fVar35 = f32(3.5)
            975
        }
        else -> error("bad C state: $pc")
    }
}

internal fun adjustment_range(param_1: Ptr, param_2: Double, param_3: Double, param_4: Double, param_5: Double, param_6: Double, param_7: Double, param_8: Double, param_9: Double, param_10: Double, param_11: Double, param_12: Double, param_13: Double, param_14: Int, param_15: Double, param_16: Double, param_17: Double, param_18: Double, param_19: Double, param_20: Double, param_21: Double, param_22: Double, param_23: Double, param_24: Double, param_25: Double, param_26: Int, param_27: Double, param_28: Double, param_29: Double, param_30: Double): Double {
    val f = adjustmentrangeFrame(param_1, f32(param_2), f32(param_3), f32(param_4), f32(param_5), f32(param_6), f32(param_7), f32(param_8), f32(param_9), f32(param_10), f32(param_11), f32(param_12), f32(param_13), param_14, f32(param_15), f32(param_16), f32(param_17), f32(param_18), f32(param_19), f32(param_20), f32(param_21), f32(param_22), f32(param_23), f32(param_24), f32(param_25), param_26, f32(param_27), f32(param_28), f32(param_29), f32(param_30))
    var pc = 976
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
            else -> error("bad C chunk: $pc")
        }
        if (pc == C_DONE) {
            return f.result
        }
    }
}

