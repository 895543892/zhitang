package com.zkcarl.zhitang

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import org.json.JSONObject
import org.junit.Assert.assertFalse
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import com.zkcarl.zhitang.data.SettingsExporter

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34], application = SettingsExporterSecretPrefsTests.TestApplication::class)
class SettingsExporterSecretPrefsTests {

    class TestApplication : Applic() {
        override fun onCreate() { /* No native initialization in the JVM harness. */ }
    }

    private fun stringEntry(value: String): JSONObject =
        JSONObject().put("type", "string").put("value", value)

    @Test
    fun vendorCredentialPreferencesAreNeverExported() {
        assertTrue(SettingsExporter.isSecretPreferenceFile("ican_cloud"))
        assertTrue(SettingsExporter.isSecretPreferenceFile("dexcom_share"))
        assertTrue(SettingsExporter.isSecretPreferenceFile("outbound_api"))
        assertTrue(SettingsExporter.isSecretPreferenceFile("zhitang_license"))
        assertTrue(SettingsExporter.isSecretPreferenceFile(com.zkcarl.zhitang.RestrictedMode.PREFS_NAME))
        assertFalse(SettingsExporter.isSecretPreferenceFile("com.zkcarl.zhitang_preferences"))
    }

    @Test
    fun accountTokensAreSecretPreferenceKeys() {
        assertTrue(SettingsExporter.isSecretPreferenceKey("mq_auth_token"))
        assertTrue(SettingsExporter.isSecretPreferenceKey("mq_auth_password"))
        assertTrue(SettingsExporter.isSecretPreferenceKey("mq_auth_phone"))
        assertTrue(SettingsExporter.isSecretPreferenceKey("ottai_access_token"))
        assertTrue(SettingsExporter.isSecretPreferenceKey("ottai_glucose_secret_key"))
        assertTrue(SettingsExporter.isSecretPreferenceKey("ottai_keya_ABC123"))
        assertTrue(SettingsExporter.isSecretPreferenceKey("nightscout_follower_secret"))
        assertTrue(SettingsExporter.isSecretPreferenceKey("mq_qr_content_SN1"))
        assertTrue(SettingsExporter.isSecretPreferenceKey("icanhealth_cloud_app_secret"))
        assertTrue(SettingsExporter.isSecretPreferenceKey("icanhealth_cloud_creds_json"))
        assertTrue(SettingsExporter.isSecretPreferenceKey("icanhealth_aes_key_global"))
        assertTrue(SettingsExporter.isSecretPreferenceKey("icanhealth_aes_key_SENSOR1"))
        assertFalse(SettingsExporter.isSecretPreferenceKey("mq_cloud_sync_enabled"))
        assertFalse(SettingsExporter.isSecretPreferenceKey("nightscout_follower_url"))
        assertFalse(SettingsExporter.isSecretPreferenceKey("icanhealth_cloud_app_id"))
    }

    @Test
    fun legacyBackupCannotRestoreSecretPreferences() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        context.getSharedPreferences("ican_cloud", Context.MODE_PRIVATE).edit().clear().commit()
        context.getSharedPreferences("com.zkcarl.zhitang_preferences", Context.MODE_PRIVATE).edit().clear().commit()

        val payload = JSONObject()
            .put(
                "ican_cloud",
                JSONObject().put(
                    "values",
                    JSONObject().put("ican_cloud_token", stringEntry("s3cret")),
                ),
            )
            .put(
                "com.zkcarl.zhitang_preferences",
                JSONObject().put(
                    "values",
                    JSONObject()
                        .put("some_key", stringEntry("keep"))
                        .put("mq_auth_token", stringEntry("leaked-token"))
                        .put("ottai_access_token", stringEntry("leaked-ottai"))
                        .put("nightscout_follower_secret", stringEntry("leaked-ns"))
                        .put("icanhealth_cloud_app_secret", stringEntry("leaked-ican-secret"))
                        .put("icanhealth_aes_key_SENSOR1", stringEntry("leaked-aes-key!!!!")),
                ),
            )

        SettingsExporter.importSharedPreferences(context, payload)

        assertFalse(
            context.getSharedPreferences("ican_cloud", Context.MODE_PRIVATE)
                .contains("ican_cloud_token"),
        )
        val prefs = context.getSharedPreferences("com.zkcarl.zhitang_preferences", Context.MODE_PRIVATE)
        assertEquals("keep", prefs.getString("some_key", ""))
        assertFalse(prefs.contains("mq_auth_token"))
        assertFalse(prefs.contains("ottai_access_token"))
        assertFalse(prefs.contains("nightscout_follower_secret"))
        assertFalse(prefs.contains("icanhealth_cloud_app_secret"))
        assertFalse(prefs.contains("icanhealth_aes_key_SENSOR1"))
    }
}