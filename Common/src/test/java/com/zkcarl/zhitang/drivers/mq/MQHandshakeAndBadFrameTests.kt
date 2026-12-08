package com.zkcarl.zhitang.drivers.mq

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class MQHandshakeAndBadFrameTests {
    private fun frame(cmd: Int, payload: ByteArray = ByteArray(0)): ByteArray {
        val f = ByteArray(MQConstants.FRAME_OVERHEAD + payload.size)
        f[0] = MQConstants.HEADER0
        f[1] = MQConstants.HEADER1
        f[2] = cmd.toByte()
        f[3] = payload.size.toByte()
        payload.copyInto(f, MQConstants.OFFSET_PAYLOAD)
        return MQCrc16.stamp(f, 0)
    }

    @Test
    fun beginWorkAndHeartbeatHandshakeFramesParse() {
        val begin = MQParser.parse(frame(MQConstants.CMD_NOTIFY_BEGIN_WORK.toInt(), byteArrayOf(0)))!!
        assertEquals(MQConstants.CMD_NOTIFY_BEGIN_WORK, begin.cmd)
        assertTrue(begin.crcValid)

        val heartbeat = MQParser.parse(frame(MQConstants.CMD_NOTIFY_WORKING.toInt()))!!
        assertEquals(MQConstants.CMD_NOTIFY_WORKING, heartbeat.cmd)
        assertEquals(0, heartbeat.len)
    }

    @Test
    fun confirmBuildersAnswerHandshakeCommands() {
        val confirm = MQParser.parse(MQParser.buildConfirm(MQConstants.CMD_NOTIFY_BEGIN_WORK))!!
        assertEquals(MQConstants.CMD_NOTIFY_BEGIN_WORK, confirm.cmd)
        assertTrue(confirm.crcValid)

        val withInit = MQParser.parse(MQParser.buildConfirmWithInit())!!
        assertEquals(MQConstants.CMD_WRITE_CONFIRM_WITH_INIT, withInit.cmd)
        val withoutInit = MQParser.parse(MQParser.buildConfirmWithoutInit())!!
        assertEquals(MQConstants.CMD_WRITE_CONFIRM_WITHOUT_INIT, withoutInit.cmd)
    }

    @Test
    fun garbageAndWrongMagicNeverLookLikeAHandshake() {
        assertNull(MQParser.parse(byteArrayOf(0x00, 0x01, 0x02, 0x03, 0x04, 0x05, 0x06)))
        val flipped = frame(MQConstants.CMD_NOTIFY_BEGIN_WORK.toInt(), byteArrayOf(0))
        flipped[0] = 0x5B
        assertNull(MQParser.parse(flipped))
        val emptyBg = MQParser.parse(frame(MQConstants.CMD_NOTIFY_BG_DATA.toInt(), ByteArray(3)))!!
        assertTrue(MQParser.parseBgRecords(emptyBg).isEmpty())
    }

    @Test
    fun capturedProtocolMarkersStayDistinctFromPlainBeginWork() {
        val protocol2 = MQParser.parse(byteArrayOf(0x5A, 0xA5.toByte(), 0x06, 0x01, 0x00, 0x91.toByte(), 0x7E))
        assertNotNull(protocol2)
        assertTrue(MQResetCommand.isProtocol02Marker(protocol2!!))
        val plain = MQParser.parse(frame(MQConstants.CMD_NOTIFY_BEGIN_WORK.toInt(), byteArrayOf(0)))!!
        assertFalse(MQResetCommand.isProtocol02Marker(plain))
    }
}
