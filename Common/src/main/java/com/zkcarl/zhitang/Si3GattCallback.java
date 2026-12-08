/*      This file is part of Juggluco, an Android app to receive and display         */
/*      glucose values from Freestyle Libre 2, Libre 3, Dexcom G7/ONE+,              */
/*      Sibionics GS1Sb and Accu-Chek SmartGuide sensors.                            */
/*                                                                                   */
/*      Copyright (C) 2021 Jaap Korthals Altes <jaapkorthalsaltes@gmail.com>         */
/*                                                                                   */
/*      Juggluco is free software: you can redistribute it and/or modify             */
/*      it under the terms of the GNU General Public License as published            */
/*      by the Free Software Foundation, either version 3 of the License, or         */
/*      (at your option) any later version.                                          */
/*                                                                                   */
/*      Juggluco is distributed in the hope that it will be useful, but              */
/*      WITHOUT ANY WARRANTY; without even the implied warranty of                   */
/*      MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.                         */
/*      See the GNU General Public License for more details.                         */
/*                                                                                   */
/*      You should have received a copy of the GNU General Public License            */
/*      along with Juggluco. If not, see <https://www.gnu.org/licenses/>.            */

package com.zkcarl.zhitang;

import static android.bluetooth.BluetoothGatt.GATT_SUCCESS;
import static com.zkcarl.zhitang.Libre2GattCallback.showCharacter;
import static com.zkcarl.zhitang.Log.doLog;
import static com.zkcarl.zhitang.Natives.gs3Glucose;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.bluetooth.BluetoothProfile;

import androidx.annotation.NonNull;

import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.UUID;

/** BLE session for a Sibionics GS3 (native kind 0x15). */
public class Si3GattCallback extends SuperGattCallback {
    private static final String LOG_ID = "Si3GattCallback";
    private static final int MTU_REQUEST = 247;
    private static final UUID DEVICE_INFO_SERVICE =
            UUID.fromString("0000180a-0000-1000-8000-00805f9b34fb");
    private static final UUID BATTERY_SERVICE =
            UUID.fromString("0000180f-0000-1000-8000-00805f9b34fb");
    private static final UUID CUSTOM_SERVICE_FF30 =
            UUID.fromString("0000ff30-0000-1000-8000-00805f9b34fb");
    private static final UUID CHAR_BATTERY_LEVEL =
            UUID.fromString("00002a19-0000-1000-8000-00805f9b34fb");
    private static final UUID CHAR_MODEL_NUMBER =
            UUID.fromString("00002a24-0000-1000-8000-00805f9b34fb");
    private static final UUID CHAR_SYSTEM_ID =
            UUID.fromString("00002a25-0000-1000-8000-00805f9b34fb");
    private static final UUID CHAR_FW_REVISION =
            UUID.fromString("00002a26-0000-1000-8000-00805f9b34fb");
    private static final UUID CHAR_HW_REVISION =
            UUID.fromString("00002a27-0000-1000-8000-00805f9b34fb");
    private static final UUID CHAR_SW_REVISION =
            UUID.fromString("00002a28-0000-1000-8000-00805f9b34fb");
    private static final UUID CHAR_MANUFACTURER =
            UUID.fromString("00002a29-0000-1000-8000-00805f9b34fb");
    private static final UUID CHAR_SERIAL_NUMBER_VENDOR =
            UUID.fromString("00002abe-0000-1000-8000-00805f9b34fb");
    private static final UUID CHAR_FF31_NOTIFY =
            UUID.fromString("0000ff31-0000-1000-8000-00805f9b34fb");
    private static final UUID CHAR_FF32_WRITE =
            UUID.fromString("0000ff32-0000-1000-8000-00805f9b34fb");

    private final Deque<Runnable> opQueue = new ArrayDeque<>();
    private final DeviceInfo info = new DeviceInfo();
    private boolean opInFlight = false;
    private volatile long queueGeneration = 0;
    private int negotiatedMtu = 23;
    private boolean notificationsEnabled = false;
    private BluetoothGattCharacteristic ff32Write;
    private volatile boolean connected = false;
    private ReadHandler pendingRead;
    private boolean getinfo = doLog;
    private int tries = 1;

    public static final class DeviceInfo {
        public int batteryPercent;
        public String manufacturer;
        public String modelNumber;
        public byte[] systemId;
        public String firmwareRevision;
        public String hardwareRevision;
        public String softwareRevision;
        public String serialVendor;
    }

    private interface ReadHandler {
        void accept(byte[] value);
    }

    public Si3GattCallback(String serialNumber, long dataptr) {
        super(serialNumber, dataptr, 0x15);
        if (doLog) {
            Log.d(LOG_ID, serialNumber + " Si3GattCallback");
        }
    }

