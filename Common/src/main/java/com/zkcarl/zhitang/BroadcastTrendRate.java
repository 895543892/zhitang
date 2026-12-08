/*      This file is part of Zhitang (知糖), a proprietary Android CGM application.   */
/*      Copyright (c) zkcarl. All rights reserved.                                   */
/*                                                                                   */
package com.zkcarl.zhitang;

/**
 * Opt-in replacement of the exchange rate: the outgoing rate normally
 * carries the sensor's own estimate, which lags fast moves badly — a
 * receiver rotating its arrow by it ends up contradicting this app's arrow
 * and its own delta readout. With the toggle enabled, every exchange output
 * (glucodata broadcast, xDrip-style, watch, Gadgetbridge, API)
 * carries a computed trend over the outgoing primary series instead.
 */
public final class BroadcastTrendRate {
    public static final String PREF_KEY = "broadcast_computed_trend";
    private static final String PREFS_NAME = "com.zkcarl.zhitang_preferences";

    private BroadcastTrendRate() {
    }

    public static boolean enabled() {
        try {
            return Applic.app
                    .getSharedPreferences(PREFS_NAME, android.content.Context.MODE_PRIVATE)
                    .getBoolean(PREF_KEY, false);
        } catch (Throwable th) {
            return false;
        }
    }

    /**
     * The trend over the cadence-scaled window for this reading, in
     * mg/dL per minute; falls back to the given native rate when history is
     * too thin to say anything.
     */
    public static float computed(java.util.List<GlucosePoint> points, boolean isMmol, float nativeRate) {
        try {
            // current is deliberately not handed to resolveArrowRate: when the history is too thin
            // to say anything this must fall back to the caller's native rate, as documented above,
            // rather than to the display snapshot's own rate.
            final float computed = DisplayTrendSource.resolveArrowRate(points, null, 0, isMmol, Float.NaN);
            return Float.isFinite(computed) ? computed : nativeRate;
        } catch (Throwable th) {
            if (Log.doLog)
                Log.i("BroadcastTrendRate", "computed failed: " + th);
            return nativeRate;
        }
    }
}
