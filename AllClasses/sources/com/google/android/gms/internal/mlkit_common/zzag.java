package com.google.android.gms.internal.mlkit_common;

import S0.r;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class zzag {
    public static String zza(String r11, Object... r12) {
        int r02 = 0;
        int r13 = 0;
    L3:
        int r22 = r12.length;
        if (r13 >= r22) goto L13;
        Object r23 = r12[r13];
        if (r23 != null) goto L29;
        String r24 = "null";
    L12:
        r12[r13] = r24;
        r13 = r13 + 1;
        goto L3
    L29:
        r24 = r23.toString();     // Catch: Exception -> L10
    L10:
        e = move-exception;
        String r25 = r.r(r23.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(r23)));
        Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(r25), e);
        r24 = "<" + r25 + " threw " + e.getClass().getName() + ">";
        goto L12
    L13:
        StringBuilder r32 = new StringBuilder(r11.length() + (r22 * 16));
        int r14 = 0;
    L14:
        int r26 = r12.length;
        if (r02 >= r26) goto L20;
        int r42 = r11.indexOf("%s", r14);
        if (r42 == (-1)) goto L20;
        r32.append(r11, r14, r42);
        r32.append(r12[r02]);
        r14 = r42 + 2;
        r02 = r02 + 1;
    L20:
        r32.append(r11, r14, r11.length());
        if (r02 >= r26) goto L28;
        r32.append(" [");
        int r112 = r02 + 1;
        r32.append(r12[r02]);
    L24:
        if (r112 >= r12.length) goto L26;
        r32.append(", ");
        r32.append(r12[r112]);
        r112 = r112 + 1;
        goto L24
    L26:
        r32.append(']');
    L28:
        return r32.toString();
    }

    public static String zzb(String r12) {
        int r02 = zzae.zza;
        if (r12 != null) goto L6;
        return "";
    L6:
        return r12;
    }

    public static boolean zzc(String r12) {
        int r02 = zzae.zza;
        if (r12 != null) goto L5;
        return true;
    L5:
        if (r12.isEmpty() == true) goto L11;
        return false;
    L11:
        return true;
    }
}
