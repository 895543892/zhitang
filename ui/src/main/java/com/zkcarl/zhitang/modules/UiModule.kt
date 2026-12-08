package com.zkcarl.zhitang.modules

/**
 * Module boundary for shared UI primitives.
 *
 * Compose screens still compile inside `:Common` for this cut; extract into
 * `:ui` when a surface no longer needs the application module.
 *
 * Surfaces that only need degraded-reading copy can already observe
 * [com.zkcarl.zhitang.DegradedStateBus] from the app layer.
 */
object UiModule {
    const val NAME = "ui"
}
