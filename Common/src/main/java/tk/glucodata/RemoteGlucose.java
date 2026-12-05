/*      This file is part of Zhitang, an Android app to receive and display         */
/*      glucose values from Freestyle Libre 2 and 3 sensors.                         */
/*                                                                                   */
/*      Copyright (C) 2021 Jaap Korthals Altes <jaapkorthalsaltes@gmail.com>         */
/*                                                                                   */
/*      Zhitang is free software: you can redistribute it and/or modify             */
/*      it under the terms of the GNU General Public License as published            */
/*      by the Free Software Foundation, either version 3 of the License, or         */
/*      (at your option) any later version.                                          */
/*                                                                                   */
/*      Zhitang is distributed in the hope that it will be useful, but              */
/*      WITHOUT ANY WARRANTY; without even the implied warranty of                   */
/*      MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.                         */
/*      See the GNU General Public License for more details.                         */
/*                                                                                   */
/*      You should have received a copy of the GNU General Public License            */
/*      along with Zhitang. If not, see <https://www.gnu.org/licenses/>.            */
/*                                                                                   */
/*      Thu Oct 05 15:29:10 CEST 2023                                                 */

package tk.glucodata;

import static android.graphics.Color.BLACK;
import static android.graphics.Color.WHITE;
import static java.lang.Float.isNaN;
import static java.lang.String.format;

import static tk.glucodata.CommonCanvas.drawarrow;
import static tk.glucodata.Log.doLog;
import static tk.glucodata.Natives.getisalarm;
import static tk.glucodata.Notify.penmutable;
import static tk.glucodata.Notify.stopalarmrequest;
import static tk.glucodata.Notify.unitlabel;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.RemoteViews;

import static tk.glucodata.NumberView.minhourstr;
import static tk.glucodata.R.id.arrowandvalue;

import java.text.DateFormat;
import java.util.Date;

class RemoteGlucose {
   final private static String LOG_ID = "RemoteGlucose";
   final private Bitmap glucoseBitmap;
   final private Canvas canvas;
   final private Paint glucosePaint;
   final private int baseForegroundColor;
   final private float density;
   final private float glucosesize;
   final private int notglucosex;
   final private int timeHeight;
   final private int timesize;

   RemoteGlucose(float gl, float notwidth, float xper, int whiteonblack, boolean givetime) {

      glucosesize = gl;
      glucosePaint = new Paint();
      glucosePaint.setAntiAlias(true);
      glucosePaint.setTextAlign(Paint.Align.LEFT);
      float notheight = glucosesize * 0.8f;
      notglucosex = (int) (notwidth * xper);
      density = notheight / 54.0f;

      if (givetime) {
         Rect bounds = new Rect();
         timesize = (int) (glucosesize * .2f);
         glucosePaint.setTextSize(timesize);
         glucosePaint.getTextBounds("8.9", 0, 3, bounds);
         timeHeight = (int) (bounds.height() * 1.2f);
         notheight += timeHeight;
      } else {
         timeHeight = timesize = 0;
      }
      glucosePaint.setTextSize(glucosesize);
      if (notwidth <= 0.0f)
         notwidth = 1.0f;
      if (notheight <= 0.0f)
         notheight = 1.0f;
      glucoseBitmap = Bitmap.createBitmap((int) notwidth, (int) notheight, Bitmap.Config.ARGB_8888);
      canvas = new Canvas(glucoseBitmap);

      {
         if (doLog) {
            Log.i(LOG_ID,
                  "timesize=" + timesize + " timeHeight=" + timeHeight + " glucosesize=" + glucosesize + " notwidth="
                        + notwidth + " notheight=" + notheight + "color=" + format("%x", glucosePaint.getColor()));
         }
         ;
      }
      ;
      switch (whiteonblack) {
         case 1:
            glucosePaint.setColor(WHITE);
            break;
         case 2:
            glucosePaint.setColor(BLACK);
            break;
         default: {
            var style = (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP)
                  ? android.R.style.TextAppearance_Material_Notification_Title
                  : android.R.style.TextAppearance_StatusBar_EventContent;
            int[] attrs = { android.R.attr.textColor };
            try {
               @SuppressLint("ResourceType")
               TypedArray ta = Applic.app.obtainStyledAttributes(style, attrs);
               if (ta != null) {
                  int col = ta.getColor(0, Color.TRANSPARENT);
                  glucosePaint.setColor(col);
                  Notify.foregroundcolor = col;
                  ta.recycle();
               }
            } catch (Throwable e) {
               Log.stack(LOG_ID, "obtainStyledAttributes", e);
            }
         }
      }
      ;
      baseForegroundColor = glucosePaint.getColor();
   }