    @SuppressLint("MissingPermission")
    private void queueRead(BluetoothGattCharacteristic ch, ReadHandler handler) {
        if (ch == null)
            return;
        enqueue(() -> {
            pendingRead = handler;
            if (!mBluetoothGatt.readCharacteristic(ch)) {
                Log.w(LOG_ID, "readCharacteristic returned false");
                pendingRead = null;
                finishOp();
            }
        });
    }

    private void handleRead(BluetoothGatt gatt, BluetoothGattCharacteristic ch, byte[] value, int status) {
        if (!isCurrent(gatt))
            return;
        Log.i(LOG_ID, "read " + ch.getUuid() + " status=" + status);
        ReadHandler handler = pendingRead;
        pendingRead = null;
        if (handler != null && status == BluetoothGatt.GATT_SUCCESS && value != null)
            handler.accept(value);
        finishOp();
    }

    @SuppressLint("MissingPermission")
    private void queueEnableNotify(BluetoothGattCharacteristic ch) {
        if (ch == null)
            return;
        enqueue(() -> {
            if (!enableNotification(mBluetoothGatt, ch))
                operationFailed("GS3 通知订阅失败");
        });
    }

    private void deliverNotification(@NonNull UUID uuid, byte[] value) {
        if (!uuid.equals(CHAR_FF31_NOTIFY) || dataptr == 0L || !connected || stop)
            return;
        if (value == null) {
            Log.i(LOG_ID, "onCharacteristicChanged value==null");
            disconnect();
            return;
        }
        Log.showbytes(LOG_ID + " notify " + uuid, value);
        long tim = System.currentTimeMillis();
        GS3Data uit = gs3Glucose(dataptr, value, tim);
        if (uit == null) {
            operationFailed("GS3 解码不可用");
            return;
        }
        if (uit.message != null)
            handshake = uit.message;
        if (uit.cmd != null)
            write2(uit.cmd);
        long res = uit.result;
        if (res < 4L) {
            Applic.app.redraw();
            switch ((int) (res & 0xFFFFFL)) {
                case 2:
                    wrotepass[1] = tim;
                    if (uit.cmd == null)
                        operationFailed(handshake);
                    return;
                case 1:
                    return;
                case 3:
                    wrotepass[0] = tim;
                    return;
                default:
                    break;
            }
        }
        handleGlucoseResult(res, uit.msecs);
    }

    private void enqueue(@NonNull Runnable op) {
        synchronized (opQueue) {
            final long generation = queueGeneration;
            final BluetoothGatt gatt = mBluetoothGatt;
            opQueue.addLast(() -> {
                if (generation == queueGeneration && isCurrent(gatt))
                    op.run();
            });
            if (!opInFlight)
                drain();
        }
    }

    private void finishOp() {
        synchronized (opQueue) {
            opInFlight = false;
            drain();
        }
    }

    private void drain() {
        synchronized (opQueue) {
            if (opInFlight)
                return;
            Runnable next = opQueue.pollFirst();
            if (next == null)
                return;
            opInFlight = true;
            Applic.getHandler().post(next);
        }
    }

    private boolean isCurrent(BluetoothGatt gatt) {
        return gatt != null && gatt == mBluetoothGatt && connected && !stop && dataptr != 0L;
    }

    private void resetOperations() {
        synchronized (opQueue) {
            ++queueGeneration;
            opQueue.clear();
            opInFlight = false;
            pendingRead = null;
            ff32Write = null;
            notificationsEnabled = false;
        }
    }

    private void operationFailed(String message) {
        handshake = message == null ? "GS3 连接中断" : message;
        Log.e(LOG_ID, handshake);
        connected = false;
        resetOperations();
        disconnect();
    }

    private static String utf8(byte[] value) {
        return value == null ? "" : new String(value, StandardCharsets.UTF_8).replace("\u0000", "");
    }

    private static String hex(byte[] value) {
        if (value == null)
            return "null";
        StringBuilder sb = new StringBuilder(value.length * 2);
        for (byte b : value)
            sb.append(String.format("%02x", b));
        return sb.toString();
    }

    @SuppressLint("MissingPermission")
    @Override
    public void onMtuChanged(BluetoothGatt gatt, int mtu, int status) {
        if (!isCurrent(gatt))
            return;
        Log.i(LOG_ID, "onMtuChanged mtu=" + mtu + " status=" + status);
        if (status == GATT_SUCCESS)
            negotiatedMtu = mtu;
        if (!gatt.discoverServices())
            operationFailed("GS3 无法查找服务");
    }

