/*      This file is part of Juggluco, an Android app to receive and display         */
/*      glucose values from Freestyle Libre 2(+), Libre 3(+), Dexcom G7/ONE+,        */
/*      Sibionics GS1Sb and GS3, Accu-Chek SmartGuide, CareSens Air and              */
/*      Aidex X sensors.                                                             */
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

import static com.zkcarl.zhitang.Natives.gs3nfc;
import static com.zkcarl.zhitang.ScanNfcV.getvibrator;
import static com.zkcarl.zhitang.ScanNfcV.startvibration;

import android.app.Activity;
import android.nfc.FormatException;
import android.nfc.NdefMessage;
import android.nfc.NdefRecord;
import android.nfc.Tag;
import android.nfc.tech.Ndef;
import android.nfc.tech.NfcA;
import android.text.InputType;
import android.widget.EditText;

import androidx.appcompat.app.AlertDialog;

import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/** NFC and QR entry for Sibionics GS3. A tag that is not GS3 is left untouched. */
public final class Sib3Scan {
    private static final String LOG_ID = "Sib3Scan";

    private Sib3Scan() {}

    public static boolean isGs3Text(String raw) {
        if (raw == null)
            return false;
        String text = raw.trim();
        if (text.length() <= 6)
            return false;
        if (text.regionMatches(3, "GS3", 0, 3))
            return true;
        String[] fields = text.split(",", -1);
        return fields.length > 3 && "GJ".equals(fields[0]) && fields[3].length() == 6;
    }

    /** NDEF-style buffer: status byte 0, then the UTF-8 label text. */
    public static byte[] payloadForText(String raw) {
        byte[] text = raw.getBytes(StandardCharsets.UTF_8);
        byte[] out = new byte[text.length + 1];
        System.arraycopy(text, 0, out, 1, text.length);
        return out;
    }

    /**
     * Reads the tag when it looks like a GS3 NDEF label. Returns true only after a sensor
     * record was created, so Libre and other tags continue through the normal scan.
     */
    public static boolean tryGs3(MainActivity act, Tag tag) {
        if (act == null || tag == null || leaveForLibre(tag))
            return false;
        String name = readName(tag);
        if (name == null || name.isEmpty())
            return false;
        var vibrator = getvibrator(act);
        if (vibrator != null)
            startvibration(vibrator);
        if (Natives.getusebluetooth())
            SensorBluetooth.updateDevices();
        else
            Natives.updateUsedSensors();
        Applic.wakemirrors();
        act.runOnUiThread(() -> showAdded(act, name));
        return true;
    }

    private static boolean leaveForLibre(Tag tag) {
        boolean nfcv = hasTech(tag, "android.nfc.tech.NfcV");
        boolean ndef = hasTech(tag, "android.nfc.tech.Ndef");
        return nfcv && !ndef;
    }

    private static boolean hasTech(Tag tag, String want) {
        String[] techs = tag.getTechList();
        if (techs == null)
            return false;
        for (String tech : techs) {
            if (want.equals(tech))
                return true;
        }
        return false;
    }

    private static String readName(Tag tag) {
        Ndef ndef = Ndef.get(tag);
        if (ndef != null) {
            String name = readViaNdef(ndef);
            if (name != null)
                return name;
        }
        if (hasTech(tag, "android.nfc.tech.NfcA"))
            return readNdefFromNfcA(tag);
        return null;
    }

    private static String readViaNdef(Ndef ndef) {
        try {
            ndef.connect();
            NdefMessage message = ndef.getNdefMessage();
            if (message == null)
                return null;
            for (NdefRecord record : message.getRecords()) {
                String name = nameFromRecord(record);
                if (name != null)
                    return name;
            }
            return null;
        } catch (Throwable error) {
            Log.stack(LOG_ID, "readViaNdef", error);
            return null;
        } finally {
            try {
                ndef.close();
            } catch (Throwable error) {
                Log.stack(LOG_ID, "readViaNdef close", error);
            }
        }
    }

    private static String readNdefFromNfcA(Tag tag) {
        NfcA nfca = NfcA.get(tag);
        if (nfca == null)
            return null;
        try {
            nfca.connect();
            byte[] cc = nfca.transceive(new byte[] { (byte) 0x30, 0x03 });
            if (cc == null || cc.length < 3 || (cc[0] & 0xFF) != 0xE1)
                return null;
            int capacity = (cc[2] & 0xFF) * 8;
            ByteArrayOutputStream buf = new ByteArrayOutputStream();
            int page = 4;
            int remaining = capacity;
            while (remaining > 0) {
                byte[] chunk = nfca.transceive(new byte[] { (byte) 0x30, (byte) page });
                if (chunk == null || chunk.length == 0)
                    break;
                int take = Math.min(chunk.length, remaining);
                buf.write(chunk, 0, take);
                page += 4;
                remaining -= take;
            }
            NdefMessage message = parseNdefTlv(buf.toByteArray());
            if (message == null)
                return null;
            for (NdefRecord record : message.getRecords()) {
                String name = nameFromRecord(record);
                if (name != null)
                    return name;
            }
            return null;
        } catch (Throwable error) {
            Log.stack(LOG_ID, "readNdefFromNfcA", error);
            return null;
        } finally {
            try {
                nfca.close();
            } catch (Throwable error) {
                Log.stack(LOG_ID, "readNdefFromNfcA close", error);
            }
        }
    }

    private static String nameFromRecord(NdefRecord record) {
        if (record.getTnf() != NdefRecord.TNF_WELL_KNOWN
                || !Arrays.equals(record.getType(), NdefRecord.RTD_TEXT))
            return null;
        byte[] payload = record.getPayload();
        if (payload == null || payload.length < 2)
            return null;
        String name = gs3nfc(payload);
        return name == null || name.isEmpty() ? null : name;
    }

    private static NdefMessage parseNdefTlv(byte[] data) throws FormatException {
        int i = 0;
        while (i < data.length) {
            int type = data[i++] & 0xFF;
            if (type == 0x00)
                continue;
            if (type == 0xFE || i >= data.length)
                return null;
            int len = data[i++] & 0xFF;
            if (len == 0xFF) {
                if (i + 1 >= data.length)
                    return null;
                len = ((data[i++] & 0xFF) << 8) | (data[i++] & 0xFF);
            }
            if (i + len > data.length)
                return null;
            if (type == 0x03)
                return new NdefMessage(Arrays.copyOfRange(data, i, i + len));
            i += len;
        }
        return null;
    }

    private static void showAdded(Activity act, String sensorName) {
        if (act.isFinishing())
            return;
        if (Natives.getGS3id() != 0L) {
            Applic.Toaster(act.getString(R.string.gs3_sensor_added, sensorName));
            return;
        }
        EditText edit = new EditText(act);
        edit.setInputType(InputType.TYPE_CLASS_NUMBER);
        edit.setHint(R.string.gs3_account_hint);
        new AlertDialog.Builder(act)
                .setTitle(R.string.gs3)
                .setMessage(act.getString(R.string.gs3_sensor_added, sensorName))
                .setView(edit)
                .setPositiveButton(R.string.save, (dialog, which) -> {
                    if (!GetGS3ID.save(edit.getText().toString()))
                        Applic.Toaster(act.getString(R.string.gs3_account_bad));
                })
                .setNegativeButton(android.R.string.cancel, null)
                .show();
    }
}
