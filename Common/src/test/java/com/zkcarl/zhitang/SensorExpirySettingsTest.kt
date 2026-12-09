package com.zkcarl.zhitang

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SensorExpirySettingsTest {
    @Test
    fun localExpiryStillDropsSamplesWhenTheSwitchIsOff() {
        assertTrue(SensorExpirySettings.dropLocallyExpiredSample(pastLocalEnd = true, ignoreSensorExpiry = false))
        assertFalse(SensorExpirySettings.dropLocallyExpiredSample(pastLocalEnd = false, ignoreSensorExpiry = false))
    }

    @Test
    fun localExpiryKeepsSamplesWhenTheSwitchIsOn() {
        assertFalse(SensorExpirySettings.dropLocallyExpiredSample(pastLocalEnd = true, ignoreSensorExpiry = true))
        assertFalse(SensorExpirySettings.dropLocallyExpiredSample(pastLocalEnd = false, ignoreSensorExpiry = true))
    }

    @Test
    fun ignoreExpiryCoversRequestedChineseCgMsButNotOttai() {
        assertFalse(SensorExpirySettings.supportsVendor(SensorVendor.OTTAI))
        assertTrue(SensorExpirySettings.supportsVendor(SensorVendor.SINOCARE))
        assertTrue(SensorExpirySettings.supportsVendor(SensorVendor.SIBIONICS))
        assertTrue(SensorExpirySettings.supportsVendor(SensorVendor.YUWELL))
        assertFalse(SensorExpirySettings.supportsVendor(SensorVendor.ABBOTT))
        assertFalse(SensorExpirySettings.supportsVendor(SensorVendor.DEXCOM))
    }
}
