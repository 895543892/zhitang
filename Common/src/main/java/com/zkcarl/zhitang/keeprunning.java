/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.PowerManager;

import static com.zkcarl.zhitang.Applic.isWearable;
import static com.zkcarl.zhitang.Log.doLog;
import static com.zkcarl.zhitang.Log.stack;
//import static com.zkcarl.zhitang.Natives.getwakelock;

public class keeprunning extends Service {
static boolean started=false;
static keeprunning theservice=null;
static final String LOG_ID="keeprunning";

private void logLifecycleState(String event, Intent intent) {
   try {
      Log.i(LOG_ID,event
              +" intent="+(intent==null?"null":intent.getAction())
              +" bluetooth="+Natives.getusebluetooth()
              +" backupHosts="+Natives.activeBackupHostNr()
              +" nightscoutEnabled="+Natives.getuseuploader()
              +" nightscoutRunning="+Natives.getnightscoutuploaderrunning());
      }
   catch(Throwable error) {
      stack(LOG_ID,event+" state unavailable",error);
      }
   }
/*
static void turnonwakelock() {
   PowerManager powerManager = (PowerManager) Applic.app.getSystemService(POWER_SERVICE);
   wakeLock = powerManager.newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "Zhitang::keeprunning");
   wakeLock.acquire();
   } 
static void   turnoffwakelock() {
   if(wakeLock!=null) {
      wakeLock.release();
      wakeLock=null;
      }
   }


public static void setWakelock(boolean isChecked) {
    final boolean wakened = Natives.getwakelock();
    if(isChecked != wakened) {
       Natives.setwakelock(isChecked);
       if(isChecked)
         keeprunning.turnonwakelock();
      else
         keeprunning.turnoffwakelock();
      }
   } */

static PowerManager.WakeLock wakeLock =null;
 @Override
  public int onStartCommand(Intent intent, int flags, int startId) {
       {if(doLog) {Log.i(LOG_ID,"onStartCommand flags="+flags+" startId="+startId+" started="+started);};};
       if (!com.zkcarl.zhitang.license.LicenseRuntime.entitled()) {
                Notify.foregroundnot(this);
                started = false;
                stopSelf();
                return Service.START_NOT_STICKY;
                }
       if(started&&theservice==this) {
                logLifecycleState("onStartCommand-already-started",intent);
                return Service.START_STICKY;//NODIG?
                }
       if(started) {
                Log.w(LOG_ID,"repairing stale service state before start");
                started=false;
                }
       started=true;
       Applic app=(Applic) getApplicationContext();
       app.initproc();
       CloneBackgroundLiveness.sync();
       logLifecycleState("onStartCommand",intent);
       if(Natives.getfloatglucose()&&!Natives.getHideFloatInApp()) 
                Floating.makefloat();
        try {
          if(intent==null) {
             if(!Applic.possiblybluetooth(this)) {
                if(Natives.activeBackupHostNr( )<=0) {
                   Log.w(LOG_ID,"sticky restart stopped: no Bluetooth or backup-host work");
                   started=false;
                   stopSelf();
                   return Service.START_NOT_STICKY;
                   }
                }
             }
             theservice=this;
             Notify.foregroundnot(this);
             return Service.START_STICKY;
            } 
        catch(Throwable e) {
                 started=false;
                 stack(LOG_ID,e) ;
                 stopSelf();
                 return Service.START_NOT_STICKY;
               }
  }

  @Override
  public IBinder onBind(Intent intent) {
    return null;
  }

  @Override
  public void onTaskRemoved(Intent rootIntent) {
    logLifecycleState("onTaskRemoved",rootIntent);
    super.onTaskRemoved(rootIntent);
  }

  @Override
  public void onDestroy() {
    logLifecycleState("onDestroy",null);
    Notify.invalidateStartupRestore(this);
    Notify.cancelOngoingNotificationRefreshes(this);
    CloneBackgroundLiveness.release();
    CloneRecoveryWake.releaseAll();
    if(theservice==this) {
      theservice=null;
      started=false;
    }
    super.onDestroy();
  }

static boolean start(Context context) {
      try {
       if(!started||theservice==null) {
          {if(doLog) {Log.i(LOG_ID,"start keeprunning");};};
          Intent i = new Intent(context, keeprunning.class);
           context.startService(i);
           if(theservice!=null)
               Notify.foregroundnot(theservice);
           return true;
          }
         
      } catch (Throwable e) {
         stack(LOG_ID, e);
      }
   return false;
   }
void stopper() {
   logLifecycleState("stopper",null);
   Notify.invalidateStartupRestore(this);
   Notify.cancelOngoingNotificationRefreshes(this);
   stopForeground(true);
   stopSelf();
//   turnoffwakelock();
   {if(doLog) {Log.i(LOG_ID,"Stopped");};};
   }
static void stop() {
//   context.stopService(new Intent(context, keeprunning.class));
   LossOfSensorAlarm.cancelalarm();
   if(theservice!=null) {
      theservice.stopper();
      theservice=null;
      started=false;
      }
   }

};
