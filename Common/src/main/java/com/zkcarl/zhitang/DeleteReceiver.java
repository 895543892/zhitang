/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

import static com.zkcarl.zhitang.Log.doLog;
import static com.zkcarl.zhitang.Log.stack;
import static com.zkcarl.zhitang.Notify.penmutable;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class DeleteReceiver extends BroadcastReceiver {
    static private final String clearnotification = "clearnotification";
    static private final String LOG_ID = "DeleteReceiver";

    @Override
    public void onReceive(Context context, Intent intent) {
        Applic app=(Applic) context.getApplicationContext();
        app.initproc();
        final String action = intent.getAction();
        // Android 14+ lets the user swipe the ongoing notification away; repost it on
        // the next refresh even if the reading has not changed.
        Notify.forgetPublishedOngoingContent();
        try {
            if (action != null && action.equals(clearnotification)) {
                {if(doLog) {Log.i(LOG_ID, clearnotification + " Stop Alarm");};};
                Notify.stopalarm();
            } else
                {if(doLog) {Log.i(LOG_ID, clearnotification);};};
        } catch(Throwable th) {
                stack(LOG_ID,"onReceive",th);
        }
    }

    static PendingIntent getDeleteIntent() {
        Intent intent = new Intent(Applic.app, DeleteReceiver.class);
        intent.setAction(clearnotification);
	final int deleterequest = 2;
        return PendingIntent.getBroadcast(Applic.app, deleterequest, intent, PendingIntent.FLAG_UPDATE_CURRENT|penmutable);
    }

}