    @SuppressLint("MissingPermission")
    @Override
    public void onServicesDiscovered(BluetoothGatt gatt, int status) {
        if (!isCurrent(gatt))
            return;
        if (status != BluetoothGatt.GATT_SUCCESS) {
            operationFailed("GS3 查找服务失败");
            return;
        }
        BluetoothGattService custom = gatt.getService(CUSTOM_SERVICE_FF30);
        if (custom == null) {
            operationFailed("没有 GS3 服务");
            return;
        }
        ff32Write = custom.getCharacteristic(CHAR_FF32_WRITE);
        BluetoothGattCharacteristic ff31 = custom.getCharacteristic(CHAR_FF31_NOTIFY);
        if (ff32Write == null || ff31 == null) {
            operationFailed("缺少 GS3 特征值");
            return;
        }
        BluetoothGattService dis = gatt.getService(DEVICE_INFO_SERVICE);
        if (dis != null) {
            queueRead(dis.getCharacteristic(CHAR_MANUFACTURER), v -> info.manufacturer = utf8(v));
            queueRead(dis.getCharacteristic(CHAR_SW_REVISION), v -> info.softwareRevision = utf8(v));
        }
        if (getinfo) {
            if (dis != null) {
                queueRead(dis.getCharacteristic(CHAR_MODEL_NUMBER), v -> info.modelNumber = utf8(v));
                queueRead(dis.getCharacteristic(CHAR_SYSTEM_ID), v -> info.systemId = v);
                queueRead(dis.getCharacteristic(CHAR_FW_REVISION), v -> info.firmwareRevision = utf8(v));
                queueRead(dis.getCharacteristic(CHAR_HW_REVISION), v -> info.hardwareRevision = utf8(v));
                queueRead(dis.getCharacteristic(CHAR_SERIAL_NUMBER_VENDOR), v -> info.serialVendor = utf8(v));
            }
            BluetoothGattService batteryService = gatt.getService(BATTERY_SERVICE);
            if (batteryService != null) {
                queueRead(batteryService.getCharacteristic(CHAR_BATTERY_LEVEL),
                        v -> info.batteryPercent = (v.length > 0) ? (v[0] & 0xFF) : -1);
            }
        }
        queueEnableNotify(ff31);
        enqueue(() -> {
            if (getinfo) {
                Log.i(LOG_ID, "battery=" + info.batteryPercent
                        + " manufacturer=" + info.manufacturer
                        + " model=" + info.modelNumber
                        + " system=" + hex(info.systemId)
                        + " firmware=" + info.firmwareRevision
                        + " hardware=" + info.hardwareRevision
                        + " software=" + info.softwareRevision
                        + " serial=" + info.serialVendor);
                getinfo = false;
            }
            if (!notificationsEnabled) {
                operationFailed("GS3 通知未打开");
                return;
            }
            setDeviceAddress(gatt.getDevice().getAddress());
            Natives.gs3SetDeviceInfo(dataptr, info.manufacturer, info.softwareRevision);
            byte[] bytes = Natives.siAuthBytes(dataptr);
            if (bytes == null) {
                operationFailed("GS3 无法构造鉴权");
                return;
            }
            write2(bytes);
            finishOp();
        });
        handshake = "已发现服务";
    }

    @Override
    public void onCharacteristicRead(@NonNull BluetoothGatt gatt, @NonNull BluetoothGattCharacteristic ch,
                                     @NonNull byte[] value, int status) {
        handleRead(gatt, ch, value, status);
    }

    @SuppressWarnings("deprecation")
    @Override
    public void onCharacteristicRead(BluetoothGatt gatt, BluetoothGattCharacteristic ch, int status) {
        handleRead(gatt, ch, ch.getValue(), status);
    }

    @Override
    public void onDescriptorWrite(BluetoothGatt gatt, BluetoothGattDescriptor descriptor, int status) {
        if (!isCurrent(gatt))
            return;
        if (status != GATT_SUCCESS) {
            operationFailed("GS3 描述符写入失败");
            return;
        }
        if (descriptor.getCharacteristic().getUuid().equals(CHAR_FF31_NOTIFY))
            notificationsEnabled = true;
        finishOp();
    }

