/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.os.Build;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/**
 * Framework-facing GATT callback wrapper. Every {@code on*} delivery is try/caught so a
 * {@link SecurityException} from a revoked BLUETOOTH_CONNECT (or any other throwable on the
 * binder / handler thread) becomes a controlled failure instead of killing the process.
 * Used by paths that do not go through {@link SuperGattCallback} (BGM, OTA).
 */
public class GuardedGattCallback extends BluetoothGattCallback {
    private static final String LOG_ID = "GuardedGatt";

    public interface FailureHandler {
        void onGattCallbackFailure(String what, Throwable t);
    }

    private final BluetoothGattCallback delegate;
    private final FailureHandler failure;

    public GuardedGattCallback(BluetoothGattCallback delegate, FailureHandler failure) {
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
                if (failure != null) failure.onGattCallbackFailure(what, t);
            } catch (Throwable recovery) {
                Log.stack(LOG_ID, what + " failure handler", recovery);
            }
        }
    }

    @Override
    public void onConnectionStateChange(BluetoothGatt gatt, int status, int newState) {
        guard("onConnectionStateChange", () -> delegate.onConnectionStateChange(gatt, status, newState));
    }

    @Override
    public void onServicesDiscovered(BluetoothGatt gatt, int status) {
        guard("onServicesDiscovered", () -> delegate.onServicesDiscovered(gatt, status));
    }

    @Override
    public void onCharacteristicRead(BluetoothGatt gatt, BluetoothGattCharacteristic characteristic, int status) {
        guard("onCharacteristicRead", () -> delegate.onCharacteristicRead(gatt, characteristic, status));
    }

    @Override
    @RequiresApi(33)
    public void onCharacteristicRead(@NonNull BluetoothGatt gatt, @NonNull BluetoothGattCharacteristic characteristic,
            @NonNull byte[] value, int status) {
        guard("onCharacteristicRead33", () -> {
            if (Build.VERSION.SDK_INT >= 33) {
                delegate.onCharacteristicRead(gatt, characteristic, value, status);
            }
        });
    }

    @Override
    public void onCharacteristicWrite(BluetoothGatt gatt, BluetoothGattCharacteristic characteristic, int status) {
        guard("onCharacteristicWrite", () -> delegate.onCharacteristicWrite(gatt, characteristic, status));
    }

    @Override
    public void onCharacteristicChanged(BluetoothGatt gatt, BluetoothGattCharacteristic characteristic) {
        guard("onCharacteristicChanged", () -> delegate.onCharacteristicChanged(gatt, characteristic));
    }

    @Override
    @RequiresApi(33)
    public void onCharacteristicChanged(@NonNull BluetoothGatt gatt, @NonNull BluetoothGattCharacteristic characteristic,
            @NonNull byte[] value) {
        guard("onCharacteristicChanged33", () -> {
            if (Build.VERSION.SDK_INT >= 33) {
                delegate.onCharacteristicChanged(gatt, characteristic, value);
            }
        });
    }

    @Override
    public void onDescriptorRead(BluetoothGatt gatt, BluetoothGattDescriptor descriptor, int status) {
        guard("onDescriptorRead", () -> delegate.onDescriptorRead(gatt, descriptor, status));
    }

    @Override
    @RequiresApi(33)
    public void onDescriptorRead(@NonNull BluetoothGatt gatt, @NonNull BluetoothGattDescriptor descriptor,
            int status, @NonNull byte[] value) {
        guard("onDescriptorRead33", () -> {
            if (Build.VERSION.SDK_INT >= 33) {
                delegate.onDescriptorRead(gatt, descriptor, status, value);
            }
        });
    }

    @Override
    public void onDescriptorWrite(BluetoothGatt gatt, BluetoothGattDescriptor descriptor, int status) {
        guard("onDescriptorWrite", () -> delegate.onDescriptorWrite(gatt, descriptor, status));
    }

    @Override
    public void onReliableWriteCompleted(BluetoothGatt gatt, int status) {
        guard("onReliableWriteCompleted", () -> delegate.onReliableWriteCompleted(gatt, status));
    }

    @Override
    public void onReadRemoteRssi(BluetoothGatt gatt, int rssi, int status) {
        guard("onReadRemoteRssi", () -> delegate.onReadRemoteRssi(gatt, rssi, status));
    }

    @Override
    public void onMtuChanged(BluetoothGatt gatt, int mtu, int status) {
        guard("onMtuChanged", () -> delegate.onMtuChanged(gatt, mtu, status));
    }

    @Override
    public void onPhyUpdate(BluetoothGatt gatt, int txPhy, int rxPhy, int status) {
        guard("onPhyUpdate", () -> delegate.onPhyUpdate(gatt, txPhy, rxPhy, status));
    }

    @Override
    public void onPhyRead(BluetoothGatt gatt, int txPhy, int rxPhy, int status) {
        guard("onPhyRead", () -> delegate.onPhyRead(gatt, txPhy, rxPhy, status));
    }

    @Override
    @RequiresApi(31)
    public void onServiceChanged(@NonNull BluetoothGatt gatt) {
        guard("onServiceChanged", () -> {
            if (Build.VERSION.SDK_INT >= 31) {
                delegate.onServiceChanged(gatt);
            }
        });
    }
}
