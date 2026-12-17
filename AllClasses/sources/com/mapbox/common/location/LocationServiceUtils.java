package com.mapbox.common.location;

import D3.i;
import E0.AbstractC0192i;
import K2.h;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import com.mapbox.bindgen.Value;
import com.mapbox.common.ValueUtilsKt;
import com.mapbox.common.location.Location;
import g1.AbstractC1126h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class LocationServiceUtils {
    private static final String GOOGLE_API_AVAILABILITY = "com.google.android.gms.common.GoogleApiAvailability";
    private static boolean googlePlayServicesBundled;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r02 = new int[AccuracyAuthorization.values().length];
            r02[AccuracyAuthorization.NONE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L4:
            $EnumSwitchMapping$0 = r02;
        }
    }

    static {
        googlePlayServicesBundled = isOnClasspath(GOOGLE_API_AVAILABILITY);
    }

    public static final AccuracyAuthorization getAccuracyAuthorization(Context r12) {
        l.g(r12, "context");
        if (isPermissionGranted(r12, "android.permission.ACCESS_FINE_LOCATION") == false) goto L7;
        return AccuracyAuthorization.EXACT;
    L7:
        if (isPermissionGranted(r12, "android.permission.ACCESS_COARSE_LOCATION") == false) goto L11;
        return AccuracyAuthorization.INEXACT;
    L11:
        return AccuracyAuthorization.NONE;
    }

    public static final boolean getGooglePlayServicesBundled() {
        return googlePlayServicesBundled;
    }

    public static final PermissionStatus getPermissionStatus(Context r32) {
        l.g(r32, "context");
        AccuracyAuthorization r02 = getAccuracyAuthorization(r32);
        if (WhenMappings.$EnumSwitchMapping$0[r02.ordinal()] != 1) goto L6;
        return PermissionStatus.DENIED;
    L6:
        if (getVersionSDKInt() >= 29) goto L8;
        String r03 = r32.getPackageName();
        Resources r33 = r32.getResources();
        if (r33 == null) goto L14;
        int r34 = r33.getIdentifier("com.mapbox.common.location.sdk28_use_background_permissions", "bool", r03);
    L15:
        if (r34 == 0) goto L18;
        return PermissionStatus.BACKGROUND;
    L18:
        return PermissionStatus.GRANTED;
    L14:
        r34 = 0;
        goto L15
    L8:
        if (isPermissionGranted(r32, "android.permission.ACCESS_BACKGROUND_LOCATION") == false) goto L21;
        return PermissionStatus.BACKGROUND;
    L21:
        return PermissionStatus.FOREGROUND;
    }

    public static final int getVersionSDKInt() {
        return Build.VERSION.SDK_INT;
    }

    private static final boolean isMock(android.location.Location r22) {
        if (Build.VERSION.SDK_INT < 31) goto L7;
        return AbstractC0192i.C(r22);
    L7:
        return r22.isFromMockProvider();
    }

    public static final boolean isOnClasspath(String r12) {
        l.g(r12, "className");
        Class.forName(r12);     // Catch: ClassNotFoundException -> L5
        return true;
    L5:
        return false;
    }

    public static final boolean isPermissionGranted(Context r12, String r22) {
        l.g(r12, "context");
        l.g(r22, "permission");
        if (AbstractC1126h.checkSelfPermission(r12, r22) != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static final void setGooglePlayServicesBundled(boolean r02) {
        googlePlayServicesBundled = r02;
    }

    public static final android.location.Location toAndroidLocation(Location r7) {
        l.g(r7, "<this>");
        android.location.Location r22 = new android.location.Location(r7.getSource());
        r22.setLatitude(r7.getLatitude());
        r22.setLongitude(r7.getLongitude());
        r22.setTime(r7.getTimestamp());
        Long r32 = r7.getMonotonicTimestamp();
        if (r32 == null) goto L5;
        r22.setElapsedRealtimeNanos(r32.longValue());
    L5:
        Double r33 = r7.getAltitude();
        if (r33 == null) goto L8;
        r22.setAltitude(r33.doubleValue());
    L8:
        Double r34 = r7.getHorizontalAccuracy();
        if (r34 == null) goto L11;
        r22.setAccuracy((float) r34.doubleValue());
    L11:
        Double r35 = r7.getSpeed();
        if (r35 == null) goto L14;
        r22.setSpeed((float) r35.doubleValue());
    L14:
        Double r36 = r7.getBearing();
        if (r36 == null) goto L17;
        r22.setBearing((float) r36.doubleValue());
    L17:
        int r37 = Build.VERSION.SDK_INT;
        if (r37 < 26) goto L28;
        Double r42 = r7.getVerticalAccuracy();
        if (r42 == null) goto L22;
        e.m(r22, (float) r42.doubleValue());
    L22:
        Double r43 = r7.getSpeedAccuracy();
        if (r43 == null) goto L25;
        e.w(r22, (float) r43.doubleValue());
    L25:
        Double r44 = r7.getBearingAccuracy();
        if (r44 == null) goto L28;
        e.B(r22, (float) r44.doubleValue());
    L28:
        Value r45 = r7.getExtra();
        Boolean r52 = null;
        if (r45 == null) goto L31;
        Bundle r46 = toBundle(r45);
    L32:
        r22.setExtras(r46);
        Value r72 = r7.getExtra();
        if (r72 == null) goto L35;
        Object r73 = r72.getContents();
    L37:
        if ((r73 instanceof HashMap) == false) goto L39;
        HashMap r74 = (HashMap) r73;
    L40:
        if (r74 == null) goto L64;
        Object r75 = r74.get(LocationExtraKeys.IS_MOCK);
        if (r75 == null) goto L64;
        if ((r75 instanceof Value) == false) goto L46;
        Value r47 = (Value) r75;
    L47:
        if (r47 == null) goto L49;
        Object r48 = r47.getContents();
    L51:
        if ((r48 instanceof Boolean) == false) goto L53;
        r52 = (Boolean) r48;
    L53:
        if (r52 == null) goto L64;
        boolean r49 = r52.booleanValue();
        if (r49 == false) goto L64;
        if (r37 < 31) goto L61;
        AbstractC0192i.u(r22, r49);     // Catch: Throwable -> L59
    L65:
        goto L64
    L61:
        android.location.Location.class.getDeclaredMethod("setIsFromMockProvider", new Class[]{Boolean.TYPE}).invoke(r22, new Object[]{((Value) r75).getContents()});     // Catch: Throwable -> L59
    L59:
        th = move-exception;
        h.s(th);
        goto L64
    L49:
        r48 = null;
        goto L51
    L46:
        r47 = null;
    L64:
        return r22;
    L39:
        r74 = null;
        goto L40
    L35:
        r73 = null;
        goto L37
    L31:
        r46 = null;
        goto L32
    }

    public static final Bundle toBundle(Value r6) {
        l.g(r6, "<this>");
        Bundle r02 = new Bundle();
        Object r62 = r6.getContents();
        if ((r62 instanceof HashMap) == false) goto L37;
        Iterator r63 = ((Map) r62).entrySet().iterator();
    L6:
        if (r63.hasNext() == false) goto L37;
        Map.Entry r12 = (Map.Entry) r63.next();
        Object r22 = r12.getKey();
        Object r13 = r12.getValue();
        if ((r22 instanceof String) == false) goto L6;
        if ((r13 instanceof Value) == false) goto L6;
        if (l.c(r22, LocationExtraKeys.IS_MOCK) == true) goto L6;
        Object r14 = ((Value) r13).getContents();
        if ((r14 instanceof String) == true) goto L15;
        if ((r14 instanceof Boolean) == true) goto L18;
        if ((r14 instanceof Long) == true) goto L21;
        if ((r14 instanceof Double) == true) goto L24;
        if ((r14 instanceof List) == true) goto L27;
        if ((r14 instanceof HashMap) == false) goto L6;
        Value r15 = Value.valueOf((HashMap) r14);
        l.f(r15, "valueOf(innerContent as HashMap<String, Value>)");
        r02.putBundle((String) r22, toBundle(r15));
        goto L6
    L27:
        ArrayList<? extends Parcelable> r32 = new ArrayList();
        Iterator r16 = ((Iterable) r14).iterator();
    L29:
        if (r16.hasNext() == false) goto L33;
        Object r42 = r16.next();
        if ((r42 instanceof Value) == false) goto L29;
        r32.add(toBundle((Value) r42));
        goto L29
    L33:
        r02.putParcelableArrayList((String) r22, r32);
        goto L6
    L24:
        r02.putDouble((String) r22, ((Number) r14).doubleValue());
        goto L6
    L21:
        r02.putLong((String) r22, ((Number) r14).longValue());
        goto L6
    L18:
        r02.putBoolean((String) r22, ((Boolean) r14).booleanValue());
        goto L6
    L15:
        r02.putString((String) r22, (String) r14);
    L37:
        return r02;
    }

    public static final Location toCommonLocation(android.location.Location r42) {
        l.g(r42, "<this>");
        Location.Builder r02 = new Location.Builder().latitude(r42.getLatitude()).longitude(r42.getLongitude()).timestamp(r42.getTime()).monotonicTimestamp(Long.valueOf(r42.getElapsedRealtimeNanos()));
        if (r42.hasAccuracy() == false) goto L6;
        r02.horizontalAccuracy(Double.valueOf(r42.getAccuracy()));
    L6:
        if (r42.hasAltitude() == false) goto L9;
        r02.altitude(Double.valueOf(r42.getAltitude()));
    L9:
        if (r42.hasBearing() == false) goto L12;
        r02.bearing(Double.valueOf(r42.getBearing()));
    L12:
        if (r42.hasSpeed() == false) goto L14;
        r02.speed(Double.valueOf(r42.getSpeed()));
    L14:
        String r12 = r42.getProvider();
        if (r12 == null) goto L18;
        r02.source(r12);
    L18:
        if (Build.VERSION.SDK_INT >= 26) goto L20;
    L28:
        Bundle r13 = r42.getExtras();
        if (r13 == null) goto L32;
        Value r14 = ValueUtilsKt.toValue(r13);
        if (r14 == null) goto L32;
    L33:
        Object r22 = r14.getContents();
        l.e(r22, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, com.mapbox.bindgen.Value>{ kotlin.collections.TypeAliasesKt.HashMap<kotlin.String, com.mapbox.bindgen.Value> }");
        Value r43 = Value.valueOf(isMock(r42));
        l.f(r43, "valueOf(isMock(this))");
        ((HashMap) r22).put(LocationExtraKeys.IS_MOCK, r43);
        r02.extra(r14);
        Location r44 = r02.build();
        l.f(r44, "builder.build()");
        return r44;
    L32:
        r14 = Value.valueOf(new HashMap());
        l.f(r14, "valueOf(hashMapOf())");
        goto L33
    L20:
        if (i.C(r42) == false) goto L23;
        r02.verticalAccuracy(Double.valueOf(i.a(r42)));
    L23:
        if (e.r(r42) == false) goto L26;
        r02.speedAccuracy(Double.valueOf(e.a(r42)));
    L26:
        if (e.y(r42) == false) goto L28;
        r02.bearingAccuracy(Double.valueOf(e.t(r42)));
        goto L28
    }
}
