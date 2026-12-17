package m1;

import android.location.Location;

/* renamed from: m1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1354b {
    public static float a(Location r02) {
        return r02.getBearingAccuracyDegrees();
    }

    public static float b(Location r02) {
        return r02.getSpeedAccuracyMetersPerSecond();
    }

    public static float c(Location r02) {
        return r02.getVerticalAccuracyMeters();
    }

    public static boolean d(Location r02) {
        return r02.hasBearingAccuracy();
    }

    public static boolean e(Location r02) {
        return r02.hasSpeedAccuracy();
    }

    public static boolean f(Location r02) {
        return r02.hasVerticalAccuracy();
    }

    public static void g(Location r22) {
        byte r02 = (byte) (D5.b.v().getByte(r22) & (~D5.b.w()));     // Catch: IllegalAccessException -> L4 NoSuchFieldException -> L6
        D5.b.v().setByte(r22, r02);     // Catch: IllegalAccessException -> L4 NoSuchFieldException -> L6
        return;
    L4:
        e = move-exception;
        IllegalAccessError r03 = new IllegalAccessError();
        r03.initCause(e);
        throw r03;
    L6:
        e = move-exception;
        NoSuchFieldError r04 = new NoSuchFieldError();
        r04.initCause(e);
        throw r04;
    }

    public static void h(Location r22) {
        byte r02 = (byte) (D5.b.v().getByte(r22) & (~D5.b.x()));     // Catch: IllegalAccessException -> L4 NoSuchFieldException -> L6
        D5.b.v().setByte(r22, r02);     // Catch: IllegalAccessException -> L4 NoSuchFieldException -> L6
        return;
    L4:
        e = move-exception;
        IllegalAccessError r03 = new IllegalAccessError();
        r03.initCause(e);
        throw r03;
    L6:
        e = move-exception;
        NoSuchFieldError r04 = new NoSuchFieldError();
        r04.initCause(e);
        throw r04;
    }

    public static void i(Location r22) {
        byte r02 = (byte) (D5.b.v().getByte(r22) & (~D5.b.y()));     // Catch: IllegalAccessException -> L4 Throwable -> L6
        D5.b.v().setByte(r22, r02);     // Catch: IllegalAccessException -> L4 Throwable -> L6
        return;
    L6:
        e = move-exception;
        IllegalAccessError r03 = new IllegalAccessError();
        r03.initCause(e);
        throw r03;
    }

    public static void j(Location r02, float r12) {
        r02.setBearingAccuracyDegrees(r12);
    }

    public static void k(Location r02, float r12) {
        r02.setSpeedAccuracyMetersPerSecond(r12);
    }

    public static void l(Location r02, float r12) {
        r02.setVerticalAccuracyMeters(r12);
    }
}