    @Override
    public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic characteristic, int status) {
        if (!isCurrent(bluetoothGatt))
            return;
        if (doLog)
            showCharacter(LOG_ID + " onCharacteristicWrite " + bluetoothGatt.getDevice().getAddress()
                    + " status:" + status + " ", characteristic);
        if (status != GATT_SUCCESS) {
            operationFailed("GS3 写入失败");
            return;
        }
        finishOp();
    }

    @Override
    public void onCharacteristicChanged(@NonNull BluetoothGatt gatt, @NonNull BluetoothGattCharacteristic ch,
                                        @NonNull byte[] value) {
        if (!isCurrent(gatt))
            return;
        deliverNotification(ch.getUuid(), value);
    }

    @SuppressWarnings("deprecation")
    @Override
    public void onCharacteristicChanged(BluetoothGatt gatt, BluetoothGattCharacteristic ch) {
        if (!isCurrent(gatt))
            return;
        deliverNotification(ch.getUuid(), ch.getValue());
    }

    @SuppressLint("MissingPermission")
    @Override
    public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int status, int newState) {
        noteFirstGattCallback("onConnectionStateChange", bluetoothGatt);
        if (!acceptConnectionAttemptCallback(bluetoothGatt, newState) || dataptr == 0L)
            return;
        super.onConnectionStateChange(bluetoothGatt, status, newState);
        if (stop) {
            if (newState == BluetoothProfile.STATE_DISCONNECTED) {
                bluetoothGatt.close();
                mBluetoothGatt = null;
            }
            return;
        }
        long tim = System.currentTimeMillis();
        if (doLog) {
            final String[] state = { "DISCONNECTED", "CONNECTING", "CONNECTED", "DISCONNECTING" };
            Log.i(LOG_ID, SerialNumber + " onConnectionStateChange, status:" + status + ", state: "
                    + (newState < state.length ? state[newState] : newState));
        }
        if (newState == BluetoothProfile.STATE_CONNECTED) {
            constatchange[0] = tim;
            resetOperations();
            negotiatedMtu = 23;
            info.manufacturer = null;
            info.softwareRevision = null;
            getinfo = doLog;
            connected = true;
            setDeviceAddress(bluetoothGatt.getDevice().getAddress());
            Natives.gs3SetDeviceInfo(dataptr, null, null);
            if (!bluetoothGatt.requestMtu(MTU_REQUEST) && !bluetoothGatt.discoverServices())
                operationFailed("GS3 无法开始查找服务");
            handshake = "已连接";
        } else {
            connected = false;
            if (newState == BluetoothProfile.STATE_DISCONNECTED) {
                resetOperations();
                if (!autoconnect) {
                    bluetoothGatt.close();
                    mBluetoothGatt = null;
                    if (!stop) {
                        var sensorbluetooth = SensorBluetooth.blueone;
                        if (sensorbluetooth != null)
                            sensorbluetooth.connectToActiveDevice(this, 0);
                    }
                } else if (!stop) {
                    bluetoothGatt.connect();
                } else {
                    bluetoothGatt.close();
                    mBluetoothGatt = null;
                }
            }
            setConStatus(status);
            constatchange[1] = tim;
        }
    }

    @SuppressLint("MissingPermission")
    private boolean write2(byte[] bytes) {
        if (bytes == null || ff32Write == null || !isCurrent(mBluetoothGatt))
            return false;
        final byte[] value = bytes.clone();
        enqueue(() -> {
            boolean v3 = Natives.gs3IsV3(dataptr);
            if (v3 && negotiatedMtu < value.length + 3) {
                operationFailed("GS3 连接 MTU 不够");
                return;
            }
            int properties = ff32Write.getProperties();
            if (v3 && (properties & BluetoothGattCharacteristic.PROPERTY_WRITE) == 0) {
                operationFailed("GS3 不支持写入");
                return;
            }
            int type = v3 || (properties & BluetoothGattCharacteristic.PROPERTY_WRITE_NO_RESPONSE) == 0
                    ? BluetoothGattCharacteristic.WRITE_TYPE_DEFAULT
                    : BluetoothGattCharacteristic.WRITE_TYPE_NO_RESPONSE;
            ff32Write.setWriteType(type);
            if (!ff32Write.setValue(value) || !mBluetoothGatt.writeCharacteristic(ff32Write))
                operationFailed("GS3 写入失败");
        });
        return true;
    }

    @Override
    public void onReadRemoteRssi(BluetoothGatt gatt, int rssi, int status) {
        if (!isCurrent(gatt))
            return;
        if (status == GATT_SUCCESS)
            readrssi = rssi;
    }

    @Override
    public boolean matchDeviceName(String deviceName, String address) {
        if (deviceName == null)
            return false;
        int devlen = deviceName.length();
        int serlen = SerialNumber.length();
        final int matchlen = 6;
        if (devlen < matchlen || serlen < matchlen)
            return false;
        if (SerialNumber.regionMatches(serlen - matchlen, deviceName, devlen - matchlen, matchlen)) {
            Natives.siSaveDeviceName(dataptr, deviceName);
            return true;
        }
        return false;
    }

    @Override
    public synchronized void free() {
        connected = false;
        resetOperations();
        super.free();
    }

    @Override
    public long resetdataptr() {
        connected = false;
        resetOperations();
        return super.resetdataptr();
    }

    @Override
    public UUID getService() {
        if (tries++ % 2 == 1)
            return CUSTOM_SERVICE_FF30;
        return null;
    }
}
