package com.mapbox.geojson.utils;

/* loaded from: classes.dex */
public class GeoJsonUtils {
    private static long MAX_DOUBLE_TO_ROUND = 0;
    private static double ROUND_PRECISION = 1.0E7d;

    static {
        MAX_DOUBLE_TO_ROUND = (long) (9.223372036854776E18d / 1.0E7d);
    }

    public GeoJsonUtils() {
    }

    public static double trim(double r42) {
        if (r42 <= MAX_DOUBLE_TO_ROUND) goto L5;
        return r42;
    L5:
        if (r42 >= (-r0)) goto L8;
        return r42;
    L8:
        return Math.round(r42 * ROUND_PRECISION) / ROUND_PRECISION;
    }
}
