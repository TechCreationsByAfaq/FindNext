package com.mapbox.bindgen;

/* loaded from: classes.dex */
public final class PartialEq {
    private static double epsilonD;
    private static float epsilonF;

    static {
        epsilonD = Math.ulp(1.0d);
        epsilonF = Math.ulp(1.0f);
    }

    public PartialEq() {
    }

    public static boolean compare(double r42, double r6) {
        double r02 = Math.max(1.0d, Math.max(Math.abs(r42), Math.abs(r6)));
        if (Math.abs(r42 - r6) > (epsilonD * r02)) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean compare(float r22, float r32) {
        float r02 = Math.max(1.0f, Math.max(Math.abs(r22), Math.abs(r32)));
        if (Math.abs(r22 - r32) > (epsilonF * r02)) goto L5;
        return true;
    L5:
        return false;
    }
}
