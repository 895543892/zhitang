/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

import static com.zkcarl.zhitang.Log.doLog;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class ConnectReceiver extends BroadcastReceiver {
static final private String LOG_ID="ConnectReceiver";
        @Override
  public void onReceive(Context context, Intent intent) {
      // Receiver is not exported; still reject system-looking actions so a
      // mistaken PendingIntent cannot treat BOOT_COMPLETED as a device name.
      String id = intent != null ? intent.getAction() : null;
      if (id == null || id.isEmpty() || id.startsWith("android.intent.action.")) {
          if (doLog) {
              Log.i(LOG_ID, "onReceive ignored action=" + id);
          }
          return;
      }
      var blue=SensorBluetooth.blueone;
      if(blue!=null) {
            if(doLog) {Log.i(LOG_ID,"onReceive "+id);};
            blue.connectNamedDevice(id,0);
           }
      else {
          if (doLog) {
              Log.i(LOG_ID, "onReceive no active Sensor");
              }
       }

      }

//static private PendingIntent onalarm=null ;
/*
TODO:
What with multiple DexCom sensors?
- Previous alarm will be concalled by second sensor, so that first will not be issued.
- not all sensors should be connected, only the one setting the alarm. */

    }
