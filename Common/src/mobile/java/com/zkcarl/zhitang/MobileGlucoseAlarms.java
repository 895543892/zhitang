/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

import android.app.Application;

import static com.zkcarl.zhitang.Log.doLog;
import static com.zkcarl.zhitang.Natives.hasalarmloss;

public class MobileGlucoseAlarms extends SuperGlucoseAlarms {
    final private static String LOG_ID="GlucoseAlarms";
public MobileGlucoseAlarms(Application context) {
    super(context);
    }

    @Override
public    void handlealarm() {
    SensorBluetooth.reconnectall();
    SensorBluetooth.ensureCurrentSensorSelection();
    final var view=Floating.floatview;
    if(view!=null) {
        view.postInvalidate();
        }
    final boolean haslossalarm=hasalarmloss();
    long wastime = SuperGattCallback.lastfoundL;
    if(wastime==0L) {
        wastime=Natives.lastglucosetime();
        }

    final long nu = System.currentTimeMillis();
        boolean shouldwake = Natives.shouldwakesender();
        final long tryagain = nu + Notify.glucosetimeout;
        if(!SensorIdentity.hasMainSensor()) {
            // Nothing can have gone silent. The next reading arms this alarm again, so unless
            // a sender still has to be woken, let it lapse.
            if(doLog) {Log.i(LOG_ID, "handlealarm no sensor");};
            Notify.stoplossalarm();
            if(shouldwake) {
                LossOfSensorAlarm.setalarm(Applic.app, tryagain);
                MessageSender.sendwakestream();
                Natives.wakestreamsender();
                }
            return;
            }

    long nexttime=tryagain;
        if(!haslossalarm) {
            Notify.onenot.oldnotification(wastime);
            }
        else  {
            final long afterwait = waitmmsec() + wastime;
            if(afterwait > nu) {
                if(doLog) {Log.i(LOG_ID, "handlealarm notify");};;
                Notify.onenot.oldnotification(wastime);
                SuperGattCallback.previousglucose=null;
                nexttime = (afterwait < tryagain)  ? afterwait : tryagain;
            } else {
                if(!saidloss) {
                    if(doLog) {Log.i(LOG_ID, "handlealarm alarm");};;
                    long lasttime=Natives.lastglucosetime( );
                    if(lasttime!=0L)
                        wastime=lasttime;
                    // A suppressed outage remains pending for the next scheduled check.
                    saidloss = Notify.onenot.lossalarm(wastime);
                     if(saidloss && SuperGattCallback.doWearInt)  {
                        WearInt.missingalarm(nu /*SIC, that what xDrip is doing*/);
                        }
                    }
                 else {
                    Notify.onenot.oldnotification(wastime);
                    if(doLog) {Log.i(LOG_ID, "handlealarm saidloss");};;
                    }
               }
            }
        LossOfSensorAlarm.setalarm(Applic.app, nexttime);
        if (shouldwake) {
            MessageSender.sendwakestream();
            Natives.wakestreamsender();
            }
        GlucoseWidget.oldvalue(wastime);
    }



}
