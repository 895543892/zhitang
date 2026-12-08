/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

import android.app.AlarmManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

import static android.app.AlarmManager.RTC_WAKEUP;
import static android.app.PendingIntent.getBroadcast;
import static android.content.Context.ALARM_SERVICE;
import static com.zkcarl.zhitang.Applic.isWearable;
import static com.zkcarl.zhitang.Log.doLog;

public class LossOfSensorAlarm extends BroadcastReceiver {
static final private String LOG_ID="LossOfSensorAlarm";
@Override
public void onReceive(Context context, Intent intent) {
       {if(doLog) {Log.i(LOG_ID,"onReceive ");};};
       Applic app=(Applic) context.getApplicationContext();
       app.initproc();
       SuperGattCallback.initAlarmTalk();
       SuperGattCallback.glucosealarms.handlealarm();
       if(!keeprunning.started) {
            Applic.possiblybluetooth(context) ;
            }
        }

static private PendingIntent onalarm=null ;
static void mkintents(Context context) {
    if(onalarm==null) {
        final int alarmrequest = 4;
        final int alarmflags;
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.M) {
            alarmflags = PendingIntent.FLAG_IMMUTABLE;
            }
        else
             alarmflags = 0;
        Intent alarmintent = new Intent(context, LossOfSensorAlarm.class);
        onalarm = getBroadcast(context, alarmrequest, alarmintent, alarmflags);
        }
    }
static    void setalarm(Context context, long alarmtime) {
    try {
        alarmtime+=20*1000;
        mkintents(context);
        {if(doLog) {Log.i(LOG_ID,"setalarm "+alarmtime);};};
        final int type=RTC_WAKEUP;

        AlarmManager manager= (AlarmManager) context.getSystemService(ALARM_SERVICE);


        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if(isWearable) {
                 manager.setAlarmClock(new AlarmManager.AlarmClockInfo(alarmtime, onalarm), onalarm);
                 }
            else 
                manager.setExactAndAllowWhileIdle(type,alarmtime,onalarm);
           }
        else
            manager.setExact(type,alarmtime,onalarm);
       }
       catch(Throwable e) {
           Log.stack(LOG_ID,"setalarm", e);
           }
    finally {
        {if(doLog) {Log.i(LOG_ID,"after setalarm");};};
        }
    }

static void cancelalarm() {
    if(onalarm!=null) {
        {if(doLog) {Log.i(LOG_ID,"cancelalarm");};};
        Notify.shownovalue();
        AlarmManager manager= (AlarmManager) Applic.app.getSystemService(ALARM_SERVICE);
        manager.cancel(onalarm);
        onalarm=null;//TODO: ?????
        }
    }
    }
