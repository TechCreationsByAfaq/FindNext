package com.google.android.gms.internal.mlkit_vision_common;

import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class zzg {
    public static String zza(String r11, Object... r12) {
        int r02 = 0;
        int r13 = 0;
    L3:
        int r22 = r12.length;
        if (r13 >= r22) goto L18;
        Object r23 = r12[r13];
        if (r23 != null) goto L34;
        String r24 = "null";
    L17:
        r12[r13] = r24;
        r13 = r13 + 1;
        goto L3
    L34:
        r24 = r23.toString();     // Catch: Exception -> L10
    L10:
        e = move-exception;
        String r32 = r23.getClass().getName();
        String r25 = Integer.toHexString(System.identityHashCode(r23));
        StringBuilder r6 = new StringBuilder((r32.length() + 1) + String.valueOf(r25).length());
        r6.append(r32);
        r6.append('@');
        r6.append(r25);
        String r26 = r6.toString();
        Logger r33 = Logger.getLogger("com.google.common.base.Strings");
        Level r42 = Level.WARNING;
        if (r26.length() == 0) goto L15;
        String r52 = "Exception during lenientFormat for ".concat(r26);
    L16:
        r33.logp(r42, "com.google.common.base.Strings", "lenientToString", r52, e);
        String r34 = e.getClass().getName();
        StringBuilder r53 = new StringBuilder((r26.length() + 9) + r34.length());
        r53.append("<");
        r53.append(r26);
        r53.append(" threw ");
        r53.append(r34);
        r53.append(">");
        r24 = r53.toString();
        goto L17
    L15:
        r52 = new String("Exception during lenientFormat for ");
        goto L16
    L18:
        StringBuilder r14 = new StringBuilder((r22 * 16) + r11.length());
        int r27 = 0;
    L19:
        int r35 = r12.length;
        if (r02 >= r35) goto L25;
        int r43 = r11.indexOf("%s", r27);
        if (r43 == (-1)) goto L25;
        r14.append(r11, r27, r43);
        r14.append(r12[r02]);
        r27 = r43 + 2;
        r02 = r02 + 1;
    L25:
        r14.append(r11, r27, r11.length());
        if (r02 >= r35) goto L33;
        r14.append(" [");
        int r112 = r02 + 1;
        r14.append(r12[r02]);
    L29:
        if (r112 >= r12.length) goto L31;
        r14.append(", ");
        r14.append(r12[r112]);
        r112 = r112 + 1;
        goto L29
    L31:
        r14.append(']');
    L33:
        return r14.toString();
    }

    public static boolean zzb(String r02) {
        return zze.zza(r02);
    }
}
