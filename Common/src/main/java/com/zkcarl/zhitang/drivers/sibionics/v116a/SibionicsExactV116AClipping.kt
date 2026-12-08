@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "LocalVariableName")

package com.zkcarl.zhitang.drivers.sibionics.v116a

internal class ClippingfilterFrame(var param_1: Ptr, var param_2: Ptr, var param_3: Ptr, var param_4: Double, var param_5: Double, var param_6: Double, var param_7: Double, var param_8: Double, var param_9: Double, var param_10: Double, var param_11: Double, var param_12: Double, var param_13: Double, var param_14: Int) {
    var bVar1: Int = 0
    var pjVar2: Ptr = Ptr(ByteArray(0), 0)
    var pjVar3: Ptr = Ptr(ByteArray(0), 0)
    var pjVar4: Ptr = Ptr(ByteArray(0), 0)
    var iVar5: Int = 0
    var uVar6: Int = 0
    var iVar7: Int = 0
    var lVar8: Long = 0L
    var lVar9: Long = 0L
    var lVar10: Long = 0L
    var uVar11: Long = 0L
    var bVar12: Int = 0
    var bVar13: Int = 0
    var bVar14: Int = 0
    var bVar15: Int = 0
    var bVar16: Int = 0
    var bVar17: Int = 0
    var lVar18: Long = 0L
    var iVar19: Int = 0
    var iVar20: Int = 0
    var iVar21: Int = 0
    var iVar22: Int = 0
    var iVar23: Int = 0
    var iVar24: Int = 0
    var fVar25: Double = 0.0
    var fVar26: Double = 0.0
    var uVar27: Int = 0
    var dVar28: Double = 0.0
    var dVar29: Double = 0.0
    var dVar30: Double = 0.0
    var fVar31: Double = 0.0
    var fVar32: Double = 0.0
    var fVar33: Double = 0.0
    var fVar34: Double = 0.0
    var fVar35: Double = 0.0
    var dVar36: Double = 0.0
    var fVar37: Double = 0.0
    var dVar38: Double = 0.0
    var dVar39: Double = 0.0
    var fVar40: Double = 0.0
    var dVar41: Double = 0.0
    var fVar42: Double = 0.0
    var fVar43: Double = 0.0
    var fVar44: Double = 0.0
    var dVar45: Double = 0.0
    var fVar46: Double = 0.0
    var fVar47: Double = 0.0
    var fVar48: Double = 0.0
    var dVar49: Double = 0.0
    var auVar50: Double = 0.0
    var dVar51: Double = 0.0
    var dVar52: Double = 0.0
    var auVar53: Double = 0.0
    var auVar54: Double = 0.0
    var auVar55: Double = 0.0
    var auVar56: Double = 0.0
    var auVar57: Double = 0.0
    var auVar58: Double = 0.0
    var auVar59: Double = 0.0
    var auVar60: Double = 0.0
    var fVar61: Double = 0.0
    var fVar62: Double = 0.0
    var fVar63: Double = 0.0
    var fVar64: Double = 0.0
    var fVar65: Double = 0.0
    var fVar66: Double = 0.0
    var fVar67: Double = 0.0
    var fVar68: Double = 0.0
    var fVar69: Double = 0.0
    var fVar70: Double = 0.0
    var fVar71: Double = 0.0
    var fVar72: Double = 0.0
    var fVar73: Double = 0.0
    var fVar74: Double = 0.0
    var dVar75: Double = 0.0
    var fVar76: Double = 0.0
    var fVar77: Double = 0.0
    var dVar78: Double = 0.0
    var fVar79: Double = 0.0
    var fVar80: Double = 0.0
    var fVar81: Double = 0.0
    var dVar82: Double = 0.0
    var fVar83: Double = 0.0
    var fVar84: Double = 0.0
    var fVar85: Double = 0.0
    var fVar86: Double = 0.0
    var dVar87: Double = 0.0
    var fVar88: Double = 0.0
    var dVar89: Double = 0.0
    var fVar90: Double = 0.0
    var fVar91: Double = 0.0
    var fVar93: Double = 0.0
    var fVar94: Double = 0.0
    var local_1a0: Ptr = Ptr(ByteArray(0), 0)
    var local_17c: Double = 0.0
    var result: Int = 0
}

