package com.mapbox.maps.util;

import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class MathUtils {
    public static final MathUtils INSTANCE = null;

    static {
        INSTANCE = new MathUtils();
    }

    private MathUtils() {
    }

    private final double normalize(double r32) {
        return ((r32 % 360.0d) + 360.0d) % 360.0d;
    }

    public final double[] prepareOptimalBearingPath(double[] r9) {
        l.g(r9, "targets");
        double[] r02 = new double[r9.length];
        int r12 = r9.length;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L8;
        if (r22 != 0) goto L6;
        double r32 = INSTANCE.normalize(r9[r22]);
    L7:
        r02[r22] = r32;
        r22 = r22 + 1;
        goto L3
    L6:
        MathUtils r33 = INSTANCE;
        r32 = r33.shortestRotation$sdk_base_release(r33.normalize(r9[r22]), r02[r22 - 1]);
        goto L7
    L8:
        return r02;
    }

    public final double shortestRotation$sdk_base_release(double r52, double r7) {
        double r72 = r7 - r52;
        if (r72 <= 180.0d) goto L6;
        return r52 + 360.0f;
    L6:
        if (r72 < (-180.0d)) goto L8;
        return r52;
    L8:
        return r52 - 360.0f;
    }
}
