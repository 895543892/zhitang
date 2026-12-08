/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;


import static com.zkcarl.zhitang.Log.doLog;

public class TimeZoneChangedReceiver extends BroadcastReceiver {
static final private String LOG_ID="TimeZoneChangedReceiver";

    @Override
    public void onReceive(Context context, Intent intent) {
       if(doLog) {
            String action=intent.getAction();
            Log.i(LOG_ID,"onReceive "+((action!=null)?action:" null"));
            };
       Applic.setremoveviews=true;
       final var app=Applic.app;
       if(app!=null) {
           final var curve=app.curve;
           if(curve!=null) {
                  curve.removeviews();            
                  }
             else
                  Log.i(LOG_ID, "app.curve==null");
           }
        else {
            Log.i(LOG_ID, "Applic.app==null");
            
            }
       Notify.mkDateformat();
       bluediag.mktimeformat();
      }

    }

