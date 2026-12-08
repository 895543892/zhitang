/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.Bundle;

import static com.zkcarl.zhitang.Log.doLog;

public class SendLikexDrip   {
    public static final String ACTION = "com.eveningoutpost.dexdrip.BgEstimate";
    private static final String EXTRA_BG_ESTIMATE = "com.eveningoutpost.dexdrip.Extras.BgEstimate";
    private static final String EXTRA_BG_SLOPE_NAME = "com.eveningoutpost.dexdrip.Extras.BgSlopeName";
   private static final String EXTRA_BG_SLOPE = "com.eveningoutpost.dexdrip.Extras.BgSlope";
    private static final String EXTRA_SENSOR_BATTERY = "com.eveningoutpost.dexdrip.Extras.SensorBattery";
private static final String EXTRA_SENSOR_STARTED_AT = "com.eveningoutpost.dexdrip.Extras.SensorStartedAt";
    private static final String EXTRA_TIMESTAMP = "com.eveningoutpost.dexdrip.Extras.Time";
   private static final String EXTRA_DATA_SOURCE_INFO = "com.eveningoutpost.dexdrip.Extras.SourceInfo";
    private static final String EXTRA_NOISE = "com.eveningoutpost.dexdrip.Extras.Noise";
    private static final String EXTRA_NS_NOISE_LEVEL = "com.eveningoutpost.dexdrip.Extras.NsNoiseLevel";
    private static final String EXTRA_NOISE_SIGMA = "com.zkcarl.zhitang.Extras.NoiseSigmaMgdl";
private static final String LOG_ID="SendLikexDrip";
/*
private static int getBatteryLevel() { 
        final Intent batteryIntent = Applic.app.registerReceiver(null, new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
        try {
            int level = batteryIntent.getIntExtra(BatteryManager.EXTRA_LEVEL, -1);
            int scale = batteryIntent.getIntExtra(BatteryManager.EXTRA_SCALE, -1);
            if (level == -1 || scale == -1) {
            Log.e(LOG_ID,"level="+level+" scale="+scale);
                return 50;
            }
            int perc= (int) (((float) level / (float) scale) * 100.0f);
        {if(doLog) {Log.i(LOG_ID,"BatteryLevel="+perc);};};
        return perc;
        } catch (Throwable error) {
            String mess=error!=null?error.getMessage():null;
            Log.e(LOG_ID,"getBatteryLevel "+mess);

            return 50;
            }   
    } */
static void putNoiseExtras(Bundle extras, NoiseEstimate noise) {
    if (noise == null) return;
    final float variance = noise.getVarianceMgdl2();
    extras.putDouble(EXTRA_NOISE, variance);
    extras.putString(EXTRA_NS_NOISE_LEVEL, Integer.toString(noise.getNightscoutLevel()));
    extras.putDouble(EXTRA_NOISE_SIGMA, noise.getSigmaMgdl());
    }

static Bundle mkGlucosebundle(ExchangeGlucosePayload payload,long sensorStartmsec) {
    Bundle extras = new Bundle();
    extras.putDouble(EXTRA_BG_ESTIMATE,payload.primaryMgdl);
    extras.putString(EXTRA_BG_SLOPE_NAME,payload.trendName);

    extras.putDouble(EXTRA_BG_SLOPE,(double)payload.trendRate/60000.0);
    extras.putLong(EXTRA_TIMESTAMP,payload.timeMillis);
    extras.putLong(EXTRA_SENSOR_STARTED_AT,sensorStartmsec);
    extras.putString(EXTRA_DATA_SOURCE_INFO, SensorSourceResolver.resolveXdripSourceInfo(payload.sensorId, payload.sensorGen));
    putNoiseExtras(extras, payload.noise);
//        extras.putInt(EXTRA_SENSOR_BATTERY,100);
    return extras;
      }

private static String[] names=null;
public static  void setreceivers() {
    names=Natives.xdripRecepters();
    }
static void broadcastglucose(ExchangeGlucosePayload payload,long sensorStartmsec) {
    if(names==null)
        return;
    {
    if(doLog) {Log.i(LOG_ID,"broadcastglucose "+payload.primaryMgdl+" sensor="+payload.sensorId);};};
    send(mkGlucosebundle(payload, sensorStartmsec));
    }

/** A reading that was missed live (history backfill), sent under its own timestamp like xDrip does. */
public static void broadcastBackfill(String sensorId,int sensorGen,double mgdl,long timeMillis,float rateMgdlPerMinute,long sensorStartmsec) {
    if(names==null)
        return;
    // Backfill carries no noise: the estimate describes the live window.
    final ExchangeTrend trend=ExchangeTrend.fromRate(rateMgdlPerMinute);
    Bundle extras = new Bundle();
    extras.putDouble(EXTRA_BG_ESTIMATE,mgdl);
    extras.putString(EXTRA_BG_SLOPE_NAME,trend.name);
    extras.putDouble(EXTRA_BG_SLOPE,(double)trend.rateMgdlPerMinute/60000.0);
    extras.putLong(EXTRA_TIMESTAMP,timeMillis);
    extras.putLong(EXTRA_SENSOR_STARTED_AT,sensorStartmsec);
    extras.putString(EXTRA_DATA_SOURCE_INFO, SensorSourceResolver.resolveXdripSourceInfo(sensorId, sensorGen));
    send(extras);
    }

private static void send(Bundle extras) {
    final Context context=Applic.app;
    Intent intent = new Intent(ACTION);
    intent.putExtras(extras);
    intent.addFlags(Intent.FLAG_INCLUDE_STOPPED_PACKAGES);
    for(var name:names) {
        if(name!=null) {
            intent.setPackage(name);
            context.sendBroadcast(intent);
            {if(doLog) {Log.i(LOG_ID,name);};};
            }
       }
    }
    
}
