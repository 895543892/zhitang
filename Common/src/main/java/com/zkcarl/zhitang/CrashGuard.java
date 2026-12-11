/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

import android.content.Context;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Process-wide crash breadcrumb writer plus a small ring of non-fatal BLE failures.
 * BLE binder / scan threads have no App-level try/catch of their own; without this, a
 * {@link SecurityException} from a revoked BLUETOOTH_CONNECT kills the process with nothing
 * left to diagnose overnight CGM gaps. Non-fatal guarded failures (reconnect paths that
 * recovered) are often more useful than the fatal stack — they never trigger the uncaught
 * handler, so they are recorded here explicitly.
 */
public final class CrashGuard {
    private static final String LOG_ID = "CrashGuard";
    public static final String FILE_NAME = "crash-breadcrumbs.log";
    public static final String FILE_NAME_PREV = "crash-breadcrumbs.1.log";
    /** Soft cap before rotating to {@link #FILE_NAME_PREV}. */
    public static final long MAX_BYTES = 256L * 1024L;
    static final int NONFATAL_CAPACITY = 64;

    private static final Object LOCK = new Object();
    private static volatile boolean installed;
    private static volatile Context appContext;
    private static final ArrayDeque<String> NONFATAL = new ArrayDeque<>(NONFATAL_CAPACITY);

    private CrashGuard() {}

    public static void install(Context context) {
        if (installed) return;
        synchronized (LOCK) {
            if (installed) return;
            final Context app = context.getApplicationContext();
            appContext = app;
            final Thread.UncaughtExceptionHandler previous = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler((thread, throwable) -> {
                writeBreadcrumb(app, thread, throwable);
                if (previous != null) {
                    previous.uncaughtException(thread, throwable);
                } else {
                    android.util.Log.e(LOG_ID, "uncaught on " + thread.getName(), throwable);
                    System.exit(10);
                }
            });
            installed = true;
            android.util.Log.i(LOG_ID, "uncaught exception handler installed");
        }
    }

    /** Active breadcrumb file under the app files dir (may not exist yet). */
    public static File breadcrumbFile(Context context) {
        return new File(context.getApplicationContext().getFilesDir(), FILE_NAME);
    }

    public static File previousBreadcrumbFile(Context context) {
        return new File(context.getApplicationContext().getFilesDir(), FILE_NAME_PREV);
    }

    /** Clear both rotated files and the in-memory non-fatal ring. */
    public static void clear(Context context) {
        synchronized (LOCK) {
            NONFATAL.clear();
            final File dir = context.getApplicationContext().getFilesDir();
            //noinspection ResultOfMethodCallIgnored
            new File(dir, FILE_NAME).delete();
            //noinspection ResultOfMethodCallIgnored
            new File(dir, FILE_NAME_PREV).delete();
        }
    }

    /**
     * Record a recovered BLE failure (guard caught it; process stayed alive).
     * Same file as fatal breadcrumbs so a single export covers both.
     */
    public static void recordFailure(String tag, String what, Throwable t) {
        recordFailure(appContext, tag, what, t);
    }

    /** Prefer this when a {@link Context} is already in hand (avoids depending on install order). */
    public static void recordFailure(Context context, String tag, String what, Throwable t) {
        final String stamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS Z", Locale.US)
                .format(new Date());
        final StringBuilder sb = new StringBuilder(512);
        sb.append("---- nonfatal ").append(stamp).append(" ----\n");
        sb.append("tag: ").append(tag != null ? tag : "?").append('\n');
        sb.append("what: ").append(what != null ? what : "?").append('\n');
        if (t != null) {
            sb.append(android.util.Log.getStackTraceString(t));
            if (sb.charAt(sb.length() - 1) != '\n') sb.append('\n');
        }
        final String entry = sb.toString();
        synchronized (LOCK) {
            while (NONFATAL.size() >= NONFATAL_CAPACITY) NONFATAL.removeFirst();
            NONFATAL.addLast(entry);
            if (context != null && appContext == null) {
                appContext = context.getApplicationContext();
            }
        }
        final Context ctx = context != null ? context.getApplicationContext() : appContext;
        if (ctx != null) {
            appendRotated(ctx, entry);
        }
    }

    /** Recent non-fatal entries (oldest first), for tests and in-app preview. */
    public static List<String> nonfatalSnapshot() {
        synchronized (LOCK) {
            return new ArrayList<>(NONFATAL);
        }
    }

    /**
     * Full export text: previous rotated file (if any), current file, then any
     * in-memory nonfatals that have not yet been flushed (normally already on disk).
     */
    public static String readForExport(Context context) {
        final StringBuilder out = new StringBuilder();
        synchronized (LOCK) {
            appendFile(out, previousBreadcrumbFile(context));
            appendFile(out, breadcrumbFile(context));
        }
        return out.toString();
    }

    static void writeBreadcrumb(Context context, Thread thread, Throwable throwable) {
        try {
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
            appendRotated(context, sb.toString());
        } catch (Throwable writeFailure) {
            android.util.Log.e(LOG_ID, "breadcrumb write failed", writeFailure);
        }
    }

    private static void appendRotated(Context context, String text) {
        try {
            synchronized (LOCK) {
                final File file = breadcrumbFile(context);
                if (file.exists() && file.length() >= MAX_BYTES) {
                    final File prev = previousBreadcrumbFile(context);
                    //noinspection ResultOfMethodCallIgnored
                    prev.delete();
                    //noinspection ResultOfMethodCallIgnored
                    file.renameTo(prev);
                }
                try (OutputStreamWriter out = new OutputStreamWriter(
                        new FileOutputStream(file, true), StandardCharsets.UTF_8)) {
                    out.write(text);
                }
            }
        } catch (Throwable writeFailure) {
            android.util.Log.e(LOG_ID, "breadcrumb append failed", writeFailure);
        }
    }

    private static void appendFile(StringBuilder out, File file) {
        if (file == null || !file.isFile() || file.length() == 0L) return;
        try (FileInputStream in = new FileInputStream(file)) {
            final byte[] buf = in.readAllBytes();
            out.append(new String(buf, StandardCharsets.UTF_8));
            if (out.length() > 0 && out.charAt(out.length() - 1) != '\n') out.append('\n');
        } catch (Throwable ignored) {
            // Export best-effort; a missing/unreadable half should not abort the share flow.
        }
    }
}
