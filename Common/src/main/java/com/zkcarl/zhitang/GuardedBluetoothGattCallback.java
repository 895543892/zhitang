/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

import android.bluetooth.BluetoothGatt;

/**
 * Registers in place of a {@link SuperGattCallback} at {@code connectGatt} time so every
 * framework {@code on*} delivery is wrapped. Subclass overrides (Accu/Dex/Libre/Si…) stay
 * as-is; a {@link SecurityException} from revoked BLUETOOTH_CONNECT becomes a controlled
 * disconnect + reconnect instead of killing the process on the binder thread.
 *
 * <p>Hidden framework entries ({@code onConnectionUpdated} / {@code onConnectionParamsUpdated})
 * must live on this wrapper or connection-parameter updates never reach the driver.
 */
final class GuardedBluetoothGattCallback extends GuardedGattCallback {
    private final SuperGattCallback superDelegate;

    GuardedBluetoothGattCallback(SuperGattCallback delegate) {
        super(delegate, (what, t) -> delegate.onBleCallbackFailure(what, t));
        this.superDelegate = delegate;
    }

    /**
     * Hidden framework entry (looked up by name on the registered callback). Must live on
     * this wrapper or connection-parameter updates never reach the driver.
     */
    @SuppressWarnings("unused")
    public void onConnectionUpdated(BluetoothGatt gatt, int interval, int latency, int timeout, int status) {
        guard("onConnectionUpdated",
                () -> superDelegate.onConnectionUpdated(gatt, interval, latency, timeout, status));
    }

    @SuppressWarnings("unused")
    public void onConnectionParamsUpdated(BluetoothGatt gatt, int interval, int latency, int timeout, int status) {
        guard("onConnectionParamsUpdated",
                () -> superDelegate.onConnectionParamsUpdated(gatt, interval, latency, timeout, status));
    }
}
