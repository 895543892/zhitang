/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

import android.content.Context;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Installs a process-wide uncaught handler that writes a breadcrumb file before
 * handing off to the previous (usually system) handler. BLE binder threads have
 * no App-level try/catch of their own; without this, a {@link SecurityException}
 * from a revoked BLUETOOTH_CONNECT permission kills the process with nothing left
 * to diagnose overnight CGM gaps.
 */
public final class CrashGuard {
    private static final String LOG_ID = "CrashGuard";
    private static final String FILE_NAME = "crash-breadcrumbs.log";
    private static final Object LOCK = new Object();
    private static volatile boolean installed;

    private CrashGuard() {}

    public static void install(Context context) {
        if (installed) return;
        synchronized (LOCK) {
            if (installed) return;
            final Context app = context.getApplicationContext();
            final Thread.UncaughtExceptionHandler previous = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler((thread, throwable) -> {
                writeBreadcrumb(app, thread, throwable);
                if (previous != null) {
                    previous.uncaughtException(thread, throwable);
                } else {
                    // No prior handler: mirror the platform default of killing the process.
                    android.util.Log.e(LOG_ID, "uncaught on " + thread.getName(), throwable);
                    System.exit(10);
                }
            });
            installed = true;
            android.util.Log.i(LOG_ID, "uncaught exception handler installed");
        }
    }

    static void writeBreadcrumb(Context context, Thread thread, Throwable throwable) {
        try {
            final File file = new File(context.getFilesDir(), FILE_NAME);
            final String stamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS Z", Locale.US)
                    .format(new Date());
            final StringBuilder sb = new StringBuilder(2048);
            sb.append("==== ").append(stamp).append(" ====\n");
            sb.append("thread: ").append(thread != null ? thread.getName() : "?").append('\n');
            if (thread != null) {
                sb.append("threadId: ").append(thread.getId()).append('\n');
            }
            sb.append(android.util.Log.getStackTraceString(throwable));
            if (sb.charAt(sb.length() - 1) != '\n') sb.append('\n');
            sb.append('\n');
            synchronized (LOCK) {
                try (OutputStreamWriter out = new OutputStreamWriter(
                        new FileOutputStream(file, true), StandardCharsets.UTF_8)) {
                    out.write(sb.toString());
                }
            }
        } catch (Throwable writeFailure) {
            android.util.Log.e(LOG_ID, "breadcrumb write failed", writeFailure);
        }
    }
}
