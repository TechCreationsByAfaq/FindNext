package com.google.android.gms.internal.p002firebaseauthapi;

import S0.r;
import f5.f;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class zzac {
    public static String zza(String r02) {
        return zzp.zzb(r02);
    }

    public static String zzb(String r02) {
        return zzp.zzc(r02);
    }

    public static boolean zzc(String r02) {
        return zzp.zzd(r02);
    }

    public static String zza(String r6, Object... r7) {
        String r62 = String.valueOf(r6);
        int r02 = 0;
        if (r7 != null) goto L5;
        r7 = new Object[]{"(Object[])null"};
    L9:
        StringBuilder r12 = new StringBuilder((r7.length * 16) + r62.length());
        int r22 = 0;
    L11:
        if (r02 >= r7.length) goto L15;
        int r32 = r62.indexOf("%s", r22);
        if (r32 == (-1)) goto L15;
        r12.append(r62, r22, r32);
        r12.append(r7[r02]);
        r22 = r32 + 2;
        r02 = r02 + 1;
    L15:
        r12.append(r62, r22, r62.length());
        if (r02 >= r7.length) goto L23;
        r12.append(" [");
        int r63 = r02 + 1;
        r12.append(r7[r02]);
    L19:
        if (r63 >= r7.length) goto L21;
        r12.append(", ");
        r12.append(r7[r63]);
        r63 = r63 + 1;
        goto L19
    L21:
        r12.append(']');
    L23:
        return r12.toString();
    L5:
        int r13 = 0;
    L7:
        if (r13 >= r7.length) goto L9;
        r7[r13] = zza(r7[r13]);
        r13 = r13 + 1;
        goto L7
    }

    private static String zza(Object r7) {
        if (r7 != null) goto L10;
        return "null";
    L10:
        return r7.toString();
    L7:
        e = move-exception;
        String r72 = r.r(r7.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(r7)));
        Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", f.r("Exception during lenientFormat for ", r72), e);
        return "<" + r72 + " threw " + e.getClass().getName() + ">";
    }
}
