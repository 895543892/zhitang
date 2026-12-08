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
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.splashscreen.SplashScreen;
import androidx.wear.widget.CurvedTextView;
import androidx.wear.widget.WearableLinearLayoutManager;
import androidx.wear.widget.WearableRecyclerView;

import static com.zkcarl.zhitang.util.getbutton;
import static com.zkcarl.zhitang.util.getcheckbox;
import static com.zkcarl.zhitang.util.getlabel;

import static com.zkcarl.zhitang.Applic.isWearable;

import android.view.LayoutInflater;
import android.view.ViewGroup;
public class Specific {
final static private String LOG_ID="Specific";

// Called from Applic.onCreate(), before any path that can evaluate a reading;
// see the mobile Specific for why start() is too late after a reboot.
static void registerBridges() {
    TrendAccess.register(com.zkcarl.zhitang.logic.TrendEngineVelocityProvider.INSTANCE);
    NoiseAccess.register(com.zkcarl.zhitang.logic.TrendEngineNoiseProvider.INSTANCE);
    com.zkcarl.zhitang.ui.ComposeHostAccess.register(com.zkcarl.zhitang.ui.WearComposeHost.INSTANCE);
    CalibrationAccess.register(SyncedWearCalibrationProvider.INSTANCE);
    com.zkcarl.zhitang.ui.AlarmActivityAccess.register(com.zkcarl.zhitang.ui.WearAlarmActivityHost.INSTANCE);
    // start() calls this again; build each instance once.
    if (!ComplicationConfigAccess.isRegistered())
        ComplicationConfigAccess.register(new com.zkcarl.zhitang.glucosecomplication.WearColorConfig());
    GlucoseValueRefreshAccess.register(com.zkcarl.zhitang.glucosecomplication.WearGlucoseValueRefresh.INSTANCE);
    OngoingNotificationAccess.register(WearOngoingActivity.INSTANCE);
    if (!FloatingConfigScreenAccess.isRegistered())
        FloatingConfigScreenAccess.register(new WearFloatingConfig());
    if (!SetColorsScreenAccess.isRegistered())
        SetColorsScreenAccess.register(new com.zkcarl.zhitang.settings.WearSetColors());
    GlucoseAlarmsAccess.register(new com.zkcarl.zhitang.GlucoseAlarmsAccess.Factory() {
        @Override
        public com.zkcarl.zhitang.GlucoseAlarmHandler create(android.app.Application application) {
            return new com.zkcarl.zhitang.WearGlucoseAlarms(application);
        }
    });

	VariantBootstrapAccess.register(new VariantBootstrapAccess.Factory() {
		@Override
		public VariantBootstrap create() {
			return new WearVariantBootstrap();
		}
	});
}
}
