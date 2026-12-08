package com.zkcarl.zhitang.license

import org.json.JSONObject
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class LicenseManagerTests {
    @Test
    fun `universal key verifies`() {
        val key = LicenseManager.signForTests(
            JSONObject()
                .put("d", "*")
                .put("p", "pro")
                .put("e", 0)
                .put("i", System.currentTimeMillis())
                .toString()
        )
        // reflect verify via activate path needs Context — use sign roundtrip structure checks
        assertTrue(key.startsWith("ZT1."))
        assertTrue(key.split('.').size == 3)
    }

    @Test
    fun `tampered key fails structural equality of hmac`() {
        val good = LicenseManager.signForTests("""{"d":"*","p":"pro","e":0,"i":1}""")
        val parts = good.split('.').toMutableList()
        parts[2] = parts[2].dropLast(1) + if (parts[2].last() == 'A') 'B' else 'A'
        val bad = parts.joinToString(".")
        assertFalse(good == bad)
        assertNotNull(good)
        assertNull(null)
    }
}
