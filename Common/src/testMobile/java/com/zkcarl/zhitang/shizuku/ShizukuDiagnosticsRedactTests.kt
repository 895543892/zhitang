package com.zkcarl.zhitang.shizuku

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ShizukuDiagnosticsRedactTests {
    @Test
    fun redactsMacEmailAndSerialAssignments() {
        val raw = """
            connected AA:BB:CC:DD:EE:FF
            user=test@example.com
            serial=OTTAI12345678
            sensorId=ABCDEF123456
            token=0123456789abcdef0123456789abcdef
        """.trimIndent()
        val out = ShizukuDiagnostics.redact(raw)
        assertFalse(out.contains("AA:BB:CC:DD:EE:FF"))
        assertFalse(out.contains("test@example.com"))
        assertFalse(out.contains("OTTAI12345678"))
        assertFalse(out.contains("ABCDEF123456"))
        assertTrue(out.contains("XX:XX:XX:XX:XX:XX"))
        assertTrue(out.contains("[email]"))
        assertTrue(out.contains("serial=[id]"))
        assertTrue(out.contains("[hex]"))
    }
}
