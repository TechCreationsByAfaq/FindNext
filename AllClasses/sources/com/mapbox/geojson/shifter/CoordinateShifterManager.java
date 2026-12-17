package com.mapbox.geojson.shifter;

/* loaded from: classes.dex */
public final class CoordinateShifterManager {
    private static final CoordinateShifter DEFAULT = null;
    private static volatile CoordinateShifter coordinateShifter;

    static {
        CoordinateShifter r02 = new AnonymousClass1();
        DEFAULT = r02;
        coordinateShifter = r02;
    }

    public CoordinateShifterManager() {
    }

    public static CoordinateShifter getCoordinateShifter() {
        return coordinateShifter;
    }

    public static boolean isUsingDefaultShifter() {
        if (coordinateShifter != DEFAULT) goto L5;
        return true;
    L5:
        return false;
    }

    public static void setCoordinateShifter(CoordinateShifter r02) {
        if (r02 != null) goto L4;
        r02 = DEFAULT;
    L4:
        coordinateShifter = r02;
    }
}
