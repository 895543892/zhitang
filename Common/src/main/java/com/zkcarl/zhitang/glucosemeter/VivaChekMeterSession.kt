package com.zkcarl.zhitang.glucosemeter

import androidx.annotation.Keep
import java.util.ArrayDeque
import java.util.Calendar
import java.util.UUID

/**
 * VivaChek UART used by Ottai VGM56 / VivaGuard V20 (and the Keto-Mojo GK+).
 *
 * The meter has no Glucose Service 0x1808. History goes over a serial-style
 * pair: write 0003cdd2, notify 0003cdd1. Frames are `7B … 7D`.
 *
 * Commands and the 9-byte record layout were established independently on
 * VivaChek hardware (unit, serial, fetch-all). Glucose-only meters still
 * use type 0x11; ketone types are ignored here.
 */
@Keep
class VivaChekMeterSession {

    enum class Stage { IDLE, UNIT, SERIAL, RECORDS, DONE }

    data class Reading(val timestampMillis: Long, val mgdlTenths: Int)

    private val outbox = ArrayDeque<ByteArray>()
    private val pending = ArrayList<Reading>()
    private val buffer = ArrayList<Byte>()
    var stage = Stage.IDLE
        private set
    var mmol = false
        private set
    var serial: String? = null
        private set
    var framesSeen = 0
        private set
    var glucoseSeen = 0
        private set
    var unknownTypes = 0
        private set
    var failed = false
        private set

    fun reset() {
        outbox.clear()
        pending.clear()
        buffer.clear()
        stage = Stage.IDLE
        mmol = false
        serial = null
        framesSeen = 0
        glucoseSeen = 0
        unknownTypes = 0
        failed = false
    }

    fun begin() {
        reset()
        stage = Stage.UNIT
        outbox.add(CMD_GET_UNIT.copyOf())
    }

    fun take(): ByteArray? = outbox.poll()

    fun takeReadings(): List<Reading> = snapshotReadings()

    /** Oldest first so native lastTime can advance without dropping history. */
    fun takeReadingsOldestFirst(): List<Reading> {
        val out = snapshotReadings().sortedWith(compareBy({ it.timestampMillis }, { it.mgdlTenths }))
        pending.clear()
        return out
    }

    fun snapshotReadings(): List<Reading> = ArrayList(pending)

    fun isDone(): Boolean = stage == Stage.DONE

    /** Advance if the meter stays silent on the current command. */
    fun onTimeout() {
        when (stage) {
            Stage.UNIT -> {
                stage = Stage.SERIAL
                outbox.add(CMD_GET_SERIAL.copyOf())
            }
            Stage.SERIAL -> {
                stage = Stage.RECORDS
                outbox.add(CMD_FETCH_ALL.copyOf())
            }
            Stage.RECORDS -> {
                failed = pending.isEmpty() && glucoseSeen == 0
                stage = Stage.DONE
            }
            else -> {}
        }
    }

    fun onNotification(value: ByteArray?) {
        if (value == null || value.isEmpty() || stage == Stage.DONE) return
        for (b in value) buffer.add(b)
        if (buffer.size > MAX_BUFFER) buffer.subList(0, buffer.size - MAX_BUFFER / 2).clear()
        drainFrames()
    }

    private fun drainFrames() {
        while (true) {
            val start = buffer.indexOf(FRAME_START)
            if (start < 0) {
                buffer.clear()
                return
            }
            if (start > 0) buffer.subList(0, start).clear()
            val end = buffer.indexOf(FRAME_END)
            if (end < 0) return
            val frame = ByteArray(end + 1)
            for (i in 0..end) frame[i] = buffer[i]
            buffer.subList(0, end + 1).clear()
            handleFrame(frame)
        }
    }

    private fun handleFrame(frame: ByteArray) {
        framesSeen++
        if (startsWith(frame, UNIT_REPLY_PREFIX) && frame.size > UNIT_REPLY_PREFIX.size) {
            mmol = frame[UNIT_REPLY_PREFIX.size] == UNIT_MMOL
            if (stage == Stage.UNIT) {
                stage = Stage.SERIAL
                outbox.add(CMD_GET_SERIAL.copyOf())
            }
            return
        }
        if (startsWith(frame, SERIAL_REPLY_PREFIX) && frame.size >= SERIAL_REPLY_PREFIX.size + 16) {
            serial = decodeAscii(frame, SERIAL_REPLY_PREFIX.size, 16)
            if (stage == Stage.UNIT || stage == Stage.SERIAL) {
                stage = Stage.RECORDS
                outbox.add(CMD_FETCH_ALL.copyOf())
            }
            return
        }
        if (frame.contentEquals(END_OF_RECORDS)) {
            stage = Stage.DONE
            return
        }
        parseRecord(frame)
    }

