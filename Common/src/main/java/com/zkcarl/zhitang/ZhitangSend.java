/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import static com.zkcarl.zhitang.Log.doLog;

public class ZhitangSend   {
    public static final String ACTION = "com.zkcarl.zhitang.glucose.Minute";
    private static final String SERIAL = "com.zkcarl.zhitang.glucose.Minute.SerialNumber";
    private static final String MGDL = "com.zkcarl.zhitang.glucose.Minute.mgdl";
	private static final String GLUCOSECUSTOM = "com.zkcarl.zhitang.glucose.Minute.glucose";
	private static final String RATE = "com.zkcarl.zhitang.glucose.Minute.Rate";
	private static final String TREND = "com.zkcarl.zhitang.glucose.Minute.Trend";
	private static final String TREND_NAME = "com.zkcarl.zhitang.glucose.Minute.TrendName";
    private static final String ALARM = "com.zkcarl.zhitang.glucose.Minute.Alarm";
    private static final String TIME = "com.zkcarl.zhitang.glucose.Minute.Time";
    // GDH-standard extras: classic remaining-action IOB and COB, plus the
    // computation timestamp GDH uses for its obsolescence check.
    private static final String IOB = "com.zkcarl.zhitang.glucose.Minute.IOB";
    private static final String COB = "com.zkcarl.zhitang.glucose.Minute.COB";
    private static final String IOBCOBTIME = "com.zkcarl.zhitang.IOB_COB_time";
    // NG extension: activity-based "effective" IOB (ignored by current GDH).
    private static final String EIOB = "com.zkcarl.zhitang.glucose.Minute.eIOB";
private static final String LOG_ID="ZhitangSend";

private static Bundle mkGlucosebundle(String SerialNumber, ExchangeGlucosePayload payload, int alarm, float[] iobcob, long iobComputedAt) {
      Bundle extras = new Bundle();
        extras.putString(SERIAL,SerialNumber);
	extras.putInt(MGDL,payload.primaryMgdl);
	extras.putFloat(GLUCOSECUSTOM,(float)payload.primaryDisplayValue);
        extras.putFloat(RATE,payload.rate);
        extras.putInt(TREND,payload.trendIndex);
        extras.putString(TREND_NAME,payload.trendName);
        extras.putInt(ALARM,alarm);
        extras.putLong(TIME,payload.timeMillis);
	if(iobcob!=null&&iobcob.length>=3) {
		boolean any=false;
		if(!Float.isNaN(iobcob[0])) { extras.putFloat(IOB,iobcob[0]); any=true; }
		if(!Float.isNaN(iobcob[1])) { extras.putFloat(EIOB,iobcob[1]); any=true; }
		if(!Float.isNaN(iobcob[2])) { extras.putFloat(COB,iobcob[2]); any=true; }
		if(any) extras.putLong(IOBCOBTIME,iobComputedAt);
		}
	return extras;
	  }

private static String[] names=null;
public static  void setreceivers() {
	names=Natives.glucodataRecepters();
	}
private static volatile String lastSerial=null;
private static volatile ExchangeGlucosePayload lastPayload=null;
private static volatile int lastAlarm=0;

// A journal edit between readings: repeat the last glucose intent so the
// fresh IOB/COB extras go out right away instead of at the next reading.
// Receivers treat the unchanged glucose time as a duplicate and only take
// the insulin data (GlucoDataHandler wants 45s between readings but has a
// separate path for IOB/COB-only intents).
public static void rebroadcastIob() {
	final ExchangeGlucosePayload payload=lastPayload;
	if(payload==null)
		return;
	broadcastglucose(lastSerial,payload,lastAlarm);
	}
static void broadcastglucose(String SerialNumber, ExchangeGlucosePayload payload, int alarm) {
	if(names==null)
		return;
	lastSerial=SerialNumber;
	lastPayload=payload;
	lastAlarm=alarm;
	{if(doLog) {Log.i(LOG_ID,"broadcastglucose "+payload.primaryDisplayValue+" rate="+payload.rate);};};
        final Context context=Applic.app;
        Intent intent = new Intent(ACTION);
	final long iobComputedAt=System.currentTimeMillis();
	intent.putExtras(mkGlucosebundle(SerialNumber, payload, alarm, JournalIobAccess.snapshot(iobComputedAt), iobComputedAt));
	intent.addFlags(Intent.FLAG_INCLUDE_STOPPED_PACKAGES);
	for(var name:names) {
		if(name!=null) {
		      {if(doLog) {Log.i(LOG_ID,name);};};
	      	      intent.setPackage(name);
		      context.sendBroadcast(intent);
		      }
	   	}
	}
	/*
static void broadcastglucose(String SerialNumber, int mgdl, float gl, float rate, int alarm, long timmsec) {
	{if(doLog) {Log.i(LOG_ID,"broadcastglucose "+gl+" rate="+rate);};};
        final Context context=Applic.app;
        Intent intent = new Intent(ACTION);
	intent.putExtras(mkGlucosebundle(SerialNumber, mgdl, gl, rate, alarm,timmsec));
	intent.addFlags(Intent.FLAG_INCLUDE_STOPPED_PACKAGES);
   	var receivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
	   for(var resolveInfo : receivers) {
	   	String name=resolveInfo.activityInfo.packageName;
		if(name!=null) {
			{if(doLog) {Log.i(LOG_ID,name);};};
	      		intent.setPackage(name);
		      context.sendBroadcast(intent);
		      }
	   	}
	}*/
	
}
