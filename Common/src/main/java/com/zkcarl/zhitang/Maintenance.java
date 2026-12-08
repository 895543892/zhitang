/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;
import android.app.Activity;
import android.app.AlarmManager;
import android.app.Application;
import android.app.KeyguardManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

import java.util.ArrayList;
import java.util.Calendar;

import static android.app.AlarmManager.RTC_WAKEUP;
import static android.app.PendingIntent.getBroadcast;
import static android.content.Context.ALARM_SERVICE;
import static android.os.SystemClock.elapsedRealtime;
import static com.zkcarl.zhitang.Log.doLog;

public class Maintenance extends BroadcastReceiver {
static final private String LOG_ID="Maintenance";
        @Override
        public void onReceive(Context context, Intent intent) {
		 {if(doLog) {Log.i(LOG_ID,"onReceive");};};
		if(Applic.initproccalled) 
			Natives.maintenance();

        }


static    void setMaintenancealarm(Context context) {
	 {if(doLog) {Log.i(LOG_ID,"setMaintenancealarm");};};
        final int alarmrequest = 0;
        Intent alarmintent = new Intent(context, Maintenance.class);

	final int alarmflags;
	if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.M) {
	   alarmflags = PendingIntent.FLAG_IMMUTABLE;
	}
	else
	   alarmflags = 0;

        PendingIntent onalarm = getBroadcast(context, alarmrequest, alarmintent, alarmflags);
        AlarmManager manager= (AlarmManager) context.getSystemService(ALARM_SERVICE);
	Calendar calendar = Calendar.getInstance();
	var nu=System.currentTimeMillis();
	calendar.setTimeInMillis(nu);
	calendar.set(Calendar.HOUR_OF_DAY, 3);
	var gooff=calendar.getTimeInMillis();
	if(gooff<nu)
		gooff+=1000L*60*60*24L;
	manager.setInexactRepeating(AlarmManager.RTC_WAKEUP,gooff, AlarmManager.INTERVAL_DAY, onalarm);
    }


   }