internal fun Clipping_filter(param_1: Ptr, param_2: Ptr, param_3: Ptr, param_4: Double, param_5: Double, param_6: Double, param_7: Double, param_8: Double, param_9: Double, param_10: Double, param_11: Double, param_12: Double, param_13: Double, param_14: Int): Int {
    val f = ClippingfilterFrame(param_1, param_2, param_3, f32(param_4), f32(param_5), f32(param_6), f32(param_7), f32(param_8), f32(param_9), f32(param_10), f32(param_11), f32(param_12), f32(param_13), param_14)
    var pc = 5191
    while (true) {
        pc = when (pc / 32) {
            0 -> ClippingfilterStep0(f, pc)
            1 -> ClippingfilterStep1(f, pc)
            2 -> ClippingfilterStep2(f, pc)
            3 -> ClippingfilterStep3(f, pc)
            4 -> ClippingfilterStep4(f, pc)
            5 -> ClippingfilterStep5(f, pc)
            6 -> ClippingfilterStep6(f, pc)
            7 -> ClippingfilterStep7(f, pc)
            8 -> ClippingfilterStep8(f, pc)
            9 -> ClippingfilterStep9(f, pc)
            10 -> ClippingfilterStep10(f, pc)
            11 -> ClippingfilterStep11(f, pc)
            12 -> ClippingfilterStep12(f, pc)
            13 -> ClippingfilterStep13(f, pc)
            14 -> ClippingfilterStep14(f, pc)
            15 -> ClippingfilterStep15(f, pc)
            16 -> ClippingfilterStep16(f, pc)
            17 -> ClippingfilterStep17(f, pc)
            18 -> ClippingfilterStep18(f, pc)
            19 -> ClippingfilterStep19(f, pc)
            20 -> ClippingfilterStep20(f, pc)
            21 -> ClippingfilterStep21(f, pc)
            22 -> ClippingfilterStep22(f, pc)
            23 -> ClippingfilterStep23(f, pc)
            24 -> ClippingfilterStep24(f, pc)
            25 -> ClippingfilterStep25(f, pc)
            26 -> ClippingfilterStep26(f, pc)
            27 -> ClippingfilterStep27(f, pc)
            28 -> ClippingfilterStep28(f, pc)
            29 -> ClippingfilterStep29(f, pc)
            30 -> ClippingfilterStep30(f, pc)
            31 -> ClippingfilterStep31(f, pc)
            32 -> ClippingfilterStep32(f, pc)
            33 -> ClippingfilterStep33(f, pc)
            34 -> ClippingfilterStep34(f, pc)
            35 -> ClippingfilterStep35(f, pc)
            36 -> ClippingfilterStep36(f, pc)
            37 -> ClippingfilterStep37(f, pc)
            38 -> ClippingfilterStep38(f, pc)
            39 -> ClippingfilterStep39(f, pc)
            40 -> ClippingfilterStep40(f, pc)
            41 -> ClippingfilterStep41(f, pc)
            42 -> ClippingfilterStep42(f, pc)
            43 -> ClippingfilterStep43(f, pc)
            44 -> ClippingfilterStep44(f, pc)
            45 -> ClippingfilterStep45(f, pc)
            46 -> ClippingfilterStep46(f, pc)
            47 -> ClippingfilterStep47(f, pc)
            48 -> ClippingfilterStep48(f, pc)
            49 -> ClippingfilterStep49(f, pc)
            50 -> ClippingfilterStep50(f, pc)
            51 -> ClippingfilterStep51(f, pc)
            52 -> ClippingfilterStep52(f, pc)
            53 -> ClippingfilterStep53(f, pc)
            54 -> ClippingfilterStep54(f, pc)
            55 -> ClippingfilterStep55(f, pc)
            56 -> ClippingfilterStep56(f, pc)
            57 -> ClippingfilterStep57(f, pc)
            58 -> ClippingfilterStep58(f, pc)
            59 -> ClippingfilterStep59(f, pc)
            60 -> ClippingfilterStep60(f, pc)
            61 -> ClippingfilterStep61(f, pc)
            62 -> ClippingfilterStep62(f, pc)
            63 -> ClippingfilterStep63(f, pc)
            64 -> ClippingfilterStep64(f, pc)
            65 -> ClippingfilterStep65(f, pc)
            66 -> ClippingfilterStep66(f, pc)
            67 -> ClippingfilterStep67(f, pc)
            68 -> ClippingfilterStep68(f, pc)
            69 -> ClippingfilterStep69(f, pc)
            70 -> ClippingfilterStep70(f, pc)
            71 -> ClippingfilterStep71(f, pc)
            72 -> ClippingfilterStep72(f, pc)
            73 -> ClippingfilterStep73(f, pc)
            74 -> ClippingfilterStep74(f, pc)
            75 -> ClippingfilterStep75(f, pc)
            76 -> ClippingfilterStep76(f, pc)
            77 -> ClippingfilterStep77(f, pc)
            78 -> ClippingfilterStep78(f, pc)
            79 -> ClippingfilterStep79(f, pc)
            80 -> ClippingfilterStep80(f, pc)
            81 -> ClippingfilterStep81(f, pc)
            82 -> ClippingfilterStep82(f, pc)
            83 -> ClippingfilterStep83(f, pc)
            84 -> ClippingfilterStep84(f, pc)
            85 -> ClippingfilterStep85(f, pc)
            86 -> ClippingfilterStep86(f, pc)
            87 -> ClippingfilterStep87(f, pc)
            88 -> ClippingfilterStep88(f, pc)
            89 -> ClippingfilterStep89(f, pc)
            90 -> ClippingfilterStep90(f, pc)
            91 -> ClippingfilterStep91(f, pc)
            92 -> ClippingfilterStep92(f, pc)
            93 -> ClippingfilterStep93(f, pc)
            94 -> ClippingfilterStep94(f, pc)
            95 -> ClippingfilterStep95(f, pc)
            96 -> ClippingfilterStep96(f, pc)
            97 -> ClippingfilterStep97(f, pc)
            98 -> ClippingfilterStep98(f, pc)
            99 -> ClippingfilterStep99(f, pc)
            100 -> ClippingfilterStep100(f, pc)
            101 -> ClippingfilterStep101(f, pc)
            102 -> ClippingfilterStep102(f, pc)
            103 -> ClippingfilterStep103(f, pc)
            104 -> ClippingfilterStep104(f, pc)
            105 -> ClippingfilterStep105(f, pc)
            106 -> ClippingfilterStep106(f, pc)
            107 -> ClippingfilterStep107(f, pc)
            108 -> ClippingfilterStep108(f, pc)
            109 -> ClippingfilterStep109(f, pc)
            110 -> ClippingfilterStep110(f, pc)
            111 -> ClippingfilterStep111(f, pc)
            112 -> ClippingfilterStep112(f, pc)
            113 -> ClippingfilterStep113(f, pc)
            114 -> ClippingfilterStep114(f, pc)
            115 -> ClippingfilterStep115(f, pc)
            116 -> ClippingfilterStep116(f, pc)
            117 -> ClippingfilterStep117(f, pc)
            118 -> ClippingfilterStep118(f, pc)
            119 -> ClippingfilterStep119(f, pc)
            120 -> ClippingfilterStep120(f, pc)
            121 -> ClippingfilterStep121(f, pc)
            122 -> ClippingfilterStep122(f, pc)
            123 -> ClippingfilterStep123(f, pc)
            124 -> ClippingfilterStep124(f, pc)
            125 -> ClippingfilterStep125(f, pc)
            126 -> ClippingfilterStep126(f, pc)
            127 -> ClippingfilterStep127(f, pc)
            128 -> ClippingfilterStep128(f, pc)
            129 -> ClippingfilterStep129(f, pc)
            130 -> ClippingfilterStep130(f, pc)
            131 -> ClippingfilterStep131(f, pc)
            132 -> ClippingfilterStep132(f, pc)
            133 -> ClippingfilterStep133(f, pc)
            134 -> ClippingfilterStep134(f, pc)
            135 -> ClippingfilterStep135(f, pc)
            136 -> ClippingfilterStep136(f, pc)
            137 -> ClippingfilterStep137(f, pc)
            138 -> ClippingfilterStep138(f, pc)
            139 -> ClippingfilterStep139(f, pc)
            140 -> ClippingfilterStep140(f, pc)
            141 -> ClippingfilterStep141(f, pc)
            142 -> ClippingfilterStep142(f, pc)
            143 -> ClippingfilterStep143(f, pc)
            144 -> ClippingfilterStep144(f, pc)
            145 -> ClippingfilterStep145(f, pc)
            146 -> ClippingfilterStep146(f, pc)
            147 -> ClippingfilterStep147(f, pc)
            148 -> ClippingfilterStep148(f, pc)
            149 -> ClippingfilterStep149(f, pc)
            150 -> ClippingfilterStep150(f, pc)
            151 -> ClippingfilterStep151(f, pc)
            152 -> ClippingfilterStep152(f, pc)
            153 -> ClippingfilterStep153(f, pc)
            154 -> ClippingfilterStep154(f, pc)
            155 -> ClippingfilterStep155(f, pc)
            156 -> ClippingfilterStep156(f, pc)
            157 -> ClippingfilterStep157(f, pc)
            158 -> ClippingfilterStep158(f, pc)
            159 -> ClippingfilterStep159(f, pc)
            160 -> ClippingfilterStep160(f, pc)
            161 -> ClippingfilterStep161(f, pc)
            162 -> ClippingfilterStep162(f, pc)
            else -> error("bad C chunk: $pc")
        }
        if (pc == C_DONE) {
            return f.result
        }
    }
}
