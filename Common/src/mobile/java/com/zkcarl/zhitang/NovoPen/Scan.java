/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang.NovoPen;

import static com.zkcarl.zhitang.Log.doLog;
import static com.zkcarl.zhitang.Log.showbytes;
import static com.zkcarl.zhitang.ScanNfcV.failure;
import static com.zkcarl.zhitang.ScanNfcV.getvibrator;
import static com.zkcarl.zhitang.ScanNfcV.startvibration;

import android.content.Context;
import android.nfc.Tag;

import com.zkcarl.zhitang.NovoPen.opennov.OpContext;
import com.zkcarl.zhitang.NovoPen.opennov.OpenNov;

import com.zkcarl.zhitang.Applic;
import com.zkcarl.zhitang.InsulinPenManager;
import com.zkcarl.zhitang.Log;
import com.zkcarl.zhitang.MainActivity;
import com.zkcarl.zhitang.R;

/**
 * Reads a NovoPen 6 / NovoPen Echo Plus over NFC and hands the doses to
 * {@link InsulinPenManager}, which puts the confirmed ones in the journal.
 */
public class Scan {
    static final private String LOG_ID = "Scan";

    static public void onTag(MainActivity act, Tag tag) {
        onTag(act, tag, false);
    }

    /**
     * The one read path. {@code unattended} is the background receiver's case: the app
     * is not in front, so the result goes to the journal and a notification rather than
     * to the review sheet.
     */
    static public void onTag(Context act, Tag tag, boolean unattended) {
        // Every ISO-DEP tag the phone sees while Zhitang is in front lands here. Without
        // pen support switched on, that tag is somebody's bank card and none of our business.
        if (!InsulinPenManager.isEnabled()) {
            {if(doLog){Log.i(LOG_ID, "IsoDep tag ignored: insulin pen support is off");};}
            return;
        }
        {if(doLog){showbytes("onTag", tag.getId());};}
        var vibrator = getvibrator(act);
        startvibration(vibrator);
        var openNov = new OpenNov();
        var op = openNov.processTag(tag);
        vibrator.cancel();

        if (!openNov.spokeProtocol()) {
            // Not a pen at all: it never answered the pen application select.
            {if(doLog){Log.i(LOG_ID, "IsoDep tag is not an insulin pen");};}
            return;
        }
        if (op == null) {
            // The pen answered, so it is in range and understood — the read just did not
            // last long enough. Telling the reader to hold still beats "try again".
            Log.e(LOG_ID, "processTag failed");
            failure(vibrator);
            Applic.Toaster(act.getString(R.string.insulin_pen_read_cut_short));
            return;
        } else if (op.specification == null) {
            Log.e(LOG_ID, "op.specification==null");
        } else if (op.specification.getSerial() == null) {
            Log.e(LOG_ID, "pen serial missing");
        } else if (op.doses == null) {
            Log.e(LOG_ID, "op.doses==null");
        } else {
            if (unattended) {
                InsulinPenManager.onScannedUnattended(op.specification.getSerial(), op.doses);
            } else {
                InsulinPenManager.onScanned(op.specification.getSerial(), op.doses);
            }
            return;
        }

        failure(vibrator);
        Applic.Toaster(act.getString(R.string.penfailed));
    }
}
