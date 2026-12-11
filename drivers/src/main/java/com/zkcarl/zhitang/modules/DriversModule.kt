package com.zkcarl.zhitang.modules

/**
 * Extracted protocol helpers (CRC / AES / opcodes) that need no Application.
 *
 * Full BLE managers and sensor UI still live under `:Common`. This module is
 * not a staging area for "everything drivers" — only pure, already-moved code.
 */
object DriversModule {
    const val NAME = "drivers"
}
