/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;
import android.app.Activity;
import android.app.AlarmManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

import java.util.ArrayList;

import static android.app.AlarmManager.RTC_WAKEUP;
import static android.app.PendingIntent.getBroadcast;
import static android.content.Context.ALARM_SERVICE;
import static com.zkcarl.zhitang.Applic.isWearable;
import static com.zkcarl.zhitang.Log.doLog;

public class NumAlarm extends BroadcastReceiver {
static final private String LOG_ID="NumAlarm";

	/** Signature-protected; only this app (and the system for boot) may send here. */
	public static final String PERMISSION_INTERNAL_RECEIVER =
		"com.zkcarl.zhitang.permission.INTERNAL_RECEIVER";

	/** Package-scoped actions for AlarmManager PendingIntents (never null/empty). */
	public static final String ACTION_NUM_ALARM =
		"com.zkcarl.zhitang.action.INTERNAL_NUM_ALARM";
	public static final String ACTION_PROFILE_ALARM =
		"com.zkcarl.zhitang.action.INTERNAL_PROFILE_ALARM";

        @Override
        public void onReceive(Context context, Intent intent) {
	   String action=intent != null ? intent.getAction() : null;
	   // Exported for BOOT_COMPLETED / OEM quickboot only. AlarmManager
	   // PendingIntents always carry an internal action. Reject missing actions —
	   // an explicit component + null action used to reach initproc/handlealarm.
	   if (!isAllowedAction(action)) {
		{if(doLog) {Log.i(LOG_ID,"onReceive ignored action="+action);};};
		return;
	   }
           Applic app=(Applic) context.getApplicationContext();
          app.initproc();
	   {if(doLog) {Log.i(LOG_ID,"onReceive "+((action!=null)?action:" null"));};};
	   handlealarm(app);
	   if(ACTION_PROFILE_ALARM.equals(action)) {
                        if(Natives.set2Schedule()) {
                            SuperGattCallback.initAlarmTalk();
                            VoiceReadings.changed();
                            }
		}
	   final boolean fromBoot = Intent.ACTION_BOOT_COMPLETED.equals(action)
			|| "android.intent.action.QUICKBOOT_POWERON".equals(action);
	   if (fromBoot) {
		// Heavy bring-up off the exported receiver; AlarmManager paths stay sync.
		BootInitWorker.enqueue(context);
	   } else if (!keeprunning.started) {
		Applic.possiblybluetooth(context);
	   }
        }

/** Package-visible for unit tests; also the allow-list for the exported BOOT receiver. */
public static boolean isAllowedAction(String action) {
	if (action == null || action.isEmpty()) return false;
	if (Intent.ACTION_BOOT_COMPLETED.equals(action)) return true;
	if ("android.intent.action.QUICKBOOT_POWERON".equals(action)) return true;
	if (ACTION_NUM_ALARM.equals(action)) return true;
	if (ACTION_PROFILE_ALARM.equals(action)) return true;
	return false;
}

static void killprogram(int ret) {
		Notify.cancelmessages();
		Activity act=Applic.app.getActivity();
		if(act!=null)
			act.finish();
		keeprunning.stop();
		android.util.Log.i("NumAlarm","closed");
		System.exit(ret);
		}
static private void numalarm(Application mApp) {
    	int[] nums=Natives.numAlarmEvents();
    	if(nums==null)
    		return;
	final int len= nums.length;
	if(len==0)
		return;
	ArrayList<String> labels=Natives.getLabels();

	int last=len-1;
	while(nums[last]>=labels.size()) {
		if(--last<0)
			return;
		}

	StringBuilder builder=new StringBuilder();
	int i=0;
	for(;i<last;i++) {
		int index= nums[i];
		if(index<labels.size()) {
			builder.append(labels.get(index));
			builder.append(mApp.getString(R.string.spacedand));
			}
		}
	builder.append(labels.get(nums[i]));
	builder.append(mApp.getString(R.string.notentered));
	Notify.init(mApp);
	Notify.onenot.amountalarm(builder.toString());
	}
static public void	   handlealarm(Application context) {
	numalarm(context);
	long firstNum=Natives.firstAlarm();
        long  firstProfile=Natives.nextScheduledProfileMSEC();
	if(firstNum>0L) {
                if(firstProfile==0L||firstProfile>firstNum) {
                    setalarm(context,firstNum,false);
                    return;
                    }
               }
        else {
                if(firstProfile==0L)
                        return;
                }
        setalarm(context,firstProfile,true);
	}
static  private  void setalarm(Context context, long alarmtime,boolean profiles) {
        final int alarmrequest = 6;
        Intent alarmintent = new Intent(context, NumAlarm.class);
        alarmintent.setAction(profiles ? ACTION_PROFILE_ALARM : ACTION_NUM_ALARM);
	final int alarmflags;
	if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.M) {
	   alarmflags = PendingIntent.FLAG_IMMUTABLE;
	}
	else
	   alarmflags = 0;

        PendingIntent onalarm = getBroadcast(context, alarmrequest, alarmintent, alarmflags);
        AlarmManager manager= (AlarmManager) context.getSystemService(ALARM_SERVICE);
//	manager.cancel(onalarm);//is done automatically
        final int type=RTC_WAKEUP;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if(isWearable) {
                 manager.setAlarmClock(new AlarmManager.AlarmClockInfo(alarmtime, onalarm), onalarm);
                 }
            else  {
                manager.setExactAndAllowWhileIdle(type,alarmtime,onalarm);
                }
            }
        else
            manager.setExact(type,alarmtime,onalarm);
    }


    }
