package com.google.gson.internal;

import f5.f;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* loaded from: classes.dex */
public class PreJava9DateFormatProvider {
    private PreJava9DateFormatProvider() {
    }

    private static String getDatePartOfDateTimePattern(int r22) {
        if (r22 != 0) goto L4;
        return "EEEE, MMMM d, yyyy";
    L4:
        if (r22 != 1) goto L6;
        return "MMMM d, yyyy";
    L6:
        if (r22 != 2) goto L8;
        return "MMM d, yyyy";
    L8:
        if (r22 != 3) goto L12;
        return "M/d/yy";
    L12:
        throw new IllegalArgumentException(f.q(r22, "Unknown DateFormat style: "));
    }

    private static String getTimePartOfDateTimePattern(int r22) {
        if (r22 != 0) goto L4;
        return "h:mm:ss a z";
    L4:
        if (r22 != 1) goto L6;
        return "h:mm:ss a z";
    L6:
        if (r22 != 2) goto L8;
        return "h:mm:ss a";
    L8:
        if (r22 != 3) goto L12;
        return "h:mm a";
    L12:
        throw new IllegalArgumentException(f.q(r22, "Unknown DateFormat style: "));
    }

    public static DateFormat getUsDateTimeFormat(int r12, int r22) {
        return new SimpleDateFormat(getDatePartOfDateTimePattern(r12) + " " + getTimePartOfDateTimePattern(r22), Locale.US);
    }
}
