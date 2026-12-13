package com.zkcarl.zhitang.data.prediction

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class BasalProfileImportTests {

    @Test
    fun parsesBasalArrayWithClockTimes() {
        val json = """
            {"basal":[
              {"time":"00:00","value":0.8},
              {"time":"06:00","value":1.1},
              {"time":"22:00","value":0.7}
            ]}
        """.trimIndent()
        val profile = BasalProfileImport.fromJsonText(json)
        assertNotNull(profile)
        assertEquals(3, profile!!.blocks.size)
        assertEquals(0.8f, profile.rateAtMinute(0), 0.001f)
        assertEquals(1.1f, profile.rateAtMinute(6 * 60), 0.001f)
        assertEquals(0.7f, profile.rateAtMinute(22 * 60), 0.001f)
        assertTrue(profile.dailyTotalUnits() > 20f)
    }

    @Test
    fun parsesNightscoutStoreDefaultProfile() {
        val json = """
            {
              "defaultProfile":"MyProfile",
              "store":{
                "MyProfile":{
                  "basal":[
                    {"timeAsSeconds":0,"value":1.0},
                    {"timeAsSeconds":43200,"value":1.2}
                  ]
                }
              }
            }
        """.trimIndent()
        val profile = BasalProfileImport.fromJsonText(json)
        assertNotNull(profile)
        assertEquals(1.0f, profile!!.rateAtMinute(0), 0.001f)
        assertEquals(1.2f, profile.rateAtMinute(12 * 60), 0.001f)
    }

    @Test
    fun parsesNightscoutProfileArrayDocument() {
        val json = """
            [{
              "defaultProfile":"Home",
              "store":{
                "Home":{
                  "basal":[
                    {"time":"00:00","value":0.9},
                    {"time":"12:00","value":1.0}
                  ]
                }
              }
            }]
        """.trimIndent()
        val profile = BasalProfileImport.fromJsonText(json)
        assertNotNull(profile)
        assertEquals(0.9f, profile!!.rateAtMinute(0), 0.001f)
        assertEquals(1.0f, profile.rateAtMinute(12 * 60), 0.001f)
    }

    @Test
    fun rejectsGarbage() {
        assertEquals(null, BasalProfileImport.fromJsonText("{not a profile}"))
        assertEquals(null, BasalProfileImport.fromJsonText(""))
    }
}
