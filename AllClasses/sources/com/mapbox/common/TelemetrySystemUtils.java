package com.mapbox.common;

import B3.AbstractC0083h;
import S0.r;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.telephony.TelephonyManager;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/* loaded from: classes.dex */
public class TelemetrySystemUtils {
    private static final String BACKGROUND = "Background";
    private static final String CODE_DIVISION_MULTIPLE_ACCESS = "CDMA";
    private static final String DATE_AND_TIME_PATTERN = "yyyy-MM-dd'T'HH:mm:ss.SSSZ";
    private static final int DEFAULT_BATTERY_LEVEL = -1;
    private static final String ENHANCED_DATA_GSM_EVOLUTION = "EDGE";
    private static final String ENHANCED_HIGH_RATE_PACKET_DATA = "EHRPD";
    private static final String EVOLUTION_DATA_OPTIMIZED_0 = "EVDO_0";
    private static final String EVOLUTION_DATA_OPTIMIZED_A = "EVDO_A";
    private static final String EVOLUTION_DATA_OPTIMIZED_B = "EVDO_B";
    private static final String FOREGROUND = "Foreground";
    private static final String GENERAL_PACKET_RADIO_SERVICE = "GPRS";
    private static final String HIGH_SPEED_DOWNLINK_PACKET_ACCESS = "HSDPA";
    private static final String HIGH_SPEED_PACKET_ACCESS = "HSPA";
    private static final String HIGH_SPEED_PACKET_ACCESS_PLUS = "HSPAP";
    private static final String HIGH_SPEED_UNLINK_PACKET_ACCESS = "HSUPA";
    private static final String INTEGRATED_DIGITAL_ENHANCED_NETWORK = "IDEN";
    private static final String LONG_TERM_EVOLUTION = "LTE";
    private static final String MAPBOX_SHARED_PREFERENCES = "MapboxSharedPreferences";
    private static final String MAPBOX_SHARED_PREFERENCE_KEY_VENDOR_ID = "mapboxVendorId";
    private static final Map<Integer, String> NETWORKS = null;
    private static final String NO_STATE = "";
    private static final int PERCENT_SCALE = 100;
    private static final String SINGLE_CARRIER_RTT = "1xRTT";
    private static final String TAG = "TelemetryUtils";
    private static final int UNAVAILABLE_BATTERY_LEVEL = -1;
    private static final String UNIVERSAL_MOBILE_TELCO_SERVICE = "UMTS";
    private static final String UNKNOWN = "Unknown";
    private static final SimpleDateFormat dateFormat = null;

    static {
        dateFormat = new SimpleDateFormat(DATE_AND_TIME_PATTERN, Locale.US);
        NETWORKS = new AnonymousClass1();
    }

    public TelemetrySystemUtils() {
    }

    public static String generateCreateDateFormatted(Date r12) {
        return dateFormat.format(r12);
    }

    public static boolean isPluggedIn(Context r32) {
        Intent r33 = registerBatteryUpdates(r32);
        if (r33 != null) goto L5;
        return false;
    L5:
        int r34 = r33.getIntExtra("plugged", -1);
        if (r34 != 2) goto L8;
        boolean r12 = true;
    L9:
        if (r34 != 1) goto L11;
        boolean r35 = true;
    L12:
        if (r12 == true) goto L15;
        if (r35 == true) goto L15;
        return false;
    L15:
        return true;
    L11:
        r35 = false;
        goto L12
    L8:
        r12 = false;
        goto L9
    }

    public static int obtainBatteryLevel(Context r32) {
        Intent r33 = registerBatteryUpdates(r32);
        if (r33 != null) goto L5;
        return -1;
    L5:
        int r12 = r33.getIntExtra("level", -1);
        int r34 = r33.getIntExtra("scale", -1);
        if (r12 < 0) goto L11;
        if (r34 <= 0) goto L11;
        return Math.round((r12 / r34) * 100.0f);
    L11:
        return -1;
    }

    public static String obtainCellularNetworkType(Context r22) {
        TelephonyManager r23 = (TelephonyManager) r22.getSystemService("phone");
        if (Build.VERSION.SDK_INT >= 29) goto L14;
        int r24 = r23.getNetworkType();
    L9:
        Map<Integer, String> r02 = NETWORKS;
        if (r02.containsKey(Integer.valueOf(r24)) == true) goto L16;
        return UNKNOWN;
    L16:
        return r02.get(Integer.valueOf(r24));
    L14:
        r24 = AbstractC0083h.c(r23);     // Catch: SecurityException -> L6
    L6:
        e = move-exception;
        Log.debug(e.toString(), TAG);
        r24 = 0;
        goto L9
    }

    public static String obtainCurrentDate() {
        return dateFormat.format(new Date());
    }

    public static String obtainUniversalUniqueIdentifier() {
        return UUID.randomUUID().toString();
    }

    private static Intent registerBatteryUpdates(Context r32) {
        return r32.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
    L5:
        e = move-exception;
        Log.error(r.q(e.toString(), ": Failed receiver registration for ACTION_BATTERY_CHANGED"), TAG);
        return null;
    }
}
