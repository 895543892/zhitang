/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;
import android.nfc.Tag;
import android.nfc.tech.NfcV;

import com.zkcarl.zhitang.drivers.libre2.Libre2ManagedDriver;

/**
 * Libre 2 Gen2 NFC commands. The authentication, the encrypted FRAM read and enable streaming
 * are done by the Kotlin driver in {@code drivers/libre2}; no vendor library is involved.
 */
class Gen2 {
static private final String LOG_ID="Gen2";

static byte[] getuspatch(NfcV nfc, byte[] uid, int start, int len) {
	return Libre2ManagedDriver.gen2ReadFram(nfc, uid, start, len);
	}

static final int getversion(byte[] info) {
 	return Natives.getinfogen(info);
	}

static boolean activate(final Tag tag) {
	try {
		byte[] uid=tag.getId();
		final NfcV nfc = NfcV.get(tag);
		nfc.connect();
		boolean res=Libre2ManagedDriver.gen2Activate(nfc, uid);
		nfc.close();
		return res;
		}
	catch (Throwable error) {
		String mess=error!=null?error.getMessage():null;
		if(mess==null) {
			mess="error";
			}
		Log.stack(LOG_ID ,mess,error);
		}
	return false;
	}

static boolean gen2enablestreaming(final Tag tag, final byte[] info, final boolean newSensor) {
	try {
		byte[] uid=tag.getId();
		final NfcV nfc = NfcV.get(tag);
		nfc.connect();
		boolean res=Libre2ManagedDriver.gen2EnableStreaming(nfc, uid, info, newSensor);
		nfc.close();
		return res;
		}
	catch (Throwable error) {
		String mess=error!=null?error.getMessage():null;
		if(mess==null) {
			mess="error";
			}
		Log.stack(LOG_ID ,mess,error);
		}
	return false;
	}
}
