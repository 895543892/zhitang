package com.zkcarl.zhitang.modules

/**
 * Module boundary for UI that can leave `:Common`.
 *
 * Today almost every Compose screen still lives under
 * `Common/src/mobile/.../ui` because screens reach into `Applic`, `Natives`,
 * and driver singletons. This coordinate exists so extractions can land here
 * without inventing a new Gradle project each time.
 *
 * Extraction order (leaf → root):
 * 1. Pure tokens / shapes / typography (no Android Context)
 * 2. Stateless components that take only parameters + lambdas
 * 3. Feature screens once their ViewModel no longer needs Application
 *
 * Do not move a screen here while it still reads global process state.
 */
object UiModule {
    const val NAME = "ui"

    /** Surfaces still hosted by `:Common` — shrink this list as files move. */
    val pendingCommonPackages = listOf(
        "com.zkcarl.zhitang.ui",
        "com.zkcarl.zhitang.ui.alerts",
        "com.zkcarl.zhitang.ui.components",
        "com.zkcarl.zhitang.ui.setup",
        "com.zkcarl.zhitang.ui.stats",
        "com.zkcarl.zhitang.ui.theme",
    )
}
