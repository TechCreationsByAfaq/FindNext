package com.google.android.recaptcha.internal;

import I2.b;

/* loaded from: classes.dex */
public final class zzgc {
    public static final Class zza(Object r6) {
        if ((r6 instanceof Class) == false) goto L6;
        return (Class) r6;
    L6:
        if ((r6 instanceof Integer) == false) goto L33;
        int r62 = ((Number) r6).intValue();
        if (r62 != 1) goto L11;
        Class r63 = Integer.TYPE;
    L28:
        if (r63 == null) goto L31;
        return r63;
    L31:
        throw new zzce(4, 6, null);
    L11:
        if (r62 != 2) goto L14;
        r63 = Short.TYPE;
        goto L28
    L14:
        if (r62 != 3) goto L16;
        r63 = Byte.TYPE;
        goto L28
    L16:
        if (r62 != 4) goto L18;
        r63 = Long.TYPE;
        goto L28
    L18:
        if (r62 != 5) goto L20;
        r63 = Character.TYPE;
        goto L28
    L20:
        if (r62 != 6) goto L23;
        r63 = Float.TYPE;
        goto L28
    L23:
        if (r62 != 7) goto L25;
        r63 = Double.TYPE;
        goto L28
    L25:
        if (r62 != 8) goto L27;
        r63 = Boolean.TYPE;
        goto L28
    L27:
        r63 = null;
        goto L28
    L33:
        if ((r6 instanceof String) == false) goto L44;
        String r64 = (String) r6;     // Catch: Exception -> L40
        Class<?> r02 = Class.forName(r64);     // Catch: Exception -> L40
        int r12 = zzav.zza;
        if (((zzfu) b.L(zzgb.zza).getValue()).zzb(r64) == false) goto L39;
        return r02;
    L39:
        throw new zzce(6, 47, null);
    L40:
        e = move-exception;
        throw new zzce(6, 8, e);
    L44:
        throw new zzce(4, 5, null);
    }
}
