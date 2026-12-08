/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

import static android.graphics.Color.YELLOW;
import static android.view.View.GONE;
import static android.view.View.VISIBLE;
import static android.view.ViewGroup.LayoutParams.MATCH_PARENT;
import static android.view.ViewGroup.LayoutParams.WRAP_CONTENT;
import static com.zkcarl.zhitang.Applic.backgroundcolor;
import static com.zkcarl.zhitang.Applic.isWearable;
import static com.zkcarl.zhitang.BluetoothGlucoseMeter.startAdapterScanner;
import static com.zkcarl.zhitang.Natives.GlucoseMeterHasIndex;
import static com.zkcarl.zhitang.Natives.getCalibrator;
import static com.zkcarl.zhitang.Natives.getInvertColors;
import static com.zkcarl.zhitang.NumberView.smallScreen;
import static com.zkcarl.zhitang.settings.Settings.removeContentView;
import static com.zkcarl.zhitang.util.getbutton;
import static com.zkcarl.zhitang.util.getlabel;

import static com.zkcarl.zhitang.Log.doLog;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.text.DateFormat;
import java.util.Date;
import java.util.Locale;

import com.zkcarl.zhitang.Layout;
import com.zkcarl.zhitang.MainActivity;
import com.zkcarl.zhitang.Natives;
import com.zkcarl.zhitang.util;

import static android.graphics.Color.RED;
import static android.widget.LinearLayout.VERTICAL;

public class DeviceList {
  static private final String LOG_ID ="DeviceList";

   static  class DeviceListViewHolder extends RecyclerView.ViewHolder {
       public DeviceListViewHolder(TextView view,View parent) {
         super(view);
         view.setOnClickListener(v -> {
             int pos=getAbsoluteAdapterPosition();
             final var scan=BluetoothGlucoseMeter.scanner;
             if(scan!=null) {
                 if(pos<scan.deviceNames.size()) {
                     String deviceName=scan.deviceNames.get(pos);
                     var device=scan.devices.get(pos);
                     int meterIndex=Natives.GlucoseMeterGetIndex(deviceName);
                     if(doLog)
                         Log.i(LOG_ID,deviceName+" getId()="+view.getId()+" pos="+pos+" meterIndex="+meterIndex);
                     if(meterIndex>=0) {
                        MeterConfig.config((MainActivity)view.getContext(),meterIndex,parent,device);
                        }
                     else {
                        Applic.Toaster("Adding meter "+deviceName+" failed");
                        }
                     }
                  else {
                    Log.e(LOG_ID,"pos "+pos+" >=deviceNames "+ scan.deviceNames.size());
                    }
                 }
              else {
                    Log.e(LOG_ID,"scanner==null");
                }
             });
        }
   }


static  class DeviceListViewAdapter extends RecyclerView.Adapter<DeviceListViewHolder> {
View parent;
String newname;
            DeviceListViewAdapter(View parent) { 
              this.parent=parent;
              this.newname=parent.getContext().getString(R.string.newname);
            }

       @NonNull
      @Override
       public DeviceListViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
           Button view=new Button((MainActivity)parent.getContext());
           return new DeviceListViewHolder((TextView)view,this.parent);
       }


      @Override
      public void onBindViewHolder(final DeviceListViewHolder holder, int pos) {
             TextView text=(TextView)holder.itemView;
             text.setId(pos);
             var scan=BluetoothGlucoseMeter.scanner;
             var device=scan.devices.get(pos);
             var name=scan.deviceNames.get(pos);
             int index=GlucoseMeterHasIndex(name);
             String nameaddress=name+"\n"+device.getAddress();
             if(index<0) {
                 SpannableString str = new SpannableString(nameaddress+"\t"+newname);
                 int spanlength=str.length();
                 int newlen=newname.length();
                 str.setSpan(new ForegroundColorSpan(Color.YELLOW), spanlength-newlen,spanlength, 0);
                 text.setText(str);
                 }
            else
                 text.setText(nameaddress);
          }
           @Override
       public int getItemCount() {
            final MeterScanner scanner=BluetoothGlucoseMeter.scanner;
            if(scanner==null)
                return 0;
            return scanner.devices.size();
           }

   }
static public void show(MainActivity act, MeterList.MeterListViewAdapter meteradapt) {
      RecyclerView recycle = new RecyclerView(act);
      recycle.setHasFixedSize(true);
      recycle.setLayoutParams(new ViewGroup.LayoutParams(   ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
      var lin=new GridLayoutManager(act,smallScreen?2:3);
      recycle.setLayoutManager(lin);
      var close=getbutton(act,R.string.closename);
      close.setOnClickListener( v -> { 
            MainActivity.doonback();
            });
       var help=getbutton(act,R.string.helpname);
        View[] firstrow=new View[]{help,close};
      Layout layout=new Layout(act,(x,w,h)->{
             return new int[] {w,h};
               },firstrow,new View[]{recycle}); 
      var deviceadapt = new DeviceListViewAdapter(layout);
      recycle.setAdapter(deviceadapt);
      startAdapterScanner(deviceadapt );
        help.setOnClickListener(v-> com.zkcarl.zhitang.help.help(R.string.DeviceList,act));
       layout.setBackgroundColor(backgroundcolor);
        float density=GlucoseCurve.metrics.density;
    layout.setPadding((int)(density*5.0)+MainActivity.systembarLeft,MainActivity.systembarTop,MainActivity.systembarRight+(int)(density*8.0),MainActivity.systembarBottom);

     act.addContentView(layout, new ViewGroup.LayoutParams(MATCH_PARENT, MATCH_PARENT));
      MainActivity.setonback(()-> {
            BluetoothGlucoseMeter.stopScanner();
           removeContentView(layout);
            meteradapt.notifyDataSetChanged();
        });
      }

}
