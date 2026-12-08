package com.zkcarl.zhitang.glucosemeter

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.Calendar

class VivaChekMeterSessionTest {

    @Test
    fun firstCommandAsksForTheUnit() {
        val session = VivaChekMeterSession()
        session.begin()
        assertTrue(session.take() contentEquals VivaChekMeterSession.CMD_GET_UNIT)
        assertEquals(null, session.take())
    }

    @Test
    fun unitReplyQueuesSerialThenFetch() {
        val session = VivaChekMeterSession()
        session.begin()
        session.take()
        session.onNotification(VivaChekMeterSession.hex("7B01200110AAAA0001117D"))
        assertFalse(session.mmol)
        assertTrue(session.take() contentEquals VivaChekMeterSession.CMD_GET_SERIAL)
        val serial = ByteArray(16) { i -> if (i < 6) "VGM56X"[i].code.toByte() else 0 }
        session.onNotification(VivaChekMeterSession.SERIAL_REPLY_PREFIX + serial + byteArrayOf(0x7D))
        assertEquals("VGM56X", session.serial)
        assertTrue(session.take() contentEquals VivaChekMeterSession.CMD_FETCH_ALL)
    }

    @Test
    fun glucoseRecordInMmolBecomesMgdlTenths() {
        val session = VivaChekMeterSession()
        session.begin()
        session.take()
        session.onNotification(VivaChekMeterSession.hex("7B01200110AAAA0001227D"))
        session.take()
        session.onNotification(recordFrame(year = 24, month = 3, day = 15, hour = 8, minute = 30, raw = 56, type = 0x11))
        val reading = session.takeReadings().single()
        assertEquals(56 * 18, reading.mgdlTenths)
        val cal = Calendar.getInstance()
        cal.timeInMillis = reading.timestampMillis
        assertEquals(2024, cal.get(Calendar.YEAR))
        assertEquals(Calendar.MARCH, cal.get(Calendar.MONTH))
        assertEquals(15, cal.get(Calendar.DAY_OF_MONTH))
        assertEquals(8, cal.get(Calendar.HOUR_OF_DAY))
        assertEquals(30, cal.get(Calendar.MINUTE))
    }

    @Test
    fun endOfRecordsClosesTheSession() {
        val session = VivaChekMeterSession()
        session.begin()
        session.onNotification(VivaChekMeterSession.END_OF_RECORDS)
        assertTrue(session.isDone())
        assertFalse(session.failed)
    }

    @Test
    fun packedFrameYieldsEveryRecordAndOldestFirst() {
        val session = VivaChekMeterSession()
        session.begin()
        session.take()
        session.onNotification(VivaChekMeterSession.hex("7B01200110AAAA0001117D"))
        val newer = recordPayload(year = 24, month = 3, day = 15, hour = 10, minute = 0, raw = 140, type = 0x11)
        val older = recordPayload(year = 24, month = 3, day = 14, hour = 8, minute = 0, raw = 100, type = 0x11)
        val packed = VivaChekMeterSession.hex("7B01200110DD550000") + newer + older + byteArrayOf(0x7D)
        session.onNotification(packed)
        val readings = session.takeReadingsOldestFirst()
        assertEquals(2, readings.size)
        assertEquals(1000, readings[0].mgdlTenths)
        assertEquals(1400, readings[1].mgdlTenths)
        assertTrue(readings[0].timestampMillis < readings[1].timestampMillis)
    }

    @Test
    fun nineteenByteFrameWithoutChecksumStillParses() {
        val session = VivaChekMeterSession()
        session.begin()
        val frame = VivaChekMeterSession.hex("7B01200110DD550000") +
            recordPayload(year = 24, month = 6, day = 1, hour = 7, minute = 15, raw = 88, type = 0x11) +
            byteArrayOf(0x7D)
        assertEquals(19, frame.size)
        session.onNotification(frame)
        assertEquals(1, session.takeReadingsOldestFirst().size)
    }

    @Test
    fun timeoutOnUnitSkipsAheadToSerial() {
        val session = VivaChekMeterSession()
        session.begin()
        session.take()
        session.onTimeout()
        assertEquals(VivaChekMeterSession.Stage.SERIAL, session.stage)
        assertTrue(session.take() contentEquals VivaChekMeterSession.CMD_GET_SERIAL)
    }

    private fun recordPayload(
        year: Int, month: Int, day: Int, hour: Int, minute: Int, raw: Int, type: Int,
    ): ByteArray = byteArrayOf(
        year.toByte(), month.toByte(), day.toByte(), hour.toByte(), minute.toByte(),
        (raw / 100).toByte(), (raw % 100).toByte(), 0, type.toByte(),
    )

    private fun recordFrame(
        year: Int, month: Int, day: Int, hour: Int, minute: Int, raw: Int, type: Int,
    ): ByteArray {
        val header = VivaChekMeterSession.hex("7B01200110DD550000")
        return header + recordPayload(year, month, day, hour, minute, raw, type) + byteArrayOf(0x00, 0x7D)
    }
}
