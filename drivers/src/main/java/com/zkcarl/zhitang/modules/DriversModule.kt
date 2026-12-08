package com.zkcarl.zhitang.modules

/**
 * Module boundary for sensor / protocol drivers.
 *
 * Driver sources still live under `:Common` for this cut; subsequent moves land
 * in `:drivers` once a driver no longer needs app-layer types at compile time.
 */
object DriversModule {
    const val NAME = "drivers"
}
