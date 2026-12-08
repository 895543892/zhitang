/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;
import static android.content.Context.RECEIVER_EXPORTED;
import static com.zkcarl.zhitang.Log.doLog;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;

import androidx.core.content.ContextCompat;

import com.eveningoutpost.dexdrip.services.broadcastservice.models.Settings;

public class watchdrip extends BroadcastReceiver {
private static String  LOG_ID="watchdrip";
private static final double MGDL_PER_MMOLL=18.0182;

 static   String  tostring(Bundle bundle) {
        if(bundle==null)
            return "";
        var builder = new StringBuilder();
        builder.append("bundle content\n");
        var keys = bundle.keySet();
        for(var key: keys) {
            builder.append("[" + key + "]<->[" + bundle.get(key) + "]\n");
        }
        return builder.toString();
    } 
        @Override
        public void onReceive(Context context, Intent intent) {
           	{if(doLog) {Log.i(LOG_ID,"onReceive ");};};
		var extras=intent.getExtras();
		if(doLog) Natives.log(tostring(extras));
		var function=extras.getString("FUNCTION","");
		if("update_bg_force".equals(function)) {
			String key=extras.getString("PACKAGE",null);
			if(key==null) {
				Log.e(LOG_ID,"no package");
				return;
				}
//			WearInt.settings  = intent.getParcelableExtra("SETTINGS");
			Settings settings= extras.getParcelable("SETTINGS");
			if(settings==null) {
					Log.e(LOG_ID,"settings==null");
					return;
				}
			WearInt.mapsettings.put(key,settings);
			var current=CurrentDisplaySource.resolveCurrent(Notify.glucosetimeout);
			if(current!=null) {
				double mgdl=Applic.unit==1?current.getPrimaryValue()*MGDL_PER_MMOLL:current.getPrimaryValue();
				var newintent=WearInt.mksendglucoseintent(settings,mgdl,current.getRate(),0,current.getTimeMillis());
				newintent.putExtra( "FUNCTION","update_bg_force");
				newintent.setPackage(key);
				Applic.app.sendBroadcast(newintent);
				return;
				}
			var gl=Natives.getlastGlucose();
			if(gl==null)
					return;
			long res=gl[1];
			int glumgL = (int) (res & 0xFFFFFFFFL);
			if (glumgL != 0) {
				int alarm = (int) ((res >> 48) & 0xFFL);
				float rate = SuperGattCallback.packedRate(res);
				var newintent=WearInt.mksendglucoseintent(settings,glumgL/10.0,rate,alarm,  gl[0]*1000L);
				newintent.putExtra( "FUNCTION","update_bg_force");
				newintent.setPackage(key);
				Applic.app.sendBroadcast(newintent);
				}
			}

        	}
static private watchdrip receiver=null;
@SuppressLint("UnspecifiedRegisterReceiverFlag")
static void register() {
	if(receiver==null)
		receiver=new watchdrip();
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        Applic.app.registerReceiver(receiver, new IntentFilter("com.eveningoutpost.dexdrip.watch.wearintegration.BROADCAST_SERVICE_RECEIVER"),RECEIVER_EXPORTED);
    }
	else
        Applic.app.registerReceiver(receiver, new IntentFilter("com.eveningoutpost.dexdrip.watch.wearintegration.BROADCAST_SERVICE_RECEIVER"));
}
static void unregister() {
	if(receiver!=null) {
        try {
            Applic.app.unregisterReceiver(receiver);
            } 
       catch(Throwable th) {
          Log.stack(LOG_ID,"unregister",th);
            }
        }
	}

public static void set(boolean val) {
	SuperGattCallback.doWearInt=val;
	if(val) {
		register();
		}
	else
		unregister();
	}
}
