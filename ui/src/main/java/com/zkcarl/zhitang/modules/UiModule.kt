package com.zkcarl.zhitang.modules

/**
 * Module boundary for shared UI primitives.
 *
 * Compose screens still compile inside `:Common` for this cut; extract into
 * `:ui` when a surface no longer needs the application module.
 */
object UiModule {
    const val NAME = "ui"
}
