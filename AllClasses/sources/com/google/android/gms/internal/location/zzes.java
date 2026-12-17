package com.google.android.gms.internal.location;

import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class zzes {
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
        String r32 = r23.getClass().getName();
        String r25 = Integer.toHexString(System.identityHashCode(r23));
        StringBuilder r6 = new StringBuilder((r32.length() + 1) + String.valueOf(r25).length());
        r6.append(r32);
        r6.append("@");
        r6.append(r25);
        String r26 = r6.toString();
        Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(r26), e);
        String r33 = e.getClass().getName();
        StringBuilder r42 = new StringBuilder((r33.length() + (r26.length() + 8)) + 1);
        r42.append("<");
        r42.append(r26);
        r42.append(" threw ");
        r42.append(r33);
        r42.append(">");
        r24 = r42.toString();
        goto L12
    L13:
        StringBuilder r34 = new StringBuilder(r11.length() + (r22 * 16));
        int r14 = 0;
    L14:
        int r27 = r12.length;
        if (r02 >= r27) goto L20;
        int r43 = r11.indexOf("%s", r14);
        if (r43 == (-1)) goto L20;
        r34.append(r11, r14, r43);
        r34.append(r12[r02]);
        r14 = r43 + 2;
        r02 = r02 + 1;
    L20:
        r34.append(r11, r14, r11.length());
        if (r02 >= r27) goto L28;
        r34.append(" [");
        int r112 = r02 + 1;
        r34.append(r12[r02]);
    L24:
        if (r112 >= r12.length) goto L26;
        r34.append(", ");
        r34.append(r12[r112]);
        r112 = r112 + 1;
        goto L24
    L26:
        r34.append(']');
    L28:
        return r34.toString();
    }
}
