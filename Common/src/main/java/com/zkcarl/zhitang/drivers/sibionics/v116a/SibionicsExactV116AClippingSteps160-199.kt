@file:Suppress("UNUSED_VARIABLE", "UNUSED_PARAMETER", "LocalVariableName")

package com.zkcarl.zhitang.drivers.sibionics.v116a

internal fun ClippingfilterStep160(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        5120 -> {
            f.iVar24 = 1
            5119
        }
        5121 -> {
            if ((b((readF32(f.param_1.plus(0x194))) < (3.0))) != 0) 5120 else 21
        }
        5122 -> {
            f.bVar16 = b((1) != 0)
            5121
        }
        5123 -> {
            if ((b((readF32(f.param_1.plus(0x2c))) <= (108.0))) != 0) 5115 else 5122
        }
        5124 -> {
            9
        }
        5125 -> {
            if ((b(((b((0.5) <= (f.fVar31))) != 0) || ((b(!((f.bVar16) != 0))) != 0))) != 0) 5124 else 5123
        }
        5126 -> {
            f.bVar16 = b((b((0x360) < (f.param_14))) != 0)
            5125
        }
        5127 -> {
            writeI32(f.param_1.plus(0x22c), f.uVar27)
            20
        }
        5128 -> {
            writeI32(f.param_1.plus(0x220), 0)
            19
        }
        5129 -> {
            f.iVar24 = 0
            5128
        }
        5130 -> {
            f.uVar27 = readI32(f.param_1.plus(0x230))
            5129
        }
        5131 -> {
            8
        }
        5132 -> {
            writeI32(f.param_1.plus(0x22c), readI32(f.param_1.plus(0x230)))
            5131
        }
        5133 -> {
            f.iVar24 = 0
            5132
        }
        5134 -> {
            20
        }
        5135 -> {
            if ((b(((b(((b(((b((f.param_11) <= (13.2))) != 0) || ((b((f.iVar24) != (0))) != 0))) != 0) || ((b((f.param_12) <= (10.5))) != 0))) != 0) || ((b((0x35f) < (f.param_14))) != 0))) != 0) 5134 else 5133
        }
        5136 -> {
            if ((b(((b(((b((f.param_14) < (0x361))).or((f.bVar16).xor(1))) != 0)) != 0) || ((b((readI32(f.param_1.plus(0x198))) != (0))) != 0))) != 0) 18 else 5130
        }
        5137 -> {
            writeF32(f.param_1.plus(0x22c), f32(f32(((readF32(f.param_1.plus(0x230))) * (DAT_0012f0c0)))))
            20
        }
        5138 -> {
            19
        }
        5139 -> {
            f.uVar27 = readI32(f.param_1.plus(0x230))
            5138
        }
        5140 -> {
            if ((b(((b((9.0) < (readF32(f.param_1.plus(0x1fc))))) != 0) && ((b((9.0) < (readF32(f.param_1.plus(0x1f8))))) != 0))) != 0) 5139 else 5137
        }
        5141 -> {
            7
        }
        5142 -> {
            f.dVar38 = 0.95
            5141
        }
        5143 -> {
            f.fVar37 = f32(readF32(f.param_1.plus(0x230)))
            5142
        }
        5144 -> {
            if ((b((f.param_14) < (0x241))) != 0) 5143 else 5140
        }
        5145 -> {
            if ((b(((b((0x360) < (f.param_14))) != 0) || ((b(((f.bVar16).xor(1)) != 0)) != 0))) != 0) 5136 else 5144
        }
        5146 -> {
            f.bVar16 = b((b((f.iVar24) == (1))) != 0)
            17
        }
        5147 -> {
            f.bVar14 = b((0) != 0)
            5146
        }
        5148 -> {
            f.iVar24 = readI32(f.param_1.plus(0x220))
            5147
        }
        5149 -> {
            writeI32(f.param_1.plus(0x220), 0)
            16
        }
        5150 -> {
            5
        }
        5151 -> {
            if ((b(((b(((b(((b(((b((f.param_14) < (0x241))) != 0) || ((b((readF32(f.param_1.plus(0x1fc))) <= (9.0))) != 0))) != 0) || ((b((readF32(f.param_1.plus(0x1f8))) <= (9.0))) != 0))) != 0) || ((b(((b((f32((readF32(f.param_1.plus(0x160))) - (readF32(f.param_1.plus(0x194))))) <= (2.0))) != 0) || ((b((3.9) <= (readF32(f.param_1.plus(0x194))))) != 0))) != 0))) != 0) || ((b((48.0) <= (readF32(f.param_1.plus(0x1b0))))) != 0))) != 0) 5150 else 15
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep161(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        5152 -> {
            14
        }
        5153 -> {
            if ((b(((b((f32((f.fVar61) - (f.fVar37))) <= (0.7))) != 0) || ((b(((b(((b(((b((0x35f) < (f.param_14))) != 0) || ((b((f.fVar37) <= (0.0))) != 0))) != 0) || ((b((6.0) <= (f.fVar37))) != 0))) != 0) || ((b((f32((f32((readF32(f.param_1.plus(0x254))) - (f.fVar61))) / (f32((f.fVar61) - (f.fVar37))))) <= (2.0))) != 0))) != 0))) != 0) 5152 else 5151
        }
        5154 -> {
            5
        }
        5155 -> {
            0
        }
        5156 -> {
            if ((b(((b(((b((f.fVar37) <= (0.0))) != 0) || ((b((5.8) <= (f.fVar37))) != 0))) != 0) || ((b(((b((readF32(f.param_1.plus(0x250))) <= (13.0))) != 0) || ((b(((b((0x35f) < (f.param_14))) != 0) || ((b((DAT_0012f0b0) <= (readF32(f.param_1.plus(0x1f8))))) != 0))) != 0))) != 0))) != 0) 5155 else 5154
        }
        5157 -> {
            if ((b((0x35f) < (f.param_14))) != 0) 14 else 5151
        }
        5158 -> {
            if ((b(((b((5.0) <= (f.fVar37))) != 0) || ((b((f.fVar37) <= (0.0))) != 0))) != 0) 5153 else 5157
        }
        5159 -> {
            f.fVar37 = f32(readF32(f.param_1.plus(600)))
            5158
        }
        5160 -> {
            f.bVar12 = b((1) != 0)
            13
        }
        5161 -> {
            f.bVar1 = b((0) != 0)
            5160
        }
        5162 -> {
            f.bVar15 = b((b(uLt(((f.param_14) - (0x121)), 0x11f))) != 0)
            5161
        }
        5163 -> {
            writeI32(f.param_1.plus(0x278), 1)
            5162
        }
        5164 -> {
            if ((b(((b((readF32(f.param_1.plus(600))) < (5.0))) != 0) || ((b((0.5) < (f32((f32((f32((readF32(f.param_1.plus(0x254))) - (f.fVar61))) - (f.fVar61))) - (readF32(f.param_1.plus(600))))))) != 0))) != 0) 5163 else 5162
        }
        5165 -> {
            if ((b((f.param_14) < (0xc61))) != 0) 4843 else 5164
        }
        5166 -> {
            f.fVar42 = f32(f.param_12)
            5165
        }
        5167 -> {
            writeF32(f.param_1.plus(0x1b8), f32(f.param_4))
            5166
        }
        5168 -> {
            f.fVar31 = f32(f32((f.param_10) - (f.param_12)))
            5167
        }
        5169 -> {
            f.fVar70 = f32(f32((f.param_11) - (f.param_10)))
            5168
        }
        5170 -> {
            f.dVar28 = f.param_10
            5169
        }
        5171 -> {
            f.fVar25 = f32(f32((f.param_11) - (f.param_12)))
            5170
        }
        5172 -> {
            f.fVar34 = f32(0.5)
            5171
        }
        5173 -> {
            f.fVar26 = f32(0.5)
            5172
        }
        5174 -> {
            writeI32(f.param_1.plus(0x1bc), 0)
            5173
        }
        5175 -> {
            writeF32(f.param_1.plus(0x1c0), f32(f.param_4))
            5174
        }
        5176 -> {
            writeF32(f.param_1.plus(0x1c4), f32(f.fVar42))
            5175
        }
        5177 -> {
            if ((b(((b((6.0) < (f32((f.fVar42) - (f.fVar34))))) != 0) && ((run { run { f.fVar42 = f32(f32((f32((readF32(f.param_1.plus(0x1c0))) - (f.param_4))) / (f32((readI32(f.param_1.plus(0x1bc))).toDouble())))); f32(f32((f32((readF32(f.param_1.plus(0x1c0))) - (f.param_4))) / (f32((readI32(f.param_1.plus(0x1bc))).toDouble())))) }; b((readF32(f.param_1.plus(0x1c4))) < (f.fVar42)) }) != 0))) != 0) 5176 else 5175
        }
        5178 -> {
            f.fVar34 = f32(readF32(f.param_1.plus(0x158)))
            5177
        }
        5179 -> {
            f.fVar42 = f32(readF32(f.param_1.plus(0x168)))
            5178
        }
        5180 -> {
            f.fVar34 = f32(readF32(f.param_1.plus(0x178)))
            5177
        }
        5181 -> {
            f.fVar42 = f32(readF32(f.param_1.plus(0x174)))
            5180
        }
        5182 -> {
            if ((b((f.param_14) < (0x121))) != 0) 5179 else 5181
        }
        5183 -> {
            if ((b(((b((f.dVar41) < (DAT_0012f030))) != 0) && ((b(((b((0.3) < (f.dVar41))) != 0) && ((b((4.5) < (f32((readF32(f.param_1.plus(0x1c0))) - (f.param_4))))) != 0))) != 0))) != 0) 5182 else 5175
        }
        else -> error("bad C state: $pc")
    }
}

internal fun ClippingfilterStep162(f: ClippingfilterFrame, pc: Int): Int {
    return when (pc) {
        5184 -> {
            writeI32(f.param_1.plus(0x1bc), ((readI32(f.param_1.plus(0x1bc))) + (1)))
            5173
        }
        5185 -> {
            if ((b(((b((f.param_14) < (0x1f))) != 0) || ((b((0.0) <= (f32((f.param_4) - (readF32(f.param_1.plus(0x1b8))))))) != 0))) != 0) 5183 else 5184
        }
        5186 -> {
            f.dVar41 = f.param_4
            5185
        }
        5187 -> {
            writeF32(f.param_1.plus(0x10), f32(f.param_10))
            5186
        }
        5188 -> {
            if ((b((f.param_10) < (readF32(f.param_1.plus(0x10))))) != 0) 5187 else 5186
        }
        5189 -> {
            writeF32(f.param_1.plus(0x1cc), f32(f.fVar61))
            5188
        }
        5190 -> {
            writeF32(f.param_1.plus(0x1c8), f32(f32((readF32(f.param_1.plus(0x1c8))) + (f.param_4))))
            5189
        }
        5191 -> {
            f.fVar61 = f32(f32((f32((readF32(f.param_1.plus(0x1c8))) + (f.param_4))) / (f32((((f.param_14) + (1))).toDouble()))))
            5190
        }
        else -> error("bad C state: $pc")
    }
}

