package com.google.android.gms.internal.location;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes.dex */
public final class zzeo {
    private static final SimpleDateFormat zza = null;
    private static final SimpleDateFormat zzb = null;
    private static final StringBuilder zzc = null;

    static {
        Locale r12 = Locale.ROOT;
        zza = new SimpleDateFormat("MM-dd HH:mm:ss.SSS", r12);
        zzb = new SimpleDateFormat("MM-dd HH:mm:ss", r12);
        zzc = new StringBuilder(33);
    }

    public static String zza(long r22) {
        if (r22 < 0) goto L7;
        return zza.format(new Date(r22));
    L7:
        return Long.toString(r22);
    }

    public static String zzb(long r22) {
        StringBuilder r02 = zzc;
        monitor-enter(r02);
        r02.setLength(0);     // Catch: Throwable -> L8
        zzc(r22, r02);     // Catch: Throwable -> L8
        String r23 = r02.toString();     // Catch: Throwable -> L8
        monitor-exit(r02);     // Catch: Throwable -> L8
        return r23;
    L8:
        th = move-exception;
        throw th;
    }

    public static StringBuilder zzc(long r9, StringBuilder r11) {
        if (r9 != 0) goto L6;
        r11.append("0s");
        return r11;
    L6:
        r11.ensureCapacity(r11.length() + 27);
        boolean r42 = false;
        if (r9 >= 0) goto L13;
        r11.append("-");
        if (r9 == Long.MIN_VALUE) goto L11;
        r9 = -r9;
        goto L13
    L11:
        r9 = Long.MAX_VALUE;
        r42 = true;
    L13:
        if (r9 < 86400000) goto L15;
        r11.append(r9 / 86400000);
        r11.append("d");
        r9 = r9 % 86400000;
    L15:
        if (true != r42) goto L19;
        r9 = 25975808;
    L19:
        if (r9 < 3600000) goto L22;
        r11.append(r9 / 3600000);
        r11.append("h");
        r9 = r9 % 3600000;
    L22:
        if (r9 < 60000) goto L25;
        r11.append(r9 / 60000);
        r11.append("m");
        r9 = r9 % 60000;
    L25:
        if (r9 < 1000) goto L28;
        r11.append(r9 / 1000);
        r11.append("s");
        r9 = r9 % 1000;
    L28:
        if (r9 <= 0) goto L30;
        r11.append(r9);
        r11.append("ms");
    L30:
        return r11;
    }
}
