package com.zkcarl.zhitang.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class MDnsManagerTests {
    @Test
    fun exactRegisteredServiceIsOwn() {
        assertTrue(isOwnNsdService("知糖-Pixel 9", "知糖-Pixel 9"))
    }

    @Test
    fun androidRenamedPeerIsNotOwn() {
        assertFalse(isOwnNsdService("知糖-Pixel 9 (2)", "知糖-Pixel 9"))
    }

    @Test
    fun noRegistrationMeansNoServiceIsOwn() {
        assertFalse(isOwnNsdService("知糖-Pixel 9", null))
    }

    @Test
    fun stripsCurrentAndLegacyServicePrefixes() {
        assertEquals("Pixel 9", stripMdnsPrefix("知糖-Pixel 9"))
        assertEquals("Pixel 9", stripMdnsPrefix("Zhitang-Pixel 9"))
        assertEquals("Pixel 9", stripMdnsPrefix("Pixel 9"))
    }
}
