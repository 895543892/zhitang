package com.zkcarl.zhitang.drivers.icanhealth

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import java.io.File
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class ICanCloudCredsMigrateTests {

    @Test
    fun plaintextCredsFileMigratesToEncryptedPrefsAndIsDeleted() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val prefs = context.getSharedPreferences("com.zkcarl.zhitang_preferences", Context.MODE_PRIVATE)
        prefs.edit().clear().commit()

        val json =
            """{"appId":"610001","appSecret":"migrate-secret","base":"https://iot.example/api/"}"""
        val file = File(context.filesDir, ICanCloudCredsLoader.CREDS_FILE_NAME)
        file.writeText(json)

        val migrated = ICanCloudCredsLoader.migratePlaintextCredsFile(context, prefs)
        assertEquals(1, migrated?.size)
        assertEquals("migrate-secret", migrated?.single()?.appSecret)
        assertFalse(file.exists())

        val stored = ICanHealthSecurePrefs.getCloudCredsJson(prefs)
        assertTrue(stored.contains("migrate-secret"))
        assertEquals("610001", prefs.getString(ICanHealthConstants.PREF_CLOUD_APP_ID, null))
        assertEquals("migrate-secret", ICanHealthSecurePrefs.getCloudAppSecret(prefs))

        val candidates = ICanCloudCredsLoader.load(context, prefs)
        assertTrue(candidates.any { it.appSecret == "migrate-secret" && it.appId == "610001" })
    }
}
