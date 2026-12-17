/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

import static com.zkcarl.zhitang.Log.doLog;
import static com.zkcarl.zhitang.Notify.glucosetimeout;
import static com.zkcarl.zhitang.Notify.penmutable;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.widget.RemoteViews;

public class GlucoseWidget extends AppWidgetProvider {
    private static final String ACTION_GLUCOSE_UPDATE = "com.zkcarl.zhitang.action.GLUCOSE_UPDATE";
    private static final Object widgetLock = new Object();
    private static final WidgetUpdateThrottle updateThrottle = new WidgetUpdateThrottle(1500L);
    private static final WidgetWorkDispatcher worker = new WidgetWorkDispatcher();
    private static final Handler mainHandler = new Handler(Looper.getMainLooper());
    static RemoteGlucose remote = null;
    static int width=0;

private static void setWidth(int widthdip) {
    synchronized (widgetLock) {
        var density = GlucoseCurve.getDensity();
        if (density <= 0.0f) {
            density = 1.0f;
        }
        var widthpx = widthdip * density;
        var fontsize = widthpx * (Applic.unit == 1 ? 0.35f : 0.4f);
        // 1x4 is extra room for value + arrow + time as a group, not a
        // larger digit that then has to sit on the far left.
        var maxFontPx = 44f * density;
        if (fontsize > maxFontPx) {
            fontsize = maxFontPx;
        }
        remote = new RemoteGlucose(fontsize, widthpx, Applic.unit == 1 ? 0.30f : 0.32f, 2, true);
        width = widthdip;
    }
}
@Override
public void onAppWidgetOptionsChanged(Context context, AppWidgetManager appWidgetManager, int appWidgetId, Bundle widgetInfo) {
   worker.execute(() -> {
      var widthdip=widgetInfo.getInt(AppWidgetManager.OPTION_APPWIDGET_MIN_WIDTH);
      {if(doLog) {Log.i(LOG_ID,"onAppWidgetOptionsChanged widthdip="+widthdip);};};
      used=true;
      if(widthdip!=0&&widthdip!=width) {
          setWidth(widthdip);
          updateAppWidget(context, appWidgetManager, appWidgetId, loadFrame());
          }
   });
   } 

@Override
public void onReceive(Context context, Intent intent) {
   final PendingResult pending = goAsync();
   worker.execute(() -> {
      try {
         if (intent != null && ACTION_GLUCOSE_UPDATE.equals(intent.getAction())) {
            update(intent.getBooleanExtra(GlucoseUpdateBroadcaster.EXTRA_REDRAW_NOW, false));
         } else {
            super.onReceive(context, intent);
         }
      } catch (Throwable error) {
         Log.stack(LOG_ID, "onReceive", error);
      }
   }, () -> { if (pending != null) pending.finish(); });
}

static private RemoteViews remoteMessage(String message) {
    RemoteViews remoteViews = new RemoteViews(Applic.app.getPackageName(), R.layout.text);
    remoteViews.setTextColor(R.id.content, getLegacyWidgetForegroundColor());
    remoteViews.setTextViewText(R.id.content, message);
    return remoteViews;
    }
static private int getLegacyWidgetForegroundColor() {
    synchronized (widgetLock) {
        return remote != null ? remote.getBaseForegroundColor() : Color.BLACK;
    }
}
static private long oldage=glucosetimeout;
static private void showviews(RemoteViews views,int rId,AppWidgetManager appWidgetManager, int appWidgetId) {
    Intent intent = new Intent(Applic.app, MainActivity.class);
    PendingIntent pendingIntent = PendingIntent.getActivity(Applic.app, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT|penmutable);
    try {
        views.setOnClickPendingIntent(rId, pendingIntent);
        final int widgetId = appWidgetId;
        final RemoteViews shown = views;
        final Runnable push = () -> {
            try {
                appWidgetManager.updateAppWidget(widgetId, shown);
            } catch (Throwable th) {
                Log.stack(LOG_ID, "updateAppWidget(" + widgetId + ")", th);
            }
        };
        if (Looper.myLooper() == Looper.getMainLooper())
            push.run();
        else
            mainHandler.post(push);
    } catch (Throwable th) {
        Log.stack(LOG_ID, "showviews(" + appWidgetId + ")", th);
    }
   }
static private void updateAppWidget(Context context, AppWidgetManager appWidgetManager, int appWidgetId, WidgetDisplaySource.Frame frame) {
   try {
   var widgetInfo=appWidgetManager.getAppWidgetOptions(appWidgetId);
   for(var key : widgetInfo.keySet()) {
        {if(doLog) {Log.d(LOG_ID, key + " = " + widgetInfo.get(key));};};
        }
   var widthdip=widgetInfo.getInt(AppWidgetManager.OPTION_APPWIDGET_MIN_WIDTH);
   if(widthdip==0) {
      if(remote==null)
         widthdip=250;
      else
         widthdip=width;
      } if(widthdip!=width) {
      setWidth(widthdip);
      }
   RemoteViews  views;
   int id= R.id.widget_root;
   synchronized (widgetLock) {
      if (remote == null) {
         setWidth(widthdip == 0 ? 250 : widthdip);
      }
	      final var current = frame.getSnapshot();
      if (current != null) {
         final var now = System.currentTimeMillis();
         final var time = current.getTimeMillis();
         if ((now - time) > oldage) {
            final String tformat = java.text.DateFormat.getTimeInstance(java.text.DateFormat.SHORT).format(new java.util.Date(time));
            String message = "\n  " + context.getString(R.string.nonewvalue) + tformat;
            views = remoteMessage(message);
            id = R.id.content;
         } else {
            GlucoseUpdateBroadcaster.armFreshnessDeadline(time);
            views = remote.widgetRemote(current, frame.getDeltaText());
         }
      } else {
         views = remoteMessage("\n  " + context.getString(R.string.novalue));
         id = R.id.content;
      }
   }

   showviews(views,id,  appWidgetManager, appWidgetId);
   } catch (Throwable th) {
      Log.stack(LOG_ID, "updateAppWidget(" + appWidgetId + ")", th);
   }
    }

static private WidgetDisplaySource.Frame loadFrame() {
   final var prefs = Applic.app.getSharedPreferences("com.zkcarl.zhitang_preferences", Context.MODE_PRIVATE);
   // Kick a coherent UI snapshot rebuild; merge its rate onto the frame so the
   // legacy widget glyph matches the hero / floating overlay / Glance widget.
   com.zkcarl.zhitang.data.GlucoseUiSnapshotStore.refresh();
   final var frame = WidgetDisplaySource.resolveWidgetFrame(glucosetimeout,
         prefs.getBoolean(DisplayDeltaSource.WIDGET_ENABLED, false),
         prefs.getInt(DisplayDeltaSource.INTERVAL, GlucoseDelta.DEFAULT_INTERVAL_MINUTES));
   final var uiCurrent = com.zkcarl.zhitang.data.GlucoseUiSnapshotStore.current().getCurrent();
   final var merged = WidgetDisplaySource.mergeUiSnapshotRate(frame.getSnapshot(), uiCurrent);
   if (merged == frame.getSnapshot()) {
      return frame;
   }
   return new WidgetDisplaySource.Frame(merged, frame.getDeltaText());
}

static private void updateall(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
   if(appWidgetIds==null|| appWidgetIds.length == 0) {
      {if(doLog) {Log.i(LOG_ID,"updateall zero");};};
      return;
      }
   used=true;
        final var frame = loadFrame();
        for (int appWidgetId : appWidgetIds) {
            updateAppWidget(context, appWidgetManager, appWidgetId, frame);
        }
   }

static volatile boolean used=true;
final    private static String LOG_ID="GlucoseWidget";
    @Override
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        {if(doLog) {Log.i(LOG_ID,"onUpdate");};};
       updateall(context, appWidgetManager,  appWidgetIds);
    }

    @Override
    public void onEnabled(Context context) {
   used=true;
        // Enter relevant functionality for when the first widget is created
    }

    @Override
    public void onDisabled(Context context) {
        // Enter relevant functionality for when the last widget is disabled
   used=false;
    }
