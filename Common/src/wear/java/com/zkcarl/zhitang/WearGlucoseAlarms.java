/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

import android.app.Application;

import static com.zkcarl.zhitang.Applic.isWearable;
import static com.zkcarl.zhitang.Log.doLog;
import static com.zkcarl.zhitang.Natives.hasalarmloss;

public class WearGlucoseAlarms extends SuperGlucoseAlarms {
    final private static String LOG_ID="GlucoseAlarms";
public WearGlucoseAlarms(Application context) {
    super(context);
    }

    @Override
public    void handlealarm() {
        SensorBluetooth.reconnectall();
        final long nu = System.currentTimeMillis();
        final var view=Floating.floatview;
        if(view!=null) {
            view.postInvalidate();
            }
        com.zkcarl.zhitang.glucosecomplication.WearComplicationValue.updateall();

        long wastime = SuperGattCallback.lastfoundL;
        if(wastime==0L) {
            wastime=Natives.lastglucosetime();
            }
        final long tryagain = nu + Notify.glucosetimeout;
        long nexttime=tryagain;

        if(hasalarmloss() && !SensorIdentity.mainSensorWasRemoved())  {
            final long afterwait = waitmmsec() + wastime;
            if(afterwait > nu) {
                if(doLog) {Log.i(LOG_ID, "handlealarm notify");};
                nexttime = (afterwait < tryagain)  ? afterwait : tryagain;
            } else {
                if(!saidloss) {
                    if(doLog) {Log.i(LOG_ID, "handlealarm alarm");};
                    long lasttime=Natives.lastglucosetime( );
                    if(lasttime!=0L)
                        wastime=lasttime;
                    // A suppressed outage remains pending for the next scheduled check.
                    saidloss = Notify.onenot.lossalarm(wastime);
                    }
               else {
                    if(doLog) {Log.i(LOG_ID, "handlealarm saidloss==true");};
                  }
               }
            }
        LossOfSensorAlarm.setalarm(Applic.app, nexttime);
        Natives.wakestreamsender();
        WearSync2.requestSync();
    }


}
