package com.zkcarl.zhitang

/**
 * Re-throw JVM-fatal errors that must never be swallowed by broad `catch (Throwable)`.
 * Use on key paths (alerts, setup attach, native snapshot) — do not blanket every catch.
 */
fun rethrowIfFatal(t: Throwable) {
    if (t is VirtualMachineError) throw t
}
