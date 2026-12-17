package com.mapbox.bindgen;

/* loaded from: classes.dex */
public final class RecordUtils {
    private RecordUtils() {
    }

    public static String fieldToString(Object r12) {
        if (r12 != null) goto L6;
        return "";
    L6:
        if ((r12 instanceof byte[]) == false) goto L10;
        return new String((byte[]) r12);
    L10:
        return r12.toString();
    }
}
