/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

import android.app.Application;

import static com.zkcarl.zhitang.Natives.hasalarmloss;

/**
 * Abstract since it implements GlucoseAlarmHandler without handlealarm(): the base is never
 * instantiated on its own (nothing news it up), and requiring the override at compile time is
 * the point -- today a flavour could forget handlealarm() and nothing would say so until the
 * alarm fired.
 */
public abstract class SuperGlucoseAlarms implements GlucoseAlarmHandler {
    final private static String LOG_ID="SuperGlucoseAlarms";
public SuperGlucoseAlarms(Application context) {
	Notify.init(context);
	com.zkcarl.zhitang.alerts.AlertRuntimeManager.INSTANCE.ensureMonitoring();
	// An unanswered alarm may already be outstanding from before a restart, so the
	// SMS watchdog has to come up with the alert runtime rather than on first edit.
	com.zkcarl.zhitang.sms.SmsWatchdog.ensureRunning(context);
	}

//static final long showtime = Notify.glucosetimeout;


public	static long waitmmsec() {
	final short minutes = Natives.readalarmsuspension(4);
	final long mmsec = (minutes * 60 - 20) * 1000L;
	return mmsec;
	}


boolean saidloss = false;

    @Override
public  void setLossAlarm() {
    if(hasalarmloss()) {
         saidloss = false;
         final long nu = System.currentTimeMillis();
         SuperGattCallback.lastfoundL=nu;
//         Libre2GattCallback.oldtime = nu + Notify.glucosetimeout;
         LossOfSensorAlarm.setalarm(Applic.app, nu + waitmmsec());
       }
}

    @Override
public void setagealarm(final long numsec,long showtime) {
    Notify.stoplossalarm();

    saidloss = false;
    SuperGattCallback.lastfoundL=numsec;
   // Libre2GattCallback.oldtime = numsec + showtime;
    var oldtime = numsec + showtime;
    LossOfSensorAlarm.setalarm(Applic.app, oldtime);
    }



		}
