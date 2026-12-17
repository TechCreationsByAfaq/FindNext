package com.mapbox.maps.module.telemetry;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.google.gson.annotations.SerializedName;
import com.mapbox.common.TelemetrySystemUtils;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class PhoneState {
    public static final Companion Companion = null;
    private static final String NO_CARRIER = "EMPTY_CARRIER";
    private static final int NO_NETWORK = -1;

    @SerializedName("accessibilityFontScale")
    private float accessibilityFontScale;

    @SerializedName("batteryLevel")
    private int batteryLevel;

    @SerializedName("carrier")
    private String carrier;

    @SerializedName("cellularNetworkType")
    private String cellularNetworkType;

    @SerializedName("created")
    private String created;

    @SerializedName("pluggedIn")
    private boolean isPluggedIn;

    @SerializedName("wifi")
    private boolean isWifi;

    @SerializedName("orientation")
    private Orientation orientation;

    @SerializedName("resolution")
    private float resolution;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        private Companion() {
        }
    }

    public enum Orientation extends Enum<Orientation> {
        private static final /* synthetic */ Orientation[] $VALUES = null;
        public static final Companion Companion = null;
        public static final Orientation ORIENTATION_LANDSCAPE = null;
        public static final Orientation ORIENTATION_PORTRAIT = null;
        private final String orientation;

        public static final class Companion {
            public /* synthetic */ Companion(f r12) {
                this();
            }

            public final Orientation getOrientation(int r22) {
                if (1 != r22) goto L6;
                return Orientation.ORIENTATION_PORTRAIT;
            L6:
                return Orientation.ORIENTATION_LANDSCAPE;
            }

            private Companion() {
            }
        }

        private static final /* synthetic */ Orientation[] $values() {
            return new Orientation[]{ORIENTATION_PORTRAIT, ORIENTATION_LANDSCAPE};
        }

        static {
            ORIENTATION_PORTRAIT = new Orientation("ORIENTATION_PORTRAIT", 0, "Portrait");
            ORIENTATION_LANDSCAPE = new Orientation("ORIENTATION_LANDSCAPE", 1, "Landscape");
            $VALUES = $values();
            Companion = new Companion(null);
        }

        Orientation(String r12, int r22, String r32) {
            this.orientation = r32;
        }

        public static Orientation valueOf(String r12) {
            return (Orientation) Enum.valueOf(Orientation.class, r12);
        }

        public static Orientation[] values() {
            return (Orientation[]) $VALUES.clone();
        }

        public final String getOrientation() {
            return this.orientation;
        }
    }

    static {
        Companion = new Companion(null);
    }

    public PhoneState() {
        this.created = "2020-07-12";
        this.orientation = Orientation.ORIENTATION_PORTRAIT;
    }

    private final boolean isConnectedToWifi(Context r32) {
        Object r33 = r32.getApplicationContext().getSystemService("connectivity");     // Catch: Exception -> L11
        l.e(r33, "null cannot be cast to non-null type android.net.ConnectivityManager");     // Catch: Exception -> L11
        ConnectivityManager r34 = (ConnectivityManager) r33;     // Catch: Exception -> L11
        Network r12 = r34.getActiveNetwork();     // Catch: Exception -> L11
        if (r12 != null) goto L6;
        return false;
    L6:
        NetworkCapabilities r35 = r34.getNetworkCapabilities(r12);     // Catch: Exception -> L11
        if (r35 != null) goto L9;
        return false;
    L9:
        return r35.hasTransport(1);
    L11:
        return false;
    }

    private final String obtainCellularCarrier(Context r22) {
        Object r23 = r22.getSystemService("phone");
        l.e(r23, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        String r24 = ((TelephonyManager) r23).getNetworkOperatorName();
        if (TextUtils.isEmpty(r24) == false) goto L5;
        return NO_CARRIER;
    L5:
        l.f(r24, "carrierName");
        return r24;
    }

    private final float obtainDisplayDensity(Context r32) {
        DisplayMetrics r02 = new DisplayMetrics();
        Object r33 = r32.getSystemService("window");
        l.e(r33, "null cannot be cast to non-null type android.view.WindowManager");
        ((WindowManager) r33).getDefaultDisplay().getMetrics(r02);
        return r02.density;
    }

    public final float getAccessibilityFontScale() {
        return this.accessibilityFontScale;
    }

    public final int getBatteryLevel() {
        return this.batteryLevel;
    }

    public final String getCarrier() {
        return this.carrier;
    }

    public final String getCellularNetworkType() {
        return this.cellularNetworkType;
    }

    public final String getCreated() {
        return this.created;
    }

    public final Orientation getOrientation() {
        return this.orientation;
    }

    public final float getResolution() {
        return this.resolution;
    }

    public final boolean isPluggedIn() {
        return this.isPluggedIn;
    }

    public final boolean isWifi() {
        return this.isWifi;
    }

    public final void setAccessibilityFontScale(float r12) {
        this.accessibilityFontScale = r12;
    }

    public final void setBatteryLevel(int r12) {
        this.batteryLevel = r12;
    }

    public final void setCarrier(String r12) {
        this.carrier = r12;
    }

    public final void setCellularNetworkType(String r12) {
        this.cellularNetworkType = r12;
    }

    public final void setCreated(String r22) {
        l.g(r22, "<set-?>");
        this.created = r22;
    }

    public final void setOrientation(Orientation r22) {
        l.g(r22, "<set-?>");
        this.orientation = r22;
    }

    public final void setPluggedIn(boolean r12) {
        this.isPluggedIn = r12;
    }

    public final void setResolution(float r12) {
        this.resolution = r12;
    }

    public final void setWifi(boolean r12) {
        this.isWifi = r12;
    }

    public PhoneState(Context r32) {
        l.g(r32, "context");
        String r02 = TelemetrySystemUtils.obtainCurrentDate();
        l.f(r02, "obtainCurrentDate()");
        this.created = r02;
        this.batteryLevel = TelemetrySystemUtils.obtainBatteryLevel(r32);
        this.isPluggedIn = TelemetrySystemUtils.isPluggedIn(r32);
        this.cellularNetworkType = TelemetrySystemUtils.obtainCellularNetworkType(r32);
        this.orientation = Orientation.Companion.getOrientation(r32.getResources().getConfiguration().orientation);
        this.accessibilityFontScale = r32.getResources().getConfiguration().fontScale;
        this.carrier = obtainCellularCarrier(r32);
        this.resolution = obtainDisplayDensity(r32);
        this.isWifi = isConnectedToWifi(r32);
    }
}