    private fun parseRecord(frame: ByteArray) {
        // 7B + 9-byte header + one or more 9-byte records + optional pad + 7D
        if (frame.size < 19) return
        val end = frame.size - 1
        var offset = 9
        var parsed = 0
        while (offset + 9 <= end) {
            if (parsePayload(frame.copyOfRange(offset, offset + 9))) parsed++
            offset += 9
        }
        if (parsed == 0 && offset == 9) unknownTypes++
    }

    private fun parsePayload(payload: ByteArray): Boolean {
        if (payload.size < 9) return false
        val type = payload[8].toInt() and 0xff
        if (type == TYPE_KETONE || type == TYPE_KETONE_GKI ||
            type == TYPE_GLUCOSE_QC || type == TYPE_KETONE_QC
        ) {
            return false
        }
        if (!isGlucoseType(type)) {
            unknownTypes++
            return false
        }
        val year = 2000 + (payload[0].toInt() and 0xff)
        val month = payload[1].toInt() and 0xff
        val day = payload[2].toInt() and 0xff
        val hour = payload[3].toInt() and 0xff
        val minute = payload[4].toInt() and 0xff
        val raw = (payload[5].toInt() and 0xff) * 100 + (payload[6].toInt() and 0xff)
        if (raw <= 0 || month !in 1..12 || day !in 1..31 || hour !in 0..23 || minute !in 0..59) return false
        val cal = Calendar.getInstance()
        cal.set(year, month - 1, day, hour, minute, 0)
        cal.set(Calendar.MILLISECOND, 0)
        if (cal.get(Calendar.YEAR) != year || cal.get(Calendar.MONTH) != month - 1 ||
            cal.get(Calendar.DAY_OF_MONTH) != day) return false
        val mgdlTenths = if (mmol) raw * 18 else raw * 10
        val key = Reading(cal.timeInMillis, mgdlTenths)
        if (pending.any { it.timestampMillis == key.timestampMillis && it.mgdlTenths == key.mgdlTenths }) {
            return true
        }
        glucoseSeen++
        pending.add(key)
        return true
    }

    companion object {
        val SERVICE_UUID: UUID = UUID.fromString("0003cdd0-0000-1000-8000-00805f9b0131")
        const val NOTIFY_CHAR_UUID = "0003cdd1-0000-1000-8000-00805f9b0131"
        const val WRITE_CHAR_UUID = "0003cdd2-0000-1000-8000-00805f9b0131"

        private const val MAX_BUFFER = 64 * 1024
        private const val FRAME_START: Byte = 0x7B
        private const val FRAME_END: Byte = 0x7D
        private const val TYPE_GLUCOSE = 0x11
        private const val TYPE_GLUCOSE_GKI = 0x12
        private const val TYPE_KETONE = 0x55
        private const val TYPE_KETONE_GKI = 0x56
        private const val TYPE_GLUCOSE_QC = 0x22
        private const val TYPE_KETONE_QC = 0x66
        private const val UNIT_MMOL: Byte = 0x22

        private fun isGlucoseType(type: Int): Boolean {
            return type == TYPE_GLUCOSE || type == TYPE_GLUCOSE_GKI ||
                type == 0x00 || type == 0x01 || type == 0x02 || type == 0x10
        }

        val CMD_GET_UNIT: ByteArray = hex("7B01100120AA55000002010D087D")
        val CMD_GET_SERIAL: ByteArray = hex("7B0110012077550000010B0B047D")
        val CMD_FETCH_ALL: ByteArray = hex("7B01100120DD550000030A060C7D")
        val END_OF_RECORDS: ByteArray = hex("7B01200110D16600000B0903047D")
        val UNIT_REPLY_PREFIX: ByteArray = hex("7B01200110AAAA0001")
        val SERIAL_REPLY_PREFIX: ByteArray = hex("7B0120011077AA0010")

        fun hex(s: String): ByteArray {
            val out = ByteArray(s.length / 2)
            var i = 0
            while (i < s.length) {
                out[i / 2] = s.substring(i, i + 2).toInt(16).toByte()
                i += 2
            }
            return out
        }

        private fun startsWith(frame: ByteArray, prefix: ByteArray): Boolean {
            if (frame.size < prefix.size) return false
            for (i in prefix.indices) if (frame[i] != prefix[i]) return false
            return true
        }

        private fun decodeAscii(frame: ByteArray, offset: Int, len: Int): String {
            val chars = CharArray(len)
            var n = 0
            for (i in 0 until len) {
                val c = frame[offset + i].toInt() and 0xff
                if (c == 0) break
                if (c in 32..126) chars[n++] = c.toChar()
            }
            return String(chars, 0, n).trim()
        }
    }
}
