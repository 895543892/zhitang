package com.zkcarl.zhitang.shizuku

import org.junit.Assert.assertEquals
import org.junit.Test

class OemBackgroundProbeTests {
    @Test
    fun detectsCommonOemFamilies() {
        assertEquals(OemBackgroundProbe.Family.Xiaomi, OemBackgroundProbe.detectFamily("Xiaomi", "Redmi"))
        assertEquals(OemBackgroundProbe.Family.Huawei, OemBackgroundProbe.detectFamily("HUAWEI", "HONOR"))
        assertEquals(OemBackgroundProbe.Family.Oppo, OemBackgroundProbe.detectFamily("OPPO", "realme"))
        assertEquals(OemBackgroundProbe.Family.Vivo, OemBackgroundProbe.detectFamily("vivo", "iQOO"))
        assertEquals(OemBackgroundProbe.Family.Samsung, OemBackgroundProbe.detectFamily("samsung", "Samsung"))
        assertEquals(OemBackgroundProbe.Family.Stock, OemBackgroundProbe.detectFamily("Google", "google"))
    }
}
