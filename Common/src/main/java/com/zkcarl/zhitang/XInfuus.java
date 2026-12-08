/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

import static com.zkcarl.zhitang.Log.doLog;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

public class XInfuus {
private static final String LOG_ID="XInfuus";
private static String[] librenames;
private static final Object activationLock = new Object();
private static String lastActivatedSerial;
private static long lastActivatedStartSec;
    private static void sendIntent(Context context,Intent intent) {
	intent.addFlags(Intent.FLAG_INCLUDE_STOPPED_PACKAGES);
	for(var name:librenames) {
		intent.setPackage(name);
		context.sendBroadcast(intent);
		{if(doLog) {Log.i(LOG_ID,"send to "+name);};};
		}
    }

static public void setlibrenames() {
	if(Applic.isWearable)
		return;
	librenames=Natives.librelinkRecepters();
	}

    private static Bundle setSerial(String serial) {
        final String stableSerial = SensorIdentity.resolveAppSensorId(serial);
        Bundle bundle = new Bundle();
        bundle.putString("sensorSerial", stableSerial != null ? stableSerial : serial);
        return bundle;
    }
/*
    private static Bundle getSensorFields(Sensor sensor) {
        Bundle bundle = new Bundle();
        bundle.putLong("sensorStartTime", sensor.getSensorStartTime().getTime());
        return bundle;
    } 

    private static Bundle setCurrent(boolean val) {
        Bundle bundle = new Bundle();
        bundle.putBundle("currentSensor", val);
        return bundle;
    }

    */
public static final String glucoseaction=
	Applic.isWearable ? "" : "com.librelink.app.ThirdPartyIntegration.GLUCOSE_READING";
public static void sendGlucoseBroadcast(String serial, double currentGlucose,float rate,long mmsec,long sensorStartmsec) {
	if(Applic.isWearable)
		return;
	final Context context=Applic.app;
        final String stableSerial = SensorIdentity.resolveAppSensorId(serial) != null
                ? SensorIdentity.resolveAppSensorId(serial)
                : serial;
        if(sensorStartmsec>0L) {
            maybeSendSensorActivateBroadcast(context, stableSerial, sensorStartmsec/1000L);
        }
        Intent intent = new Intent(glucoseaction);
        intent.putExtra("glucose", currentGlucose);
        intent.putExtra("timestamp", mmsec);
        intent.putExtra("bleManager", setSerial(stableSerial));
        sendIntent(context,intent);
    }

public static void sendGlucoseBroadcast(String serial, double currentGlucose,float rate,long mmsec) {
        sendGlucoseBroadcast(serial, currentGlucose, rate, mmsec, 0L);
    }

    private static Bundle getSensorFields(long startmmsec) {
        Bundle bundle = new Bundle();
        bundle.putLong("sensorStartTime", startmmsec);
        return bundle;
    }

    private static void maybeSendSensorActivateBroadcast(Context context,String serial,long startsec) {
        final String stableSerial = SensorIdentity.resolveAppSensorId(serial) != null
                ? SensorIdentity.resolveAppSensorId(serial)
                : serial;
        if(stableSerial==null||stableSerial.isEmpty()||startsec<=0L) {
            return;
        }
        synchronized (activationLock) {
            if(stableSerial.equals(lastActivatedSerial) && lastActivatedStartSec == startsec) {
                return;
            }
            lastActivatedSerial = stableSerial;
            lastActivatedStartSec = startsec;
        }
        sendSensorActivateBroadcastInternal(context, stableSerial, startsec);
    }

    private static void sendSensorActivateBroadcastInternal(Context context,String serial,long startsec) {
        if(serial==null||serial.isEmpty()||startsec<=0L) {
            return;
        }
        Intent intent = new Intent("com.librelink.app.ThirdPartyIntegration.SENSOR_ACTIVATE");
        intent.putExtra("sensor", getSensorFields(startsec*1000L));
        intent.putExtra("bleManager", setSerial(serial));
        sendIntent(context, intent);
    }

    public static void sendSensorActivateBroadcast(Context context,String serial,long startsec) {
        if(Applic.isWearable)
            return;
        maybeSendSensorActivateBroadcast(context, serial, startsec);
    } 
}
