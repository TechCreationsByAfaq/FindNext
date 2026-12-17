package com.mapbox.maps.module.telemetry;

import A.AbstractC0028w;
import android.os.Build;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class MapLoadEvent extends MapBaseEvent {
    public static final Companion Companion = null;
    private static final String EVENT_NAME = "map.load";

    @SerializedName("accessibilityFontScale")
    private final float accessibilityFontScale;

    @SerializedName("batteryLevel")
    private final int batteryLevel;

    @SerializedName("carrier")
    private final String carrier;

    @SerializedName("cellularNetworkType")
    private final String cellularNetworkType;

    @SerializedName("pluggedIn")
    private final boolean isPluggedIn;

    @SerializedName("wifi")
    private final boolean isWifi;

    @SerializedName("model")
    private final String model;

    @SerializedName("operatingSystem")
    private final String operatingSystem;

    @SerializedName("orientation")
    private final String orientation;

    @SerializedName("resolution")
    private final float resolution;

    @SerializedName("sdkIdentifier")
    private final String sdkIdentifier;

    @SerializedName("sdkVersion")
    private final String sdkVersion;

    @SerializedName("userId")
    private final String userId;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
    }

    public MapLoadEvent(String r22, PhoneState r32) {
        l.g(r32, "phoneState");
        super(r32);
        this.userId = r22;
        this.operatingSystem = "Android - " + Build.VERSION.RELEASE;
        this.sdkIdentifier = com.mapbox.maps.base.BuildConfig.MAPBOX_SDK_IDENTIFIER;
        this.sdkVersion = com.mapbox.maps.base.BuildConfig.MAPBOX_SDK_VERSION;
        String r23 = Build.MODEL;
        l.f(r23, "MODEL");
        this.model = r23;
        this.carrier = r32.getCarrier();
        this.cellularNetworkType = r32.getCellularNetworkType();
        this.orientation = r32.getOrientation().getOrientation();
        this.resolution = r32.getResolution();
        this.accessibilityFontScale = r32.getAccessibilityFontScale();
        this.batteryLevel = r32.getBatteryLevel();
        this.isPluggedIn = r32.isPluggedIn();
        this.isWifi = r32.isWifi();
    }

    public boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if (r42 != null) goto L8;
        return false;
    L8:
        if (MapLoadEvent.class.equals(r42.getClass()) == false) goto L55;
        MapLoadEvent r43 = (MapLoadEvent) r42;
        if (l.c(getEvent(), r43.getEvent()) == true) goto L14;
        return false;
    L14:
        if (l.c(getCreated(), r43.getCreated()) == true) goto L17;
        return false;
    L17:
        if (Float.compare(r43.resolution, this.resolution) == 0) goto L20;
        return false;
    L20:
        if (Float.compare(r43.accessibilityFontScale, this.accessibilityFontScale) == 0) goto L23;
        return false;
    L23:
        if (this.batteryLevel == r43.batteryLevel) goto L26;
        return false;
    L26:
        if (this.isPluggedIn == r43.isPluggedIn) goto L29;
        return false;
    L29:
        if (this.isWifi == r43.isWifi) goto L32;
        return false;
    L32:
        if (l.c(this.operatingSystem, r43.operatingSystem) == true) goto L35;
        return false;
    L35:
        if (l.c(this.sdkIdentifier, r43.sdkIdentifier) == true) goto L38;
        return false;
    L38:
        if (l.c(this.sdkVersion, r43.sdkVersion) == true) goto L41;
        return false;
    L41:
        if (l.c(this.model, r43.model) == true) goto L44;
        return false;
    L44:
        if (l.c(this.userId, r43.userId) == true) goto L47;
        return false;
    L47:
        if (l.c(this.carrier, r43.carrier) == true) goto L50;
        return false;
    L50:
        if (l.c(this.cellularNetworkType, r43.cellularNetworkType) == true) goto L53;
        return false;
    L53:
        return l.c(this.orientation, r43.orientation);
    L55:
        return false;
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

    @Override // com.mapbox.maps.module.telemetry.MapBaseEvent
    public String getEventName() {
        return EVENT_NAME;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getOperatingSystem() {
        return this.operatingSystem;
    }

    public final String getOrientation() {
        return this.orientation;
    }

    public final float getResolution() {
        return this.resolution;
    }

    public final String getSdkIdentifier() {
        return this.sdkIdentifier;
    }

    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        String r02 = this.operatingSystem;
        int r12 = 0;
        if (r02 == null) goto L5;
        int r03 = r02.hashCode();
    L6:
        int r04 = AbstractC0028w.m(AbstractC0028w.m(AbstractC0028w.m((getCreated().hashCode() + ((getEvent().hashCode() + (r03 * 31)) * 31)) * 31, 31, this.sdkIdentifier), 31, this.sdkVersion), 31, this.model);
        String r32 = this.userId;
        if (r32 == null) goto L9;
        int r33 = r32.hashCode();
    L10:
        int r05 = (r04 + r33) * 31;
        String r34 = this.carrier;
        if (r34 == null) goto L13;
        int r35 = r34.hashCode();
    L14:
        int r06 = (r05 + r35) * 31;
        String r36 = this.cellularNetworkType;
        if (r36 == null) goto L17;
        int r37 = r36.hashCode();
    L18:
        int r07 = AbstractC0028w.m((r06 + r37) * 31, 31, this.orientation);
        float r38 = this.resolution;
        if (r38 != 0.0f) goto L21;
        int r39 = 0;
    L22:
        int r08 = (r07 + r39) * 31;
        float r310 = this.accessibilityFontScale;
        if (r310 == 0.0f) goto L27;
        r12 = Float.floatToIntBits(r310);
    L27:
        return ((((((r08 + r12) * 31) + this.batteryLevel) * 31) + (this.isPluggedIn ? 1 : 0)) * 31) + (this.isWifi ? 1 : 0);
    L21:
        r39 = Float.floatToIntBits(r38);
        goto L22
    L17:
        r37 = 0;
        goto L18
    L13:
        r35 = 0;
        goto L14
    L9:
        r33 = 0;
        goto L10
    L5:
        r03 = 0;
        goto L6
    }

    public final boolean isPluggedIn() {
        return this.isPluggedIn;
    }

    public final boolean isWifi() {
        return this.isWifi;
    }

    public String toString() {
        return "MapLoadEvent{, operatingSystem='" + this.operatingSystem + "', sdkIdentifier='" + this.sdkIdentifier + "', sdkVersion='" + this.sdkVersion + "', model='" + this.model + "', userId='" + this.userId + "', carrier='" + this.carrier + "', cellularNetworkType='" + this.cellularNetworkType + "', orientation='" + this.orientation + "', resolution=" + this.resolution + ", accessibilityFontScale=" + this.accessibilityFontScale + ", batteryLevel=" + this.batteryLevel + ", pluggedIn=" + this.isPluggedIn + ", wifi=" + this.isWifi + '}';
    }
}