   static final String stopalarmAction = "StopAlarm";

   int getBaseForegroundColor() {
      return baseForegroundColor;
   }

   private void applyWidgetTypeface(Paint paint) {
      try {
         var prefs = Applic.app.getSharedPreferences("tk.glucodata_preferences", Context.MODE_PRIVATE);
         boolean useSystemFont = prefs.getInt("notification_font_family", 0) == 1;
         int fontWeight = prefs.getInt("notification_font_weight", 500);

         if (useSystemFont) {
            String familyName = fontWeight >= 500 ? "google-sans-medium" : "google-sans";
            android.graphics.Typeface tf = android.graphics.Typeface.create(familyName, android.graphics.Typeface.NORMAL);
            if (android.os.Build.VERSION.SDK_INT >= 28) {
               tf = android.graphics.Typeface.create(tf, fontWeight, false);
            }
            paint.setTypeface(tf);
         } else {
            android.graphics.Typeface tf = androidx.core.content.res.ResourcesCompat.getFont(Applic.app,
                  R.font.inter_var);
            paint.setTypeface(tf);
            if (android.os.Build.VERSION.SDK_INT >= 26) {
               paint.setFontVariationSettings("'wght' " + fontWeight + ", 'wdth' 100");
            }
         }
      } catch (Throwable t) {
      }
   }

   private static int widgetValueColor(CurrentDisplaySource.Snapshot snapshot, int fallback) {
      if (snapshot == null) return fallback;
      boolean night = false;
      try {
         night = (Applic.app.getResources().getConfiguration().uiMode
               & android.content.res.Configuration.UI_MODE_NIGHT_MASK)
               == android.content.res.Configuration.UI_MODE_NIGHT_YES;
      } catch (Throwable ignored) {
      }
      return GlucoseValueTone.valueColorArgb(
            snapshot.getPrimaryValue(),
            night,
            snapshot.isMmol(),
            Natives.targetlow(),
            Natives.targethigh(),
            Natives.alarmverylow(),
            Natives.alarmveryhigh(),
            fallback);
   }

   final RemoteViews widgetRemote(CurrentDisplaySource.Snapshot snapshot, String deltaText) {
      RemoteViews remoteViews = new RemoteViews(Applic.app.getPackageName(), R.layout.glucose_home_widget);
      if (snapshot == null) {
         return remoteViews;
      }

      final boolean isMmol = snapshot.isMmol();
      final int glucoseColor = widgetValueColor(snapshot, baseForegroundColor);
      final int metaColor = Color.argb(0x99, Color.red(baseForegroundColor), Color.green(baseForegroundColor),
            Color.blue(baseForegroundColor));
      final float useglsize = glucosesize;
      float rate = snapshot.getRate();
      String valueStr = snapshot.getPrimaryStr();
      String timestr = Applic.systemtimeformat()
            ? DateFormat.getTimeInstance(DateFormat.SHORT).format(new Date(snapshot.getTimeMillis()))
            : minhourstr(snapshot.getTimeMillis());
      final String deltaLabel = deltaText.isEmpty() ? "" : "Δ " + deltaText;

      remoteViews.setTextViewText(R.id.widget_value, valueStr);
      remoteViews.setTextColor(R.id.widget_value, glucoseColor);
      remoteViews.setTextViewTextSize(R.id.widget_value, android.util.TypedValue.COMPLEX_UNIT_PX, useglsize);
      remoteViews.setTextViewText(R.id.widget_time, timestr);
      remoteViews.setTextColor(R.id.widget_time, metaColor);
      if (deltaLabel.isEmpty()) {
         remoteViews.setViewVisibility(R.id.widget_delta, View.GONE);
      } else {
         remoteViews.setViewVisibility(R.id.widget_delta, View.VISIBLE);
         remoteViews.setTextViewText(R.id.widget_delta, deltaLabel);
         remoteViews.setTextColor(R.id.widget_delta, metaColor);
      }

      Bitmap arrowBitmap = null;
      if (!isNaN(rate)) {
         try {
            float displayDensity = Applic.app.getResources().getDisplayMetrics().density;
            float arrowScale = Math.max(0.95f, Math.min(2.2f, useglsize / (28f * displayDensity)));
            // rate is mg/dL/min (TrendEngine / DisplayTrendSource), same as notification.
            arrowBitmap = NotificationChartDrawer.drawArrow(Applic.app, rate, isMmol, glucoseColor, arrowScale);
         } catch (Throwable t) {
            arrowBitmap = null;
         }
      }
      if (arrowBitmap != null) {
         remoteViews.setViewVisibility(R.id.widget_arrow, View.VISIBLE);
         // Some OEM launchers keep a stale ImageView bitmap unless cleared first.
         remoteViews.setImageViewBitmap(R.id.widget_arrow, null);
         remoteViews.setImageViewBitmap(R.id.widget_arrow, arrowBitmap);
      } else {
         remoteViews.setViewVisibility(R.id.widget_arrow, View.GONE);
      }
      remoteViews.setContentDescription(R.id.widget_root, valueStr + " " + timestr);
      return remoteViews;
   }

