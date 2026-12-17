package m1;

import android.location.LocationManager;

/* renamed from: m1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1357e {
    public static String a(LocationManager r02) {
        return r02.getGnssHardwareModelName();
    }

    public static int b(LocationManager r02) {
        return r02.getGnssYearOfHardware();
    }

    public static boolean c(LocationManager r02) {
        return r02.isLocationEnabled();
    }
}
