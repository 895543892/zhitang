/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;

import java.util.List;

/**
 * Framework-facing scan callback wrapper. Scan deliveries run on a system thread with no
 * app-level try/catch; {@link android.bluetooth.BluetoothDevice#getName()} on API 31+ throws
 * {@link SecurityException} when BLUETOOTH_CONNECT is revoked. Without this, that exception
 * reaches {@link CrashGuard} and still kills the process — CGM scan/setup dies with it.
 */
public final class GuardedScanCallback extends ScanCallback {
    private static final String LOG_ID = "GuardedScan";

    public interface FailureHandler {
        /**
         * Invoked after the throwable was logged. Implementations should stop the scan and,
         * for {@link SecurityException}, surface a re-authorization path.
         */
        void onScanCallbackFailure(String what, Throwable t);
    }

    private final ScanCallback delegate;
    private final FailureHandler failure;

    public GuardedScanCallback(ScanCallback delegate, FailureHandler failure) {
        this.delegate = delegate;
        this.failure = failure;
    }

    /** Package-visible for behavioral tests. */
    void guard(String what, Runnable body) {
        try {
            body.run();
        } catch (Throwable t) {
            Log.stack(LOG_ID, what, t);
            try {
                if (failure != null) failure.onScanCallbackFailure(what, t);
            } catch (Throwable recovery) {
                Log.stack(LOG_ID, what + " failure handler", recovery);
            }
        }
    }

    @Override
    public void onScanResult(int callbackType, ScanResult result) {
        guard("onScanResult", () -> delegate.onScanResult(callbackType, result));
    }

    @Override
    public void onBatchScanResults(List<ScanResult> results) {
        guard("onBatchScanResults", () -> delegate.onBatchScanResults(results));
    }

    @Override
    public void onScanFailed(int errorCode) {
        guard("onScanFailed", () -> delegate.onScanFailed(errorCode));
    }
}
