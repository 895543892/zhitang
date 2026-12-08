/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

import static android.text.Html.TO_HTML_PARAGRAPH_LINES_CONSECUTIVE;
import static android.text.Html.fromHtml;
import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;
import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;
import static com.zkcarl.zhitang.Applic.backgroundcolor;
import static com.zkcarl.zhitang.settings.Settings.removeContentView;
import static com.zkcarl.zhitang.util.getbutton;
import static com.zkcarl.zhitang.util.getlabel;
import static com.zkcarl.zhitang.Log.doLog;
import static android.view.View.GONE;

import android.content.Context;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;

import android.annotation.SuppressLint;
import android.text.method.ScrollingMovementMethod;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;

import static com.zkcarl.zhitang.util.getbutton;
import static com.zkcarl.zhitang.util.getcheckbox;
import static com.zkcarl.zhitang.util.getlabel;

import static com.zkcarl.zhitang.Applic.isWearable;

import android.view.ViewGroup;

public class Switch {
private static final String LOG_ID="Switch";
static private void logmsec(String message,long start) {
    if(doLog) {
        long after= System.currentTimeMillis()-start;
        Log.i(LOG_ID,message+" "+after);
        }
    }
static void choice(MainActivity act) {
    var stream=getcheckbox(act, R.string.streamname,true);
    var amounts=getcheckbox(act, R.string.amountsname,true);
    var ok=getbutton(act,R.string.ok);
    var cancel=getbutton(act,R.string.cancel);
   
    long laststream=Natives.lastglucosetime();
    var streamtime=getlabel(act,act.getString(R.string.last)+util.timestring(laststream));
    long lastnums=Natives.getnumlasttime( );
    var numstime=getlabel(act,act.getString(R.string.last)+util.timestring(lastnums));
    Layout layout = new Layout(act, (l, w, h) -> {
        int[] ret={w,h};
        return ret;
        },new View[]{ok},new View[]{stream},new View[]{streamtime},new View[]{amounts},new View[]{numstime},new View[]{cancel});
        

   layout.setBackgroundColor(Applic.backgroundcolor);
   act.addContentView(layout, new ViewGroup.LayoutParams(MATCH_PARENT,MATCH_PARENT));
   act.setonback(() -> {
        removeContentView(layout);
        });
   cancel.setOnClickListener(v -> {
        MainActivity.doonback();
        });
   ok.setOnClickListener(v -> {
           MainActivity.doonback();
           boolean takestream=stream.isChecked();
           boolean takeamounts=amounts.isChecked();
           if(takestream||takeamounts) {
               MainActivity.doonback();
               MessageSender.Companion.watchBluetooth(act,takestream,takeamounts);
               if(takestream)
                   act.setbluetoothmain( true); //takes long
               act.requestRender();
               }
        });
    }
static void wearnosensors(MainActivity act) {
    BluetoothManager mBluetoothManager = (BluetoothManager) act.getSystemService(Context.BLUETOOTH_SERVICE);
    BluetoothAdapter mBluetoothAdapter=null;
    if(mBluetoothManager  == null) {
            var mess="mBluetoothManager)==null";
            Log.e(LOG_ID,mess);
            bluediag.showsensormessage(mess,act);
       }
    else {
        mBluetoothAdapter = mBluetoothManager.getAdapter();
        if(mBluetoothAdapter ==null) {
            var mess="mBluetoothManager.getAdapter()==null";
            Log.e(LOG_ID,mess);

            bluediag.showsensormessage(mess,act);
            return;
        }
    }
 var blueenabled=mBluetoothAdapter.isEnabled();
 var bluestate= getlabel(act,blueenabled?act.getString(R.string.bluetoothenabled): act.getString(R.string.bluetoothdisabled));
 final boolean wasused= Natives.getusebluetooth();
 var usebluetooth=getcheckbox(act, R.string.use_bluetooth,wasused);
    usebluetooth.setOnCheckedChangeListener(
         (buttonView,  isChecked) -> {
             {if(doLog) {Log.i(LOG_ID,"usebluetooth "+isChecked);};};
             if(isChecked!=wasused) {
                 act.doonback();
                 act.setbluetoothmain( isChecked);
                 act.requestRender();
                 bluediag.start(act);
             }
         });
    var switcher=getbutton(act,R.string.switchtowatch);
    var close=getbutton(act,R.string.closename);
   if(!VariantBootstrapAccess.useCloseButton())
      close.setVisibility(GONE);
   if(wasused||!blueenabled) {
       switcher.setVisibility(GONE);
       }
   else {
       switcher.setOnClickListener(v -> {
           choice(act);

        });
    }
  Layout layout = new Layout(act, (l, w, h) -> {
        int[] ret={w,h};
        return ret;
        },new View[]{switcher},new View[]{bluestate},new View[]{usebluetooth},new View[]{close});
    act.setonback(() -> {
            removeContentView(layout);
            });

    close.setOnClickListener(v -> {
         act.doonback();
         });

   layout.setBackgroundColor(Applic.backgroundcolor);
   act.addContentView(layout, new ViewGroup.LayoutParams(MATCH_PARENT,MATCH_PARENT));
   }
}
