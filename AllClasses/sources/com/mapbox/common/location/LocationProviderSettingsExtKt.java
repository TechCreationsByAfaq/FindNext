package com.mapbox.common.location;

import Q2.C;
import android.location.Criteria;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.location.LocationRequest;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class LocationProviderSettingsExtKt {

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r02 = new int[AccuracyLevel.values().length];
            r02[AccuracyLevel.HIGHEST.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r02[AccuracyLevel.HIGH.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r02[AccuracyLevel.MEDIUM.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r02[AccuracyLevel.LOW.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r02[AccuracyLevel.PASSIVE.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            $EnumSwitchMapping$0 = r02;
        }
    }

    public static final float minimumDisplacement(LocationProviderRequest r02, float r12) {
        if (r02 == null) goto L4;
        Float r03 = r02.getDisplacement();
    L5:
        if (r03 != null) goto L8;
        return r12;
    L8:
        return r03.floatValue();
    L4:
        r03 = null;
        goto L5
    }

    public static /* synthetic */ float minimumDisplacement$default(LocationProviderRequest r02, float r12, int r22, Object r32) {
        if ((r22 & 1) == 0) goto L6;
        r12 = 1.0f;
    L6:
        return minimumDisplacement(r02, r12);
    }

    public static final long minimumInterval(LocationProviderRequest r02, long r12) {
        if (r02 == null) goto L6;
        IntervalSettings r03 = r02.getInterval();
        if (r03 == null) goto L6;
        Long r04 = r03.getMinimumInterval();
    L7:
        if (r04 != null) goto L10;
        return r12;
    L10:
        return r04.longValue();
    L6:
        r04 = null;
        goto L7
    }

    public static /* synthetic */ long minimumInterval$default(LocationProviderRequest r02, long r12, int r32, Object r42) {
        if ((r32 & 1) == 0) goto L6;
        r12 = 1000;
    L6:
        return minimumInterval(r02, r12);
    }

    public static final Expected<LocationError, Criteria> toCriteria(LocationProviderRequest r52) {
        Criteria r02 = new Criteria();
        if (r52 == null) goto L23;
        r52.getAccuracy();
        AccuracyLevel r12 = r52.getAccuracy();
        if (r12 != null) goto L7;
        int r13 = -1;
    L9:
        if (r13 != 1) goto L11;
        r02.setCostAllowed(true);
        r02.setPowerRequirement(3);
        r02.setHorizontalAccuracy(3);
        r02.setVerticalAccuracy(3);
        r02.setBearingAccuracy(3);
        r02.setSpeedAccuracy(3);
        goto L23
    L11:
        if (r13 == 2) goto L21;
        if (r13 != 3) goto L14;
        r02.setPowerRequirement(2);
        r02.setHorizontalAccuracy(2);
        r02.setVerticalAccuracy(2);
        r02.setBearingAccuracy(2);
        r02.setSpeedAccuracy(2);
        goto L23
    L14:
        if (r13 != 4) goto L16;
        r02.setPowerRequirement(1);
        r02.setHorizontalAccuracy(1);
        r02.setVerticalAccuracy(1);
        r02.setBearingAccuracy(1);
        r02.setSpeedAccuracy(1);
        goto L23
    L16:
        if (r13 == 5) goto L23;
        Expected<LocationError, Criteria> r53 = ExpectedFactory.createError(new LocationError(LocationErrorCode.INVALID_ARGUMENT, "Unsupported AccuracyLevel value: " + r52.getAccuracy()));
        l.f(r53, "createError(error)");
        return r53;
    L21:
        r02.setPowerRequirement(3);
        r02.setHorizontalAccuracy(3);
        r02.setVerticalAccuracy(3);
        r02.setBearingAccuracy(3);
        r02.setSpeedAccuracy(3);
        goto L23
    L7:
        r13 = WhenMappings.$EnumSwitchMapping$0[r12.ordinal()];
    L23:
        Expected<LocationError, Criteria> r54 = ExpectedFactory.createValue(r02);
        l.f(r54, "createValue(criteria)");
        return r54;
    }

    public static final Expected<LocationError, LocationRequest> toLocationRequest(LocationProviderRequest r16) {
        boolean r02 = false;
        LocationRequest r22 = LocationRequest.b();
        AccuracyLevel r32 = null;
        if (r16 == null) goto L5;
        AccuracyLevel r42 = r16.getAccuracy();
    L6:
        if (r42 != null) goto L8;
        int r43 = -1;
    L9:
        int r52 = 100;
        if (r43 != 1) goto L12;
    L27:
        C.b(r52);
        r22.f10501a = r52;
        IntervalSettings r33 = r16.getInterval();
        if (r33 == null) goto L42;
        Long r34 = r33.getInterval();
        if (r34 == null) goto L42;
        long r6 = r34.longValue();
        if (r6 < 0) goto L34;
        boolean r35 = true;
    L35:
        I.a("intervalMillis must be greater than or equal to 0", r35);
        long r8 = r22.f10503c;
        long r10 = r22.f10502b;
        if (r8 != (r10 / 6)) goto L39;
        r22.f10503c = r6 / 6;
    L39:
        if (r22.f10509n != r10) goto L41;
        r22.f10509n = r6;
    L41:
        r22.f10502b = r6;
        goto L42
    L34:
        r35 = false;
    L42:
        IntervalSettings r36 = r16.getInterval();
        if (r36 == null) goto L51;
        Long r37 = r36.getMinimumInterval();
        if (r37 == null) goto L51;
        long r62 = r37.longValue();
        Object[] r82 = {r37};
        if (r62 < 0) goto L49;
        boolean r38 = true;
    L50:
        I.c(r38, "illegal fastest interval: %d", r82);
        r22.f10503c = r62;
        goto L51
    L49:
        r38 = false;
    L51:
        IntervalSettings r39 = r16.getInterval();
        if (r39 == null) goto L59;
        Long r310 = r39.getMaximumInterval();
        if (r310 == null) goto L59;
        long r63 = r310.longValue();
        Object[] r83 = {r310};
        if (r63 < 0) goto L58;
        r02 = true;
    L58:
        I.c(r02, "illegal max wait time: %d", r83);
        r22.f10504d = r63;
    L59:
        Float r03 = r16.getDisplacement();
        if (r03 == null) goto L66;
        float r04 = r03.floatValue();
        if (r04 < 0.0f) goto L64;
        r22.f10507l = r04;
        goto L66
    L64:
        StringBuilder r311 = new StringBuilder(String.valueOf(r04).length() + 22);
        r311.append("invalid displacement: ");
        r311.append(r04);
        throw new IllegalArgumentException(r311.toString());
    L66:
        Expected<LocationError, LocationRequest> r05 = ExpectedFactory.createValue(r22);
        l.f(r05, "createValue(request)");
        return r05;
    L12:
        if (r43 == 2) goto L27;
        if (r43 != 3) goto L16;
        r52 = 102;
        goto L27
    L16:
        if (r43 != 4) goto L18;
        r52 = 104;
        goto L27
    L18:
        if (r43 == 5) goto L24;
        LocationErrorCode r12 = LocationErrorCode.INVALID_ARGUMENT;
        StringBuilder r23 = new StringBuilder("Unsupported AccuracyLevel value: ");
        if (r16 == null) goto L22;
        r32 = r16.getAccuracy();
    L22:
        r23.append(r32);
        Expected<LocationError, LocationRequest> r06 = ExpectedFactory.createError(new LocationError(r12, r23.toString()));
        l.f(r06, "createError(error)");
        return r06;
    L24:
        r52 = 105;
        goto L27
    L8:
        r43 = WhenMappings.$EnumSwitchMapping$0[r42.ordinal()];
        goto L9
    L5:
        r42 = null;
        goto L6
    }
}
