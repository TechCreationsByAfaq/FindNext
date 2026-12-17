package com.mapbox.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.res.Resources;
import kotlin.jvm.internal.l;
import o5.InterfaceC1501a;
import o5.InterfaceC1505e;

/* loaded from: classes.dex */
public final class AccessTokenInitializer {
    public static final AccessTokenInitializer INSTANCE = null;
    private static final String MAPBOX_PREFERENCES_NAME = "mapbox_initialization_settings";
    private static final String SETTING_NAME = "MapboxInitialized";
    private static final String TAG = "AccessTokenInitializer";
    private static final InterfaceC1505e preferences$delegate = null;

    static {
        INSTANCE = new AccessTokenInitializer();
        preferences$delegate = I2.b.L(AccessTokenInitializer$preferences$2.INSTANCE);
    }

    private AccessTokenInitializer() {
    }

    public static final String getAccessTokenFromEnv() {
        Context r02 = MapboxSDKCommon.INSTANCE.getContext();     // Catch: Throwable -> L10
        ApplicationInfo r12 = r02.getApplicationInfo();     // Catch: Throwable -> L10
        if (r12 == null) goto L15;
        String r13 = r12.packageName;     // Catch: Throwable -> L10
        if (r13 == null) goto L16;
        Resources r03 = r02.getResources();     // Catch: Throwable -> L10
        int r14 = r03.getIdentifier("mapbox_access_token", "string", r13);     // Catch: Throwable -> L10
        if (r14 == 0) goto L17;
        String r04 = r03.getString(r14);     // Catch: Throwable -> L10
        l.f(r04, "resources.getString(defa…boxAccessTokenResourceId)");     // Catch: Throwable -> L10
        return r04;
    L17:
        return "";
    L16:
        return "";
    L15:
        return "";
    L10:
        Log.warning("Unable to fetch `mapbox_access_token` resource value", TAG);
        return "";
    }

    private static final boolean getAllowInitialization() {
        return INSTANCE.getPreferences().getBoolean(SETTING_NAME, false);
    L5:
        e = move-exception;
        Log.error("Unable to get a value for MapboxInitialized: " + e.getMessage(), TAG);
        return false;
    }

    private final SharedPreferences getPreferences() {
        return (SharedPreferences) preferences$delegate.getValue();
    }

    public static final boolean isAccessTokenInitializationAllowed() {
        Context r12 = MapboxSDKCommon.INSTANCE.getContext();     // Catch: Throwable -> L15
        ApplicationInfo r22 = r12.getApplicationInfo();     // Catch: Throwable -> L15
        if (r22 == null) goto L17;
        String r23 = r22.packageName;     // Catch: Throwable -> L15
        if (r23 == null) goto L17;
        Resources r13 = r12.getResources();     // Catch: Throwable -> L15
        int r24 = r13.getIdentifier("com.mapbox.common.enable_delayed_initialization_logic", "bool", r23);     // Catch: Throwable -> L15
        if (r24 != 0) goto L11;
        return true;
    L11:
        if (r13.getBoolean(r24) == true) goto L13;
        return true;
    L13:
        return getAllowInitialization();
    L17:
        return true;
    L15:
        th = move-exception;
        Log.error("Unable to get access token initialization status: " + th.getMessage(), TAG);
        goto L17
    }

    @InterfaceC1501a
    public static final void readEnvAndSetAccessToken() {
    }

    public static final void setAllowInitialization(boolean r22) {
        if (r22 == false) goto L4;
        FeatureTelemetryCounter.create("common/AccessToken/allowInitializationTrue").increment();
    L5:
        SharedPreferences.Editor r02 = INSTANCE.getPreferences().edit();
        r02.putBoolean(SETTING_NAME, r22);
        r02.apply();
        return;
    L4:
        FeatureTelemetryCounter.create("common/AccessToken/allowInitializationFalse").increment();
        goto L5
    }
}
