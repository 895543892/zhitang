package com.zkcarl.zhitang.modules

/**
 * Placeholder module boundary — not a real UI package yet.
 *
 * All Compose screens still live under `:Common` (`src/mobile/.../ui`). This
 * module exists so `:Common` can depend on a stable project coordinate while
 * screens are extracted one surface at a time. Do not add app-facing screens
 * here until they no longer need Application / Natives.
 */
object UiModule {
    const val NAME = "ui"
}