public static void oldvalue(long time) {
   worker.execute(() -> showOldValue(time));
}
private static void showOldValue(long time) {
   final var cl= GlucoseWidget.class;
   final var manage= AppWidgetManager.getInstance(Applic.app);
   int ids[] = manage.getAppWidgetIds(new ComponentName(Applic.app, cl));
   if(ids.length>0) {
      {if(doLog) {Log.i(LOG_ID,"oldvalue widgets");};};
      final String tformat= java.text.DateFormat.getTimeInstance(java.text.DateFormat.SHORT).format(new java.util.Date(time));
      String message = Applic.getContext().getString(R.string.nonewvalue) + tformat;
      var views=remoteMessage(message);
      for(var id:ids) {
         showviews(views,R.id.content,manage,id);
         }
      }
   else {
      {if(doLog) {Log.i(LOG_ID,"oldvalue no widgets");};};
      }

   }
 public static void update() {
    update(false);
    }
 public static void update(boolean force) {
    worker.execute(() -> applyUpdate(force));
    }
 private static void applyUpdate(boolean force) {
    if (Applic.isWearable) {
      // The watch has no home-screen widget. This class is compiled into both
      // apps so main/ can call it; there is nothing to update here.
      return;
    }
    try {
      used=true;
      if (!updateThrottle.tryAcquire(SystemClock.elapsedRealtime(), force)) {
         return;
      }
      final var cl= GlucoseWidget.class;
      final var manage= AppWidgetManager.getInstance(Applic.app);
      int ids[] = manage.getAppWidgetIds(new ComponentName(Applic.app, cl));
      if(ids.length>0) {
         updateall(Applic.app, manage, ids);
         }
      else
         used=false;
    } catch (Throwable th) {
      Log.stack(LOG_ID, "update()", th);
    }
    }
}