   final RemoteViews arrowremote(int kind, notGlucose glucose, final boolean alarm) {
      RemoteViews remoteViews = new RemoteViews(Applic.app.getPackageName(),
            alarm ? R.layout.alarm : R.layout.arrowandvalue);
      if (alarm) {
         Intent closeintent = new Intent(Applic.app, NumAlarm.class);
         closeintent.setAction(stopalarmAction);
         PendingIntent closepending = PendingIntent.getBroadcast(Applic.app, stopalarmrequest, closeintent,
               PendingIntent.FLAG_UPDATE_CURRENT | penmutable);
         remoteViews.setOnClickPendingIntent(R.id.stopalarm, closepending);
      }
      if (glucose == null || glucose.value == null) {
         return remoteViews;
      }
      var gety = (canvas.getHeight() - timeHeight) * 0.98f;
      var getx = notglucosex;
      var rate = glucose.rate;
      canvas.drawColor(Color.TRANSPARENT, PorterDuff.Mode.CLEAR);
      final var useglsize = glucosesize;
      final var usedensity = density;
      glucosePaint.setTextSize(useglsize);

      // Set Font
      try {
         android.graphics.Typeface tf = androidx.core.content.res.ResourcesCompat.getFont(Applic.app,
               R.font.ibm_plex_sans_var);
         glucosePaint.setTypeface(tf);
      } catch (Throwable t) {
      }

      if (isNaN(rate)) {
         getx *= 0.82f;
      } else {
         float weightrate = 0.0f, arrowy;
         weightrate = (rate > 1.6 ? -1.0f : (rate < -1.6 ? 1.0f : (rate / -1.6f)));
         arrowy = gety - useglsize * .4f + weightrate * useglsize * .4f;
         {
            if (doLog) {
               Log.i(LOG_ID, "weightrate=" + weightrate + " arrowy=" + arrowy);
            }
            ;
         }
         ;
         drawarrow(canvas, glucosePaint, usedensity, rate, getx * .85f, arrowy);
      }

      canvas.drawText(glucose.value, getx, gety, glucosePaint);
      final boolean glucosealarm = kind < 2 || kind > 4;
      if (kind < 50) {
         float valwidth = glucosePaint.measureText(glucose.value, 0, glucose.value.length());
         if (!glucosealarm) {
            glucosePaint.setTextSize(useglsize * .4f);
            canvas.drawText(unitlabel, getx + valwidth + useglsize * .2f, gety - useglsize * .25f, glucosePaint);
         } else {
            glucosePaint.setTextSize(useglsize * .65f);
            canvas.drawText(" " + Notify.alarmtext(kind), getx + valwidth + useglsize * .2f, gety - useglsize * .15f,
                  glucosePaint);
         }
      } else {
         // var timestr= DateFormat.getTimeInstance(DateFormat.SHORT).format(new
         // Date(glucose.time));
         var timestr = minhourstr(glucose.time);
         glucosePaint.setTextSize(timesize);
         canvas.drawText(timestr, usedensity * 16, gety + timeHeight, glucosePaint);
         {
            if (doLog) {
               Log.i(LOG_ID, "time: " + timestr);
            }
            ;
         }
         ;
      }
      canvas.setBitmap(glucoseBitmap);
      remoteViews.setImageViewBitmap(arrowandvalue, glucoseBitmap);
      return remoteViews;
   }
}
